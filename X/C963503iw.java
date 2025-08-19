package X;

import android.animation.AnimatorSet;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;

/* renamed from: X.03iw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C963503iw {
    public WeakReference<AnimatorSet> LIZ;
    public WeakReference<AnimatorSet> LIZIZ;

    public final void LIZ(View view, View view2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        WeakReference<AnimatorSet> weakReference = this.LIZ;
        if (weakReference != null && (animatorSet2 = weakReference.get()) != null && animatorSet2.isRunning()) {
            animatorSet2.cancel();
        }
        this.LIZ = null;
        WeakReference<AnimatorSet> weakReference2 = this.LIZIZ;
        if (weakReference2 != null && (animatorSet = weakReference2.get()) != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        this.LIZIZ = null;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d30)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.clearAnimation();
        }
        if (view2 != null) {
            view2.clearAnimation();
        }
    }
}
