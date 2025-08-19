package X;

import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.itemview.BigCardTitleView$playLottie$1$sub$1;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.ChannelBaseVH;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N5E, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N5E extends ChannelBaseVH implements InterfaceC590870Mzi {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f1820m = 0;
    public final C0DYI h;
    public final C0N5N i;
    public final int j;
    public final int k;
    public final C0N5J l;

    @Override // X.InterfaceC590870Mzi, X.InterfaceC582820Mmj
    public final void LJJIIJZLJL() {
        this.l.b = false;
    }

    @Override // X.InterfaceC590870Mzi, X.InterfaceC582820Mmj
    public final void LJJLIL() {
        this.l.LJ();
    }

    @Override // X.InterfaceC590870Mzi
    public final void onRelease() {
        BigCardTitleView$playLottie$1$sub$1 bigCardTitleView$playLottie$1$sub$1 = this.l.j;
        if (bigCardTitleView$playLottie$1$sub$1 != null) {
            ECEventCenter.unregisterJsEventSubscriber("ec.mallAllowEffectShow", bigCardTitleView$playLottie$1$sub$1);
        }
    }

    @Override // X.InterfaceC590870Mzi
    public final void G1(View cardView) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.ChannelBaseVH
    public final void h2(ChannelVO channelVO) {
        String itemImageUrl;
        super.h2(channelVO);
        this.h.getTitleContainer().LIZ(channelVO, this.a, this.i);
        int i = 0;
        for (Object obj : this.h.getContentContainers()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0DYH c0dyh = (C0DYH) obj;
            String itemPrice = null;
            if (channelVO != null) {
                itemImageUrl = channelVO.getItemImageUrl(i);
            } else {
                itemImageUrl = null;
            }
            if (itemImageUrl != null && itemImageUrl.length() != 0) {
                C585190MqY.LIZJ(c0dyh.getProductSDView(), itemImageUrl, this.a.k);
            }
            if (channelVO != null) {
                itemPrice = channelVO.getItemPrice(i);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "¥");
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(this.j), 0, spannableStringBuilder.length(), 17);
            if (itemPrice != null && itemPrice.length() != 0) {
                spannableStringBuilder.append((CharSequence) itemPrice);
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(this.k), 1, spannableStringBuilder.length(), 17);
                c0dyh.getPriceTextView().setText(spannableStringBuilder);
            }
            i = i2;
        }
    }

    @Override // X.InterfaceC590870Mzi
    public final void P0(Boolean bool, boolean z, boolean z2) {
        this.l.LIZLLL(bool, z, z2);
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.ChannelBaseVH
    public final void i2(int i, long j, Map<String, ? extends Object> map) {
        super.i2(i, j, map);
        this.l.LIZJ(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0N5E(C0DYI channelCardView, C590830Mze mallContext, C0N5N action) {
        super(channelCardView, mallContext, action);
        Intrinsics.checkNotNullParameter(channelCardView, "channelCardView");
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        Intrinsics.checkNotNullParameter(action, "action");
        this.h = channelCardView;
        this.i = action;
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Context context = this.d;
        eCDensityUtil.getClass();
        this.j = ECDensityUtil.LIZJ(10, context, true);
        this.k = ECDensityUtil.LIZJ(13, this.d, true);
        this.l = channelCardView.getTitleContainer();
        int i = 0;
        for (Object obj : channelCardView.getContentContainers()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) obj, new ACListenerS7S0101000_2(i, this, 7));
            i = i2;
        }
        j2(this.h.getTitleContainer());
        mallContext.LIZ(this);
    }
}
