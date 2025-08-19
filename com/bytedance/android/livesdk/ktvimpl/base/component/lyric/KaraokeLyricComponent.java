package com.bytedance.android.livesdk.ktvimpl.base.component.lyric;

import X.C0PTN;
import X.C0PTZ;
import X.C1621630sBy;
import X.C649700PTp;
import X.C649710PTq;
import Y.AObserverS235S0100000_1;
import android.content.Context;
import android.graphics.RectF;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.ktvimpl.base.component.AbsViewComponent;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.singer.KtvComponentCountDownView;
import com.bytedance.component.lyric.ViewPainter;
import defpackage.KaraokeLyricTimer;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS160S0101000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KaraokeLyricComponent extends AbsViewComponent {
    public final C0PTZ g;
    public final ConstraintLayout h;
    public final C649700PTp i;
    public Function1<? super Long, Unit> j;
    public final C649710PTq k;

    @Override // com.bytedance.android.livesdk.ktvimpl.base.component.AbsViewComponent
    public final void LJFF() {
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.component.AbsViewComponent, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.component.AbsViewComponent
    public final void LIZIZ() {
        MutableLiveData<String[]> mutableLiveData = this.k.LJIIIIZZ;
        ALambdaS899S0100000_15 aLambdaS899S0100000_15 = new ALambdaS899S0100000_15(this, 411);
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        mutableLiveData.observe(this.a, new AObserverS235S0100000_1(aLambdaS899S0100000_15, 44));
    }

    public final void LJII() {
        int i;
        if (this.k.LJIIIIZZ.getValue() == null) {
            i = 0;
        } else {
            i = 8;
        }
        if (this.h.getVisibility() != i && this.h.getVisibility() != 0) {
            UtilityKotlinExtentionsKt.LJIIZILJ(300L, false, false, new ALambdaS160S0101000_15(this, i, 3));
        } else {
            this.h.setVisibility(i);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.component.AbsViewComponent
    public final void onDestroy() {
        super.onDestroy();
        C649710PTq c649710PTq = this.k;
        c649710PTq.LIZIZ.setVisibility(8);
        KaraokeLyricTimer karaokeLyricTimer = c649710PTq.LJFF;
        if (karaokeLyricTimer != null) {
            Disposable disposable = karaokeLyricTimer.LIZIZ;
            if (disposable != null && !disposable.isDisposed()) {
                disposable.dispose();
            }
            karaokeLyricTimer.LIZLLL = 0L;
            karaokeLyricTimer.LIZJ = 0L;
        }
        c649710PTq.LJI.release();
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.component.AbsViewComponent
    public final ViewGroup LIZLLL() {
        FrameLayout frameLayout = new FrameLayout(this.b.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        C649700PTp c649700PTp = this.i;
        c649700PTp.getClass();
        frameLayout.addView(c649700PTp.LIZ, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.addView(c649700PTp.LJFF, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = c649700PTp.LIZIZ;
        linearLayout.setOrientation(1);
        C649700PTp.LIZ(linearLayout, c649700PTp.LIZJ);
        C649700PTp.LIZ(linearLayout, c649700PTp.LIZLLL);
        frameLayout.addView(c649700PTp.LIZIZ, new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KaraokeLyricComponent(LifecycleOwner owner, ViewGroup containerView, C0PTN lyricRunContext) {
        super(owner, containerView);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(lyricRunContext, "lyricRunContext");
        this.g = lyricRunContext;
        Context context = containerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ViewPainter viewPainter = new ViewPainter(context, null);
        Context context2 = containerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        KtvComponentCountDownView ktvComponentCountDownView = new KtvComponentCountDownView(context2, null, 6);
        ktvComponentCountDownView.e = new RectF[]{new RectF(UtilityKotlinExtentionsKt.LJIIIZ(13.0f), UtilityKotlinExtentionsKt.LJIIIZ(13.0f), UtilityKotlinExtentionsKt.LJIIIZ(16.0f), UtilityKotlinExtentionsKt.LJIIIZ(19.0f)), new RectF(UtilityKotlinExtentionsKt.LJIIIZ(7.0f), UtilityKotlinExtentionsKt.LJIIIZ(9.0f), UtilityKotlinExtentionsKt.LJIIIZ(10.0f), UtilityKotlinExtentionsKt.LJIIIZ(19.0f)), new RectF(UtilityKotlinExtentionsKt.LJIIIZ(1.0f), UtilityKotlinExtentionsKt.LJIIIZ(4.0f), UtilityKotlinExtentionsKt.LJIIIZ(4.0f), UtilityKotlinExtentionsKt.LJIIIZ(19.0f))};
        ktvComponentCountDownView.g = C1621630sBy.LIZJ(17.0f);
        ktvComponentCountDownView.c.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#01F6E9"));
        ktvComponentCountDownView.setVisibility(8);
        ConstraintLayout constraintLayout = new ConstraintLayout(containerView.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, new ConstraintLayout.LayoutParams(-1, -1));
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(C1621630sBy.LIZJ(230.0f), -1);
        layoutParams.rightToRight = 0;
        layoutParams.bottomToBottom = 0;
        layoutParams.topToTop = 0;
        constraintLayout.addView(viewPainter, layoutParams);
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams2.rightToRight = 0;
        layoutParams2.topToTop = 0;
        constraintLayout.addView(ktvComponentCountDownView, layoutParams2);
        this.h = constraintLayout;
        this.i = new C649700PTp(constraintLayout, containerView);
        this.k = new C649710PTq(constraintLayout, ktvComponentCountDownView, viewPainter, lyricRunContext, new ALambdaS899S0100000_15(this, 412));
    }
}
