package X;

import android.view.SurfaceControl;
import com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlCompat;
import com.bytedance.android.livesdk.player.surfacecontrol.SyncSurfaceControlRender;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZY8, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZY8 {
    public static SyncSurfaceControlRender LIZ(int i, int i2, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (i > 0 && i2 > 0) {
            SyncSurfaceControlRender syncSurfaceControlRender = new SyncSurfaceControlRender();
            SurfaceControl.Builder opaque = new SurfaceControl.Builder().setName(name).setBufferSize(i, i2).setOpaque(false);
            Intrinsics.checkNotNullExpressionValue(opaque, "setOpaque(...)");
            syncSurfaceControlRender.LIZ = new SurfaceControlCompat(opaque);
            return syncSurfaceControlRender;
        }
        return null;
    }
}
