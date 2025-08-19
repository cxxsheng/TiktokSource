package X;

import com.bytedance.android.livesdk.interactivity.api.like.utils.DiggABHelper;
import com.bytedance.android.livesdk.interactivity.like.DiggWidget;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rr0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1608630rr0 extends AbstractC1608940rrV {
    public boolean LIZ;
    public final /* synthetic */ DiggWidget LIZIZ;

    public final boolean LIZ() {
        DiggWidget diggWidget = this.LIZIZ;
        if (diggWidget.B) {
            return false;
        }
        if (diggWidget.P0.LIZJ) {
            boolean z = DiggABHelper.LIZ;
            if (DiggABHelper.LJ) {
                return false;
            }
        }
        Boolean boolLIZ = LivePluginProperties.LIVE_DIGG_HAPTIC_FEEDBACK_OPEN.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    public C1608630rr0(DiggWidget diggWidget) {
        this.LIZIZ = diggWidget;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final android.graphics.Bitmap r20, android.view.MotionEvent r21, android.graphics.PointF r22) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1608630rr0.LIZIZ(android.graphics.Bitmap, android.view.MotionEvent, android.graphics.PointF):void");
    }
}
