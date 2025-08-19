package X;

import android.graphics.Bitmap;
import android.graphics.PointF;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt;
import com.bytedance.android.livesdk.interactivity.api.like.utils.DiggABHelper;
import com.bytedance.android.livesdk.interactivity.like.DiggWidget;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.0rr2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1608650rr2 {
    public final /* synthetic */ DiggWidget LIZ;

    public final void LIZ() {
        Object value = DiggABHelper.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!((Boolean) value).booleanValue()) {
            DiggWidget diggWidget = this.LIZ;
            int i = diggWidget.T + 1;
            diggWidget.T = i;
            if (i % diggWidget.v1 == 0) {
                ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).monitorPerformance("show_digg");
                this.LIZ.T = 0;
            }
        }
        Bitmap bitmapFh = this.LIZ.Fh();
        if (bitmapFh != null) {
            C1608640rr1 c1608640rr1 = this.LIZ.i;
            c1608640rr1.getClass();
            if (c1608640rr1.LIZIZ() && c1608640rr1.LJI.N && !PerformanceTestSettings.TEST_DISABLE_DIGG.getValue().booleanValue()) {
                if (c1608640rr1.LIZIZ) {
                    c1608640rr1.LJ++;
                    return;
                }
                if (bitmapFh.isRecycled()) {
                    return;
                }
                long jNanoTime = System.nanoTime();
                float fLIZ = InteractivityOpt.LIZ(34.0f) + (Random.Default.nextInt(-32, 32) / 2);
                PointF pointF = new PointF(fLIZ, InteractivityOpt.LIZ(192.0f));
                PointF pointF2 = new PointF(fLIZ, InteractivityOpt.LIZ(112.0f));
                C1608970rrY c1608970rrYLIZ = c1608640rr1.LIZ();
                if (c1608970rrYLIZ != null) {
                    c1608970rrYLIZ.LIZIZ(bitmapFh, pointF, pointF2, 0L);
                }
                Boolean bool = C1608720rr9.LIZ;
                C1608720rr9.LIZIZ += System.nanoTime() - jNanoTime;
                C1608720rr9.LIZJ++;
            }
        }
    }

    public C1608650rr2(DiggWidget diggWidget) {
        this.LIZ = diggWidget;
    }
}
