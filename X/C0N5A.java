package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.ChannelBaseVH;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N5A, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N5A extends ChannelBaseVH implements InterfaceC590870Mzi {
    public static final /* synthetic */ int k = 0;
    public final SimpleDraweeView h;
    public final C0N59 i;
    public final C0N59 j;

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
        boolean z;
        super.h2(channelVO);
        if (channelVO != null) {
            String titleImgUrl = channelVO.getTitleImgUrl();
            if (titleImgUrl != null && titleImgUrl.length() != 0) {
                C585190MqY.LIZJ(this.h, titleImgUrl, this.a.k);
            }
            if (channelVO != null) {
                String itemImageUrl = channelVO.getItemImageUrl(0);
                if (itemImageUrl != null && itemImageUrl.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    if (channelVO == null) {
                        return;
                    }
                } else {
                    C585190MqY.LIZJ(this.i.getAvatarSdView(), itemImageUrl, this.a.k);
                    String itemTag = channelVO.getItemTag(0);
                    if (itemTag != null && itemTag.length() != 0) {
                        this.i.getTagView().setText(itemTag);
                        this.i.getTagView().setVisibility(0);
                    } else {
                        this.i.getTagView().setVisibility(8);
                    }
                }
                String itemImageUrl2 = channelVO.getItemImageUrl(1);
                if (itemImageUrl2 != null && itemImageUrl2.length() != 0) {
                    C585190MqY.LIZJ(this.j.getAvatarSdView(), itemImageUrl2, this.a.k);
                    String itemTag2 = channelVO.getItemTag(1);
                    if (itemTag2 != null && itemTag2.length() != 0) {
                        this.j.getTagView().setText(itemTag2);
                        this.j.getTagView().setVisibility(0);
                    } else {
                        this.j.getTagView().setVisibility(8);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0N5A(C1108204Ez channelCardView, C590830Mze mallContext, C0N5N action) {
        super(channelCardView, mallContext, action);
        Intrinsics.checkNotNullParameter(channelCardView, "channelCardView");
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        Intrinsics.checkNotNullParameter(action, "action");
        SimpleDraweeView titleSdView = channelCardView.getTitleSdView();
        this.h = titleSdView;
        C0N59 leftItemLiveContent = channelCardView.getLeftItemLiveContent();
        this.i = leftItemLiveContent;
        C0N59 rightItemLiveContent = channelCardView.getRightItemLiveContent();
        this.j = rightItemLiveContent;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(leftItemLiveContent, new ACListenerS40S0100000_2(this, 896));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rightItemLiveContent, new ACListenerS40S0100000_2(this, 897));
        mallContext.LIZ(this);
        j2(titleSdView);
    }

    @Override // X.InterfaceC590870Mzi
    public final void P0(Boolean bool, boolean z, boolean z2) {
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            if (z) {
                this.i.LIZIZ();
                this.j.LIZIZ();
                return;
            }
            C0N59 c0n59 = this.i;
            C0N59.LIZ(c0n59.f);
            C0N59.LIZ(c0n59.e);
            C0N59.LIZ(c0n59.g);
            C0N59 c0n592 = this.j;
            C0N59.LIZ(c0n592.f);
            C0N59.LIZ(c0n592.e);
            C0N59.LIZ(c0n592.g);
        }
    }
}
