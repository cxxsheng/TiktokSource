package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.ui.SlidesClickPreviewView;
import com.bytedance.ies.ugc.aweme.photos.ui.indicator.dotline.DotLineIndicatorView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.photos.IPhotosViewPager;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e0M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076270e0M implements ICustomProgressBar, ViewPager.OnPageChangeListener {
    public final Function1<Aweme, Boolean> a;
    public final DotLineIndicatorView b;
    public final SlidesClickPreviewView c;
    public int d;
    public boolean e;

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar
    public final ViewPager.OnPageChangeListener asOnPageChangeListener() {
        return this;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar
    public final boolean canShow() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar
    public final int getCurrentPosition() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar
    public final View getView() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar
    public final void reset() {
        this.e = false;
        this.b.select(0, false);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        this.d = i;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar
    public final void LIZJ(boolean z) {
        this.c.setIsTouchable(true);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar
    public final void LIZ(IPhotosViewPager photosView) {
        Intrinsics.checkNotNullParameter(photosView, "photosView");
        if (!this.e) {
            return;
        }
        photosView.addOnPageChangeListener(this);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar
    public final void LIZIZ(InterfaceC1076330e0S listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c.setClickable(true);
        this.c.setProgressBarGestureListener(listener);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar
    public final void showProgressBar(Aweme aweme) {
        Integer numValueOf;
        List<ImageUrlStruct> list;
        boolean zBooleanValue = this.a.invoke(aweme).booleanValue();
        this.e = zBooleanValue;
        if (!zBooleanValue) {
            ViewExtensionsKt.makeGone(this.c);
            return;
        }
        ViewExtensionsKt.LJIIIIZZ(this.c);
        if (aweme != null && (list = aweme.images) != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        this.b.setCount(C0G0D.LJI(numValueOf));
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ICustomProgressBar
    public final void setCurrentPosition(int i, boolean z) {
        this.d = i;
        this.b.select(i, z);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        this.b.scroll(i, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1076270e0M(ViewGroup container, int i, Function1<? super Aweme, Boolean> canShowBlock) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(canShowBlock, "canShowBlock");
        this.a = canShowBlock;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), i, container, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gal);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (DotLineIndicatorView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gam);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (SlidesClickPreviewView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
