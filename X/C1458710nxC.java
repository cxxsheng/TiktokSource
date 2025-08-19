package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nxC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458710nxC extends FloatWindow {
    public final AnonymousClass0419 g;

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow
    public final View LIZLLL() {
        return this.g;
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow
    public final void LIZ() {
        super.LIZ();
        LJ(new C1458720nxD(0, 0));
        LJFF(new ViewSize(1, 1, false, false));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1458710nxC(FragmentActivity context, ViewGravity gravity) {
        super(context, gravity);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        this.g = new AnonymousClass0419(context);
    }
}
