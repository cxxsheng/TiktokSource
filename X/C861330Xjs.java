package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xjs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861330Xjs {
    public final ICustomProgressBar LIZ;

    public final void LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ICustomProgressBar iCustomProgressBar = this.LIZ;
        if (iCustomProgressBar != null) {
            iCustomProgressBar.showProgressBar(aweme);
        }
    }

    public final void LIZJ(int i) {
        Boolean boolValueOf;
        ICustomProgressBar iCustomProgressBar;
        ViewPager.OnPageChangeListener onPageChangeListenerAsOnPageChangeListener;
        ICustomProgressBar iCustomProgressBar2 = this.LIZ;
        if (iCustomProgressBar2 != null) {
            boolValueOf = Boolean.valueOf(iCustomProgressBar2.canShow());
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf) && (iCustomProgressBar = this.LIZ) != null && (onPageChangeListenerAsOnPageChangeListener = iCustomProgressBar.asOnPageChangeListener()) != null) {
            onPageChangeListenerAsOnPageChangeListener.onPageSelected(i);
        }
    }

    public C861330Xjs(ViewGroup rootView, Function1<? super ViewGroup, ? extends ICustomProgressBar> progressBarSupplier) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(progressBarSupplier, "progressBarSupplier");
        ICustomProgressBar iCustomProgressBarInvoke = progressBarSupplier.invoke(rootView);
        if (iCustomProgressBarInvoke != null) {
            View view = iCustomProgressBarInvoke.getView();
            if (view != null) {
                rootView.addView(view);
            }
        } else {
            iCustomProgressBarInvoke = null;
        }
        this.LIZ = iCustomProgressBarInvoke;
    }

    public final void LIZIZ(int i, float f, int i2) {
        Boolean boolValueOf;
        ICustomProgressBar iCustomProgressBar;
        ViewPager.OnPageChangeListener onPageChangeListenerAsOnPageChangeListener;
        ICustomProgressBar iCustomProgressBar2 = this.LIZ;
        if (iCustomProgressBar2 != null) {
            boolValueOf = Boolean.valueOf(iCustomProgressBar2.canShow());
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf) && (iCustomProgressBar = this.LIZ) != null && (onPageChangeListenerAsOnPageChangeListener = iCustomProgressBar.asOnPageChangeListener()) != null) {
            onPageChangeListenerAsOnPageChangeListener.onPageScrolled(i, f, i2);
        }
    }
}
