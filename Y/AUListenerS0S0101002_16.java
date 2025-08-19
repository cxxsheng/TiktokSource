package Y;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AUListenerS0S0101002_16 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f2;
    public float f3;
    public int i1;
    public Object l0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS0S0101002_16 aUListenerS0S0101002_16, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        View viewLLJJIJIL = ((AlbumSearchScene) aUListenerS0S0101002_16.l0).LLJJIJIL();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        viewLLJJIJIL.setTranslationY(((Float) animatedValue).floatValue());
        View viewLLJJIJIL2 = ((AlbumSearchScene) aUListenerS0S0101002_16.l0).LLJJIJIL();
        float f = aUListenerS0S0101002_16.f2;
        int i = aUListenerS0S0101002_16.i1;
        float f2 = aUListenerS0S0101002_16.f3;
        ViewGroup.LayoutParams layoutParams = viewLLJJIJIL2.getLayoutParams();
        if (layoutParams != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.leftMargin = (int) (f * animatedFraction);
            float f3 = i;
            layoutParams2.width = (int) (f3 - ((f3 - f2) * animatedFraction));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLLJJIJIL2, layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0101002_16 aUListenerS0S0101002_16, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        View viewLLJJIJIL = ((AlbumSearchScene) aUListenerS0S0101002_16.l0).LLJJIJIL();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        viewLLJJIJIL.setTranslationY(((Float) animatedValue).floatValue());
        View viewLLJJIJIL2 = ((AlbumSearchScene) aUListenerS0S0101002_16.l0).LLJJIJIL();
        float f = aUListenerS0S0101002_16.f2;
        float f2 = aUListenerS0S0101002_16.f3;
        int i = aUListenerS0S0101002_16.i1;
        ViewGroup.LayoutParams layoutParams = viewLLJJIJIL2.getLayoutParams();
        if (layoutParams != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.leftMargin = (int) (f - (f * animatedFraction));
            layoutParams2.width = (int) (f2 + ((i - f2) * animatedFraction));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLLJJIJIL2, layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AUListenerS0S0101002_16(float r2, float r3, int r4, com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene r5, int r6) {
        /*
            r1 = this;
            r1.$t = r6
            if (r6 == 0) goto L11
            r0 = r1
            r0.l0 = r5
            r0.f2 = r2
            r0.f3 = r3
            r0.i1 = r4
        Ld:
            r0.<init>()
            return
        L11:
            r0 = r1
            r0.l0 = r5
            r0.f2 = r2
            r0.i1 = r4
            r0.f3 = r3
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS0S0101002_16.<init>(float, float, int, com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene, int):void");
    }
}
