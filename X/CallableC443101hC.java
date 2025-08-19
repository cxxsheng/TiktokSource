package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.01hC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class CallableC443101hC<V> implements Callable {
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Throwable c;

    public CallableC443101hC(String str, int i, Throwable th) {
        this.a = str;
        this.b = i;
        this.c = th;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object objCreateFailure;
        String str = this.a;
        int i = this.b;
        Throwable th = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, "preload_view");
            jSONObject.put("action", "use");
            jSONObject.put("tag", str);
            jSONObject.put("cache_status", i);
            if (th != null) {
                jSONObject.put("error_msg", th.getMessage());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_ad_opt_monitor", jSONObject, "com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl", "com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl$monitorUse$1", "call-xLWZpok", "()Lkotlin/Result;", "0");
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.se.AdViewPreloadServiceImpl$monitorUse$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }
}
