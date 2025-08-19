package X;

import Y.ACallableS225S0000000_40;
import Y.ACallableS60S0101000_40;
import android.os.SystemClock;
import bolts.Task;
import com.bytedance.apm.ApmAgent;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.Callable;

/* renamed from: X.13qA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20175513qA {
    public static volatile C20175513qA LIZLLL;
    public int LIZ;
    public long LIZIZ;
    public boolean LIZJ;

    public static C20175513qA LIZ() {
        if (LIZLLL == null) {
            synchronized (C20175513qA.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C20175513qA();
                    Task.callInBackground(new ACallableS225S0000000_40(1));
                }
            }
        }
        return LIZLLL;
    }

    public final void LIZIZ(int i) {
        Task.callInBackground(new ACallableS60S0101000_40(this, i, 1));
    }

    public final void LIZJ(final long j, final int i, final int i2, final double d) {
        this.LIZ = i2;
        this.LIZIZ = SystemClock.elapsedRealtime();
        Task.callInBackground(new Callable() { // from class: X.13q9
            public final /* synthetic */ int f = 0;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                C20175513qA c20175513qA = this.a;
                double d2 = d;
                long j2 = j;
                int i3 = i;
                int i4 = i2;
                int i5 = this.f;
                c20175513qA.LIZJ = true;
                if (ApmAgent.getServiceSwitch("weak_network_notification")) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("network_speed", (int) d2);
                    eventMapBuilderNewBuilder.appendParam("network_speed_timestamp", String.valueOf(j2));
                    eventMapBuilderNewBuilder.appendParam("network_status", i3);
                    eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, i4);
                    eventMapBuilderNewBuilder.appendParam("notification_content", i5);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("weak_network_notification", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.WeakNetBehaviorReport", "com.ss.android.ugc.aweme.utils.WeakNetBehaviorReport", "lambda$reportWeakNet$1", "(DJIII)Ljava/lang/Object;", "0");
                    return null;
                }
                return null;
            }
        });
    }
}
