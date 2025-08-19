package X;

import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.utils.FrameLabelBuildHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03XA, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03XA implements C03XO {
    public static final C03XA LIZ = new C03XA();

    @Override // X.C03XO
    public final void LIZ(final boolean z, C13BW result) {
        Intrinsics.checkNotNullParameter(result, "result");
        final int i = (int) result.LIZJ;
        final float f = result.LIZLLL;
        final long j = result.LJ;
        final long j2 = result.LJFF;
        LegoExecutor.INSTANCE.getLegoHandler().post(new Runnable() { // from class: X.03X8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (FrameLabelBuildHelper.LJI == null) {
                    FrameLabelBuildHelper.LJI = new ConcurrentLinkedQueue<>();
                    FrameLabelBuildHelper.LJII = new C03X6(0);
                }
                ConcurrentLinkedQueue<HashMap<String, Object>> concurrentLinkedQueue = FrameLabelBuildHelper.LJI;
                if (concurrentLinkedQueue != null) {
                    concurrentLinkedQueue.add(MapsKt__MapsKt.hashMapOf(TuplesKt.to("fps", Integer.valueOf(i)), TuplesKt.to("ratio", Float.valueOf(f)), TuplesKt.to("duration", Long.valueOf(j)), TuplesKt.to("real_time", Long.valueOf(j2)), TuplesKt.to("time_out", Boolean.valueOf(z))));
                }
                C03X6 c03x6 = FrameLabelBuildHelper.LJII;
                if (c03x6 != null) {
                    int i2 = i;
                    float f2 = f;
                    c03x6.LIZ += i2;
                    c03x6.LIZIZ += f2;
                    c03x6.LIZJ++;
                }
            }
        });
    }
}
