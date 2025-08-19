package X;

import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.log.TimonLogLifecycleService;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.report.TMDataCollector;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0iP6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1245370iP6 implements InterfaceC1245120iOh {
    public final /* synthetic */ int LIZ;
    public final /* synthetic */ int LIZIZ;
    public final /* synthetic */ String LIZJ;

    @Override // X.InterfaceC1245120iOh
    public final void LIZ(final Function0<Unit> function0) {
        ((Handler) TimonLogLifecycleService.LIZJ.getValue()).post(new Runnable() { // from class: X.0iP7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                try {
                    function0.invoke();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.tim.log.TimonLogLifecycleService$init$executor$1$post$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z = TMEnv.LIZ;
                    if (!TMEnv.LIZ) {
                        TMDataCollector.INSTANCE.reportException("timon_log_error", e, "TMLogException", MapsKt__MapsKt.mapOf(TuplesKt.to("cache_size", String.valueOf(this.a.LIZ)), TuplesKt.to("batch_size", String.valueOf(this.a.LIZIZ)), TuplesKt.to("serializer", this.a.LIZJ), TuplesKt.to("timon_version", "4.0.26")), false);
                        return;
                    }
                    throw e;
                }
            }
        });
    }

    public C1245370iP6(int i, int i2, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
    }
}
