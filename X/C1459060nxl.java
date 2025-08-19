package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nxl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1459060nxl extends AbstractC1459050nxk {
    public final C1458720nxD LIZ;
    public final ViewSize LIZIZ;
    public final ViewGravity LIZJ;

    public C1459060nxl(ViewGravity toGravity, C1458720nxD position, ViewSize size) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(toGravity, "toGravity");
        this.LIZ = position;
        this.LIZIZ = size;
        this.LIZJ = toGravity;
    }
}
