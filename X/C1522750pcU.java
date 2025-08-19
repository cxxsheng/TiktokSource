package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.bargain.BargainServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pcU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522750pcU extends BaseCommonJavaMethod {
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1522750pcU(IESJsBridge iesJsBridge) {
        super(iesJsBridge);
        Intrinsics.checkNotNullParameter(iesJsBridge, "iesJsBridge");
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
        if (jSONObject != null) {
            try {
                String strOptString = jSONObject.optString("task_key");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("taskKey: ");
                sb.append(strOptString);
                ALog.e("bargain_count_down", StringBuilderCache.release(sb));
                if (strOptString != null) {
                    JSONObject jSONObjectLIZIZ = BargainServiceImpl.LIZIZ.getValue().LIZIZ(strOptString);
                    JSONObject jSONObject2 = new JSONObject();
                    long jOptLong = jSONObjectLIZIZ.optLong("task_total_time", -1L);
                    long jOptLong2 = jSONObjectLIZIZ.optLong("already_watch_time", -1L);
                    if (jOptLong != -1) {
                        jSONObject2.put("task_total_time", jOptLong / 1000);
                    }
                    if (jOptLong2 != -1) {
                        jSONObject2.put("already_watch_time", jOptLong2 / 1000);
                    }
                    if (iReturn != null) {
                        iReturn.onSuccess(jSONObject2, 1, "success");
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (iReturn != null) {
                    iReturn.onFailed(0, "error");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.bar1.fe.bar12", "h", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (iReturn != null) {
                    iReturn.onFailed(0, "error");
                }
            }
        }
    }
}
