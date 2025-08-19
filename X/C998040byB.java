package X;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0byB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998040byB extends ViewModel {
    public volatile C998050byC a;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        C998050byC c998050byC = this.a;
        if (c998050byC != null) {
            c998050byC.LIZIZ = null;
            c998050byC.LIZJ = false;
            c998050byC.LIZLLL = null;
            c998050byC.LJ = false;
            LivePlayerView livePlayerView = c998050byC.LIZ;
            if (livePlayerView != null) {
                livePlayerView.release();
            }
        }
        this.a = null;
    }

    public final void Yk1(Context context, C903750ZQs config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.a == null) {
            LivePlayerView livePlayerView = new LivePlayerView(context, config);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerView, layoutParams);
            this.a = new C998050byC(livePlayerView);
        }
    }
}
