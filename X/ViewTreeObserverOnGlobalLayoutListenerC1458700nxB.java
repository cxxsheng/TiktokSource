package X;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nxB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1458700nxB extends FloatWindow implements ViewTreeObserver.OnGlobalLayoutListener {
    public final AnonymousClass0419 g;

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow
    public final View LIZLLL() {
        return this.g;
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow
    public final void LIZIZ() {
        super.LIZIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.g.getViewTreeObserver(), this);
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow
    public final void LIZ() {
        super.LIZ();
        LJ(new C1458720nxD(-C1621630sBy.LIZJ(100.0f), 0));
        LJFF(new ViewSize(1, 1, false, false));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.g.getViewTreeObserver(), this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.g, iArr);
        int i = C1458830nxO.LIZ;
        boolean z = false;
        if (iArr[0] == 0) {
            z = true;
        }
        C1458830nxO.LJIILJJIL = z;
        if (z) {
            FloatWindowTrace.LJII(-100, "game_float_window_window_safe_border", "fix border");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.g.getViewTreeObserver(), this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewTreeObserverOnGlobalLayoutListenerC1458700nxB(FragmentActivity context, ViewGravity gravity) {
        super(context, gravity);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        this.g = new AnonymousClass0419(context);
    }
}
