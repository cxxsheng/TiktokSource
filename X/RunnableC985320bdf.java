package X;

import com.bytedance.locallife.aweme.groupon.basic.utils.ThreadUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.0bdf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC985320bdf implements Runnable {
    public static final RunnableC985320bdf a = new RunnableC985320bdf();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        CrashlyticsWrapper.log(4, "NearbyC2TabMemoryDetail", "task run");
        C985260bdZ.LJFF();
        ThreadUtils.LIZ(new Runnable() { // from class: X.0bdg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final Map mapLIZ = C985260bdZ.LIZ();
                TransmitHandler transmitHandler = C985260bdZ.LIZ;
                if (transmitHandler != null) {
                    transmitHandler.post(new Runnable() { // from class: X.0bdh
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C985260bdZ.LIZIZ(C985260bdZ.LIZLLL("by_timer"), mapLIZ);
                        }
                    });
                }
            }
        });
    }
}
