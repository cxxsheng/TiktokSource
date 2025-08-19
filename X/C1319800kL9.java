package X;

import Y.AUListenerS36S0110000_1;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.widget.GrayLinearLayout;
import com.ss.android.ugc.aweme.hotspot.SpotBottomViewHolder;
import com.ss.android.ugc.aweme.hotspot.slide.SpotBottomInfoLayout;

/* renamed from: X.0kL9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319800kL9 extends AbstractC1319510kKg {
    public SpotBottomInfoLayout a;
    public GrayLinearLayout b;
    public SpotBottomViewHolder c;
    public ValueAnimator d;
    public boolean e;

    public final void W(boolean z) {
        if (getView().getVisibility() == 0 && getView().getAlpha() == 1.0f) {
            if (z) {
                ViewUtils.LJIILJJIL(!z, getView());
                this.e = true;
                return;
            }
        } else if (z) {
            return;
        }
        if (this.e) {
            ViewUtils.LJIILJJIL(true, getView());
        }
        this.e = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00e3  */
    @Override // X.AbstractC1319510kKg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U(X.C1319820kLB r7) {
        /*
            r6 = this;
            java.lang.String r0 = "hotSpotDetailPageContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            android.view.View r1 = r6.getView()
            r0 = 2131403288(0x7f0aa218, float:1.842751E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.ss.android.ugc.aweme.hotspot.slide.SpotBottomInfoLayout r3 = (com.ss.android.ugc.aweme.hotspot.slide.SpotBottomInfoLayout) r3
            r6.a = r3
            if (r3 == 0) goto Le3
            java.util.Map<java.lang.Integer, android.view.View> r0 = r3.a
            if (r0 != 0) goto L21
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r3.a = r0
        L21:
            java.util.Map<java.lang.Integer, android.view.View> r2 = r3.a
            r1 = 2131403290(0x7f0aa21a, float:1.8427514E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.Object r2 = r2.get(r0)
            android.view.View r2 = (android.view.View) r2
            if (r2 != 0) goto L43
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r1)
            if (r2 == 0) goto Le3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.util.Map<java.lang.Integer, android.view.View> r0 = r3.a
            r0.put(r1, r2)
        L43:
            com.ss.android.ugc.aweme.common.widget.GrayLinearLayout r2 = (com.ss.android.ugc.aweme.common.widget.GrayLinearLayout) r2
            r6.b = r2
            com.ss.android.ugc.aweme.hotspot.slide.SpotBottomInfoLayout r1 = r6.a
            if (r1 == 0) goto L60
            r0 = 0
            com.ss.android.ugc.aweme.base.utils.ViewUtils.LJIILIIL(r1, r0)
            com.ss.android.ugc.aweme.hotspot.SpotBottomViewHolder r2 = new com.ss.android.ugc.aweme.hotspot.SpotBottomViewHolder
            com.ss.android.ugc.aweme.hotspot.HotSpotDetailPageFragment r1 = r7.a
            com.ss.android.ugc.aweme.hotspot.slide.SpotBottomInfoLayout r0 = r6.a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r2.<init>(r1, r7, r0)
            r6.c = r2
            r2.LJ()
        L60:
            com.ss.android.ugc.aweme.search.model.HotSpotParam r5 = r7.d
            X.0kKq r4 = r7.h
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r4.p
            androidx.fragment.app.FragmentActivity r2 = r7.b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            Y.AObjectS165S0100000_28 r1 = new Y.AObjectS165S0100000_28
            r0 = 71
            r1.<init>(r6, r0)
            r3.observe(r2, r1)
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r3 = r4.o
            androidx.fragment.app.FragmentActivity r2 = r7.b
            Y.AObjectS165S0100000_28 r1 = new Y.AObjectS165S0100000_28
            r0 = 72
            r1.<init>(r6, r0)
            r3.observe(r2, r1)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r4.a
            androidx.fragment.app.FragmentActivity r2 = r7.b
            Y.AObjectS165S0100000_28 r1 = new Y.AObjectS165S0100000_28
            r0 = 73
            r1.<init>(r6, r0)
            r3.observe(r2, r1)
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.discover.model.HotSearchItem> r3 = r4.w
            androidx.fragment.app.FragmentActivity r2 = r7.b
            kotlin.jvm.internal.ALambdaS501S0200000_28 r1 = new kotlin.jvm.internal.ALambdaS501S0200000_28
            r0 = 37
            r1.<init>(r6, r5, r0)
            X.0Jrt r0 = new X.0Jrt
            r0.<init>(r1)
            r3.observe(r2, r0)
            X.0kL1 r0 = r7.i
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r3 = r0.b
            com.ss.android.ugc.aweme.hotspot.HotSpotDetailPageFragment r2 = r7.a
            Y.AObjectS131S0300000_28 r1 = new Y.AObjectS131S0300000_28
            r0 = 5
            r1.<init>(r4, r7, r6, r0)
            r3.observe(r2, r1)
            X.0kKq r0 = r7.h
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r3 = r0.d
            androidx.fragment.app.FragmentActivity r2 = r7.b
            kotlin.jvm.internal.ALambdaS912S0100000_28 r1 = new kotlin.jvm.internal.ALambdaS912S0100000_28
            r0 = 165(0xa5, float:2.31E-43)
            r1.<init>(r6, r0)
            X.0Jrt r0 = new X.0Jrt
            r0.<init>(r1)
            r3.observe(r2, r0)
            com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor r4 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl.LJJIIJ()
            com.ss.android.ugc.aweme.hotspot.HotSpotDetailPageFragment r3 = r7.a
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r7.c
            java.lang.String r2 = r0.getEventType()
            if (r2 != 0) goto Ld8
            java.lang.String r2 = ""
        Ld8:
            Y.AObjectS165S0100000_28 r1 = new Y.AObjectS165S0100000_28
            r0 = 74
            r1.<init>(r6, r0)
            r4.observeNonHolderClean(r3, r2, r1)
            return
        Le3:
            r2 = 0
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1319800kL9.U(X.0kLB):void");
    }

    public final void V(View view, boolean z) {
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (view == null) {
            return;
        }
        if (z) {
            if (view.getTranslationY() < 10.0f) {
                return;
            }
        } else if (view.getTranslationY() >= view.getHeight() - 1) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS36S0110000_1((SpotBottomInfoLayout) view, z, 1));
        valueAnimatorOfFloat.start();
        this.d = valueAnimatorOfFloat;
    }
}
