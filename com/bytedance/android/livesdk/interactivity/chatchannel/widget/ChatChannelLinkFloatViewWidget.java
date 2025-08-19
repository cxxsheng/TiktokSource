package com.bytedance.android.livesdk.interactivity.chatchannel.widget;

import X.AbstractC1443570nYm;
import X.C04YG;
import X.C05F3;
import X.C1438100nPx;
import X.C1578920r55;
import X.C1579790r6U;
import X.C1580910r8I;
import X.C1621630sBy;
import X.C1634230sWI;
import X.InterfaceC1580870r8E;
import X.InterfaceC918970Zue;
import Y.AConsumerS119S0100000_32;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatChannelLinkFloatViewWidget extends AbsChatChannelLinkFloatViewWidget {

    /* renamed from: m, reason: collision with root package name */
    public boolean f6604m;
    public C1578920r55 n;
    public C1438100nPx o;
    public AnimatorSet p;
    public AnimatorSet q;
    public final CompositeDisposable r = new CompositeDisposable();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38d4;
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelLinkFloatViewWidget, com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelLinkFloatViewWidget
    public final boolean Ig() {
        return this.f6604m;
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelLinkFloatViewWidget
    public final C1578920r55 Kg() {
        return this.n;
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelLinkFloatViewWidget
    public final long Lg() {
        Object obj = this.dataCenter.get("multi_selected_tab_id", (String) (-1L));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ((Number) obj).longValue();
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelLinkFloatViewWidget
    public final void zh() {
        if (!this.e) {
            return;
        }
        ViewGroup containerView = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        UtilityKotlinExtentionsKt.LJIJI(containerView);
        UtilityKotlinExtentionsKt.LJIJI(uh());
        UtilityKotlinExtentionsKt.LJIJI(th());
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = false;
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelLinkFloatViewWidget
    public final void Bh() {
        if (this.e) {
            return;
        }
        ViewGroup containerView = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        UtilityKotlinExtentionsKt.LJIL(containerView);
        UtilityKotlinExtentionsKt.LJIJI(uh());
        UtilityKotlinExtentionsKt.LJIJI(th());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(uh(), C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 631)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(th(), C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 632)));
        Jh();
        Ah();
        this.e = true;
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelLinkFloatViewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        C1438100nPx c1438100nPx;
        C1438100nPx c1438100nPx2 = this.o;
        if (c1438100nPx2 != null && c1438100nPx2.LJII() && (c1438100nPx = this.o) != null) {
            c1438100nPx.LIZLLL();
        }
        AnimatorSet animatorSet3 = this.q;
        if (animatorSet3 != null && animatorSet3.isRunning() && (animatorSet2 = this.q) != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet4 = this.p;
        if (animatorSet4 != null && animatorSet4.isRunning() && (animatorSet = this.p) != null) {
            animatorSet.cancel();
        }
        this.n = null;
        this.e = false;
        this.r.clear();
        super.onUnload();
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelLinkFloatViewWidget
    public final void Jg() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.p;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.p) != null) {
            animatorSet.cancel();
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(th(), "translationX", -C1621630sBy.LIZJ(12.0f), 0.0f).setDuration(400L);
        AnimatorUtilsKt.doOnStart(duration, new ALambdaS916S0100000_32(this, 625));
        Intrinsics.checkNotNullExpressionValue(duration, "doOnStart(...)");
        ObjectAnimator objectAnimator = duration;
        objectAnimator.setInterpolator(PathInterpolatorCompat.create(0.33f, 1.0f, 0.68f, 1.0f));
        objectAnimator.setStartDelay(200L);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(uh(), "translationX", 0.0f, -this.contentView.getWidth()).setDuration(400L);
        AnimatorUtilsKt.doOnEnd(duration2, new ALambdaS916S0100000_32(this, 624));
        Intrinsics.checkNotNullExpressionValue(duration2, "doOnEnd(...)");
        ObjectAnimator objectAnimator2 = duration2;
        objectAnimator2.setInterpolator(PathInterpolatorCompat.create(0.76f, 0.0f, 0.24f, 1.0f));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.p = animatorSet3;
        animatorSet3.playTogether(objectAnimator, objectAnimator2);
        AnimatorSet animatorSet4 = this.p;
        if (animatorSet4 != null) {
            animatorSet4.start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Jh() {
        AnimatorSet animatorSet;
        boolean z;
        Object objLIZIZ;
        IChannelLinkService iChannelLinkService;
        BehaviorSubject<IChannelLinkService.ICurrentUserLinkStatus> behaviorSubjectLJIIIZ;
        PropertyOwner propertyOwnerXk;
        AbstractC1443570nYm abstractC1443570nYm;
        if (this.g == null) {
            InterfaceC1580870r8E interfaceC1580870r8ELJI = ChatChannelUtils.LJI(getRoomContext());
            IChannelLinkService.ICurrentUserLinkStatus value = null;
            if (interfaceC1580870r8ELJI != null && (propertyOwnerXk = interfaceC1580870r8ELJI.Xk()) != null && (abstractC1443570nYm = (AbstractC1443570nYm) propertyOwnerXk.c) != null) {
                objLIZIZ = C1579790r6U.LIZIZ(abstractC1443570nYm);
            } else {
                objLIZIZ = null;
            }
            if ((objLIZIZ instanceof IChannelLinkService) && (iChannelLinkService = (IChannelLinkService) objLIZIZ) != null && (behaviorSubjectLJIIIZ = iChannelLinkService.LJIIIZ()) != null) {
                value = behaviorSubjectLJIIIZ.getValue();
            }
            this.g = value;
        }
        IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus = this.g;
        if (iCurrentUserLinkStatus != null && iCurrentUserLinkStatus.getLinkStatus() == 2) {
            IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus2 = this.g;
            if (iCurrentUserLinkStatus2 != null && iCurrentUserLinkStatus2.getSilenceStatus() == 0) {
                z = true;
            } else {
                z = false;
            }
            C1580910r8I.LJ(Lg(), "other_tab", true, z);
        } else {
            C1580910r8I.LJI(Lg(), "ball");
        }
        AnimatorSet animatorSet2 = this.q;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.q) != null) {
            animatorSet.cancel();
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(th(), "translationX", 0.0f, -C1621630sBy.LIZJ(12.0f)).setDuration(200L);
        AnimatorUtilsKt.doOnEnd(duration, new ALambdaS916S0100000_32(this, 635));
        Intrinsics.checkNotNullExpressionValue(duration, "doOnEnd(...)");
        ObjectAnimator objectAnimator = duration;
        objectAnimator.setInterpolator(PathInterpolatorCompat.create(0.25f, 1.0f, 0.5f, 1.0f));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(uh(), "translationX", -this.contentView.getWidth(), 0.0f).setDuration(400L);
        AnimatorUtilsKt.doOnStart(duration2, new ALambdaS916S0100000_32(this, 634));
        Intrinsics.checkNotNullExpressionValue(duration2, "doOnStart(...)");
        ObjectAnimator objectAnimator2 = duration2;
        objectAnimator2.setInterpolator(PathInterpolatorCompat.create(0.22f, 1.0f, 0.36f, 1.0f));
        objectAnimator2.setStartDelay(100L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.q = animatorSet3;
        animatorSet3.playTogether(objectAnimator, objectAnimator2);
        AnimatorSet animatorSet4 = this.q;
        if (animatorSet4 != null) {
            AnimatorUtilsKt.doOnEnd(animatorSet4, new ALambdaS916S0100000_32(this, 633));
        }
        AnimatorSet animatorSet5 = this.q;
        if (animatorSet5 != null) {
            animatorSet5.start();
        }
    }

    public final void Ih(String str) {
        C1438100nPx c1438100nPx;
        C1438100nPx c1438100nPx2 = this.o;
        if (c1438100nPx2 != null && c1438100nPx2.LJII() && (c1438100nPx = this.o) != null) {
            c1438100nPx.LIZLLL();
        }
        Context context = this.context;
        if (context != null) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3a95, (ViewGroup) null);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0l2_res_0x7f0aad4a)).setText(str);
            C1438100nPx c1438100nPx3 = new C1438100nPx(context);
            c1438100nPx3.d = viewInflate;
            c1438100nPx3.e = 0;
            c1438100nPx3.f6901m = 3L;
            c1438100nPx3.l = true;
            c1438100nPx3.LIZ();
            this.o = c1438100nPx3;
            c1438100nPx3.LJIIIIZZ(uh(), 0, 2, C1621630sBy.LIZJ(4.0f), 0);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ovr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.owu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        HSImageView hSImageView = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(hSImageView, "<set-?>");
        this.b = hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ow8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ProgressBar progressBar = (ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(progressBar, "<set-?>");
        this.c = progressBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.v_f_res_0x7f0a918b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        LiveAccessibilityHelper.LIZIZ(th(), C1621630sBy.LJJIII(R.string.__res_0x7f119321), true);
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelLinkFloatViewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        RoomContext roomContextLIZLLL;
        UtilityKotlinExtentionsKt.LJIJI(uh());
        UtilityKotlinExtentionsKt.LJIJI(th());
        Disposable disposableLJIILLIIL = ChatChannelUtils.LJIILLIIL(new ALambdaS916S0100000_32(this, 626), getRoomContext());
        if (disposableLJIILLIIL != null) {
            RxUtilKt.LIZIZ(disposableLJIILLIIL, this.j);
        }
        super.onLoad(objArr);
        if (PadConfigUtils.LIZJ() && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null) {
            ((InterfaceC918970Zue) roomContextLIZLLL.mm1().onValueChanged().as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 630), 292));
        }
    }

    public final void Hh(boolean z, C1578920r55 c1578920r55) {
        C1578920r55 c1578920r552;
        PublicScreenAreaPageType publicScreenAreaPageType;
        if (this.f6604m == z && (c1578920r552 = this.n) != null && (publicScreenAreaPageType = c1578920r552.LIZ) != null && publicScreenAreaPageType.ordinal() == c1578920r55.LIZ.ordinal()) {
            return;
        }
        this.n = c1578920r55;
        this.f6604m = z;
        Dh();
    }
}
