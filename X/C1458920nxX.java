package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nxX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458920nxX extends AbstractC1458910nxW {
    public final C1458720nxD LIZ;
    public final ViewGravity LIZIZ;

    public C1458920nxX(ViewGravity toGravity, C1458720nxD position, ViewSize size) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(toGravity, "toGravity");
        this.LIZ = position;
        this.LIZIZ = toGravity;
    }
}
