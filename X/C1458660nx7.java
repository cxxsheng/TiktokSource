package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.view.FullPanelView;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch.GestureConstraintLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458660nx7 extends FloatWindow {
    public final FullPanelView g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow
    public final View LIZLLL() {
        return this.g;
    }

    public final GestureConstraintLayout LJII() {
        GestureConstraintLayout gestureConstraintLayout = (GestureConstraintLayout) this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(gestureConstraintLayout, "<get-gestureView>(...)");
        return gestureConstraintLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType LJI() {
        /*
            r2 = this;
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.view.FullPanelView r1 = r2.g
            r1.getClass()
            boolean r0 = com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting.LJI()
            if (r0 == 0) goto L16
            X.0nwU r0 = r1.k
            if (r0 == 0) goto L13
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType r0 = r0.c
        L11:
            if (r0 != 0) goto L15
        L13:
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType r0 = com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType.UNKNOWN
        L15:
            return r0
        L16:
            X.0nwV r0 = r1.j
            if (r0 == 0) goto L13
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType r0 = r0.f
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1458660nx7.LJI():com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1458660nx7(FragmentActivity context, ViewGravity gravity) {
        super(context, gravity);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        this.g = new FullPanelView(context, gravity);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 78));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 79));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 77));
    }
}
