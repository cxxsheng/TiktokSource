package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0h0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191850h0m extends BaseCommonJavaMethod {
    public final C892970Yto a;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1191850h0m() {
        this.a = new C892970Yto();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1191850h0m(IESJsBridge bridge) {
        super(bridge);
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.a = new C892970Yto();
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final BaseCommonJavaMethod attach(C1546420qEf c1546420qEf) {
        if (c1546420qEf != null) {
            this.a.a = new WeakReference<>(c1546420qEf);
        }
        super.attach(c1546420qEf);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
        String strOptString;
        if (jSONObject == null) {
            strOptString = null;
        } else {
            try {
                strOptString = jSONObject.optString("ala_src");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.ent85", "h", "java/lang/Exception", ProfileManager.VERSION);
                C1166420gLl.LIZ(e, "EnterSearchVideoListMethod");
                if (iReturn != null) {
                    iReturn.onFailed(0, e.getMessage());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        if (Intrinsics.areEqual(strOptString, "douyin_l3_city_card")) {
            this.a.LIZ();
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            contextProviderFactory.registerHolder(Context.class, getActContext());
            new C0YCX(contextProviderFactory).handle(jSONObject, new AbstractC537710KwA() { // from class: X.0hdM
                @Override // X.InterfaceC537170KvI
                public final void onRawSuccess(JSONObject jSONObject2) {
                    BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                    if (iReturn2 != null) {
                        iReturn2.onRawSuccess(jSONObject2);
                    }
                }

                @Override // X.InterfaceC537170KvI
                public final void onSuccess(Object obj) {
                    BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                    if (iReturn2 != null) {
                        iReturn2.onSuccess(obj);
                    }
                }

                @Override // X.InterfaceC537170KvI
                public final void onFailed(int i, String str) {
                    BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                    if (iReturn2 != null) {
                        iReturn2.onFailed(i, str);
                    }
                }

                @Override // X.InterfaceC537170KvI
                public final void onSuccess(Object obj, int i, String str) {
                    BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                    if (iReturn2 != null) {
                        iReturn2.onSuccess(obj, i, str);
                    }
                }
            });
        }
    }
}
