package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nxT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458880nxT extends FloatWindow {
    public final C1457110nuc g;

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow
    public final View LIZLLL() {
        return this.g;
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow
    public final float LIZJ() {
        int width = this.g.getWidth();
        if (width != 0) {
            return width;
        }
        this.g.measure(View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
        int measuredWidth = this.g.getMeasuredWidth();
        if (measuredWidth != 0) {
            return measuredWidth;
        }
        return this.e.LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1458880nxT(FragmentActivity context, ViewGravity gravity) {
        super(context, gravity);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        this.g = new C1457110nuc(context);
    }
}
