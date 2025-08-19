package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.movie.view.MovieRecordServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0l35, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347040l35 extends BaseCommonJavaMethod {
    public long a;
    public boolean b;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1347040l35(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
        this.a = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
        Context context;
        String strOptString;
        if (iReturn == null) {
            return;
        }
        WeakReference<Context> weakReference = this.mContextRef;
        Context context2 = null;
        if (weakReference != null) {
            context = weakReference.get();
        } else {
            context = null;
        }
        if (context != null && (context instanceof Activity)) {
            if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).configService().avsettingsConfig().isSupportH5CutSame()) {
                LJIIIIZZ(-1004, iReturn, "");
                return;
            }
            if (jSONObject == null) {
                strOptString = "";
            } else {
                try {
                    strOptString = jSONObject.optString("template_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.ope83", "h", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (TextUtils.isEmpty(strOptString)) {
                LJIIIIZZ(-1003, iReturn, "");
                return;
            }
            if (System.currentTimeMillis() - this.a > 500 && !this.b) {
                MovieRecordServiceImpl movieRecordServiceImpl = new MovieRecordServiceImpl();
                WeakReference<Context> weakReference2 = this.mContextRef;
                if (weakReference2 != null) {
                    context2 = weakReference2.get();
                }
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                movieRecordServiceImpl.startRecordMovie((Activity) context2, strOptString, 1, 4, new InterfaceC1340380ksL() { // from class: X.0l36
                    @Override // X.InterfaceC1340380ksL
                    public final void onFinish(int i) throws JSONException {
                        if (i != 0) {
                            C1347040l35 c1347040l35 = this.LIZ;
                            BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                            c1347040l35.getClass();
                            C1347040l35.LJIIIIZZ(i, iReturn2, "");
                        } else {
                            C1347040l35 c1347040l352 = this.LIZ;
                            BaseCommonJavaMethod.IReturn iReturn3 = iReturn;
                            c1347040l352.getClass();
                            C1347040l35.LJIIIIZZ(0, iReturn3, "success");
                        }
                        this.LIZ.b = false;
                    }
                });
                this.a = System.currentTimeMillis();
            }
            this.b = true;
            return;
        }
        LJIIIIZZ(-1001, iReturn, "");
    }

    public static void LJIIIIZZ(int i, BaseCommonJavaMethod.IReturn iReturn, String str) throws JSONException {
        if (iReturn == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", i);
        jSONObject.put("error_msg", str);
        iReturn.onRawSuccess(jSONObject);
    }
}
