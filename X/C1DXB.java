package X;

import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1DXB, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DXB extends AbstractC19264310Ic {
    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) throws Resources.NotFoundException {
        C19264210Ib state = (C19264210Ib) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        Aweme aweme = state.LIZ;
        if (aweme != null && aweme.isRecentCollect() && C19283610Pn.LIZ) {
            final Animation animationLoadAnimation = AnimationUtils.loadAnimation(LJIIIZ(), R.anim.__res_0x7f010286);
            TimonTransmit.android_view_View_postDelayed(LJIIL(), new Runnable() { // from class: X.1DXC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIL().startAnimation(animationLoadAnimation);
                }
            }, 200L);
            C19283610Pn.LIZ = false;
        }
    }
}
