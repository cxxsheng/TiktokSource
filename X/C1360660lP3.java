package X;

import Y.AUListenerS213S0100000_29;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment;

/* renamed from: X.0lP3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1360660lP3 implements C0XDY {
    public boolean LIZ;
    public final /* synthetic */ CreateGroupAndShareSelectFragment LIZIZ;

    @Override // X.C0XDY
    public final void onHide() {
        if (!this.LIZ) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this.LIZIZ, 89));
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.start();
        this.LIZ = false;
    }

    @Override // X.C0XDY
    public final void onShow() {
        if (this.LIZ) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this.LIZIZ, 90));
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.start();
        this.LIZ = true;
    }

    public C1360660lP3(CreateGroupAndShareSelectFragment createGroupAndShareSelectFragment) {
        this.LIZIZ = createGroupAndShareSelectFragment;
    }
}
