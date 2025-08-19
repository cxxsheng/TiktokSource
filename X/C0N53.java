package X;

import Y.ACListenerS40S0100000_2;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.ChannelBaseVH;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N53, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N53 extends ChannelBaseVH {
    public static final /* synthetic */ int j = 0;
    public final SimpleDraweeView h;
    public final C346640Dbf i;

    @Override // com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.ChannelBaseVH
    public final void h2(ChannelVO channelVO) {
        super.h2(channelVO);
        if (channelVO == null) {
            return;
        }
        String titleImgUrl = channelVO.getTitleImgUrl();
        if (titleImgUrl != null && titleImgUrl.length() != 0) {
            C585190MqY.LIZJ(this.h, titleImgUrl, this.a.k);
        }
        this.i.LIZ(0, this.a, channelVO);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0N53(C04F3 channelCardView, C590830Mze mallContext, C0N5N action) {
        super(channelCardView, mallContext, action);
        Intrinsics.checkNotNullParameter(channelCardView, "channelCardView");
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        Intrinsics.checkNotNullParameter(action, "action");
        SimpleDraweeView titleSdView = channelCardView.getTitleSdView();
        this.h = titleSdView;
        this.i = channelCardView.getContentView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(channelCardView, new ACListenerS40S0100000_2(this, 895));
        j2(titleSdView);
    }
}
