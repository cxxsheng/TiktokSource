package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS7S0101000_2;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.res.Resources;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.ChannelBaseVH;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N56, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N56 extends ChannelBaseVH implements InterfaceC590870Mzi {
    public static final /* synthetic */ int k = 0;
    public final C1461605h5 h;
    public final Function0<Boolean> i;
    public final SimpleDraweeView j;

    @Override // X.InterfaceC590870Mzi, X.InterfaceC582820Mmj
    public final void LJJIIJZLJL() {
    }

    @Override // X.InterfaceC590870Mzi, X.InterfaceC582820Mmj
    public final void LJJLIL() {
    }

    @Override // X.InterfaceC590870Mzi
    public final void onRelease() {
    }

    @Override // X.InterfaceC590870Mzi
    public final void G1(View cardView) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.ChannelBaseVH
    public final void h2(ChannelVO channelVO) {
        super.h2(channelVO);
        if (channelVO == null) {
            return;
        }
        String tagUrl = channelVO.getTagUrl();
        int i = 0;
        if (tagUrl != null && tagUrl.length() != 0) {
            C585190MqY.LIZJ(this.j, tagUrl, this.a.k);
        }
        for (Object obj : this.h.getProductContentList()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((C0N54) obj).LIZ(i, this.a, channelVO);
            i = i2;
        }
    }

    @Override // X.InterfaceC590870Mzi
    public final void P0(Boolean bool, boolean z, boolean z2) throws Resources.NotFoundException {
        C0N57 c0n57;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            for (C0N54 c0n54 : this.h.getProductContentList()) {
                AnimatorSet animatorSet3 = null;
                if ((c0n54 instanceof C0N57) && (c0n57 = (C0N57) c0n54) != null) {
                    if (z) {
                        if (c0n57.g == null) {
                            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(c0n57.getContext(), R.animator.__res_0x7f02003b);
                            if (animatorLoadAnimator instanceof AnimatorSet) {
                                animatorSet2 = (AnimatorSet) animatorLoadAnimator;
                            } else {
                                animatorSet2 = null;
                            }
                            c0n57.g = animatorSet2;
                            if (animatorSet2 != null) {
                                animatorSet2.setTarget(c0n57.c);
                            }
                        }
                        if (c0n57.h == null) {
                            Animator animatorLoadAnimator2 = AnimatorInflater.loadAnimator(c0n57.getContext(), R.animator.__res_0x7f02003c);
                            if (animatorLoadAnimator2 instanceof AnimatorSet) {
                                animatorSet = (AnimatorSet) animatorLoadAnimator2;
                            } else {
                                animatorSet = null;
                            }
                            c0n57.h = animatorSet;
                            if (animatorSet != null) {
                                animatorSet.setTarget(c0n57.d);
                            }
                        }
                        if (c0n57.i == null) {
                            Animator animatorLoadAnimator3 = AnimatorInflater.loadAnimator(c0n57.getContext(), R.animator.__res_0x7f02003a);
                            if (animatorLoadAnimator3 instanceof AnimatorSet) {
                                animatorSet3 = (AnimatorSet) animatorLoadAnimator3;
                            }
                            c0n57.i = animatorSet3;
                            if (animatorSet3 != null) {
                                animatorSet3.setTarget(c0n57.e);
                            }
                        }
                        C0N57.LIZJ(c0n57.h);
                        C0N57.LIZJ(c0n57.g);
                        C0N57.LIZJ(c0n57.i);
                    } else {
                        C0N57.LIZIZ(c0n57.h);
                        C0N57.LIZIZ(c0n57.g);
                        C0N57.LIZIZ(c0n57.i);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0N56(C1461605h5 channelCardView, C590830Mze mallContext, C0N5N action, Function0<Boolean> function0) {
        super(channelCardView, mallContext, action);
        Intrinsics.checkNotNullParameter(channelCardView, "channelCardView");
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        Intrinsics.checkNotNullParameter(action, "action");
        this.h = channelCardView;
        this.i = function0;
        this.j = channelCardView.getTitleSdView();
        int i = 0;
        for (Object obj : channelCardView.getProductContentList()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Object obj2 = (C0N54) obj;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.view.View");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) obj2, new ACListenerS7S0101000_2(i, this, 8));
            i = i2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS40S0100000_2(this, 898));
        mallContext.LIZ(this);
        j2(this.j);
    }
}
