package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.experiment.ImEmojiShopAutoIntervalSetting;
import com.ss.android.ugc.aweme.emoji.experiment.ImEmojiShopBannerSetting;
import com.ss.android.ugc.aweme.emoji.store.model.StoreBanner;
import com.ss.android.ugc.aweme.emoji.store.store.BannerViewPager;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vLM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742770vLM extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int e = 0;
    public final View a;
    public final BannerViewPager b;
    public final C1742850vLU c;
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0vLU, X.0vLX, X.0vLX<?, ?>] */
    public C1742770vLM(View rootView, C0BCD listener) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y6q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        BannerViewPager bannerViewPager = (BannerViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = bannerViewPager;
        ?? r2 = new AbstractC1742880vLX<StoreBanner, C1742860vLV>() { // from class: X.0vLU
            @Override // X.AbstractC1742880vLX
            public final int LLLLJI() {
                return R.layout.__res_0x7f0d0f94;
            }

            @Override // X.AbstractC1742880vLX
            public final C1742860vLV LLLLIL(View itemView, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                int i = C1742860vLV.c;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0f94, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1742860vLV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.AbstractC1742880vLX
            public final void LLLLL(RecyclerView.ViewHolder viewHolder, Object obj) {
                C1742860vLV holder = (C1742860vLV) viewHolder;
                StoreBanner data = (StoreBanner) obj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(data, "data");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS40S0100000_2(data, 1958));
                Intrinsics.checkNotNullExpressionValue(holder.a.getContext(), "getContext(...)");
                Integer bannerWidth = data.getBannerWidth();
                Integer bannerHeight = data.getBannerHeight();
                if (bannerWidth != null && bannerHeight != null && bannerWidth.intValue() > 0 && bannerHeight.intValue() > 0) {
                    double dDip2Px = UIUtils.dip2Px(r5, UIUtils.px2dip(r5, UIUtils.getScreenWidth(r5)) - 32) * ((bannerHeight.intValue() * 1.0d) / bannerWidth.intValue());
                    RemoteImageView remoteImageView = holder.b;
                    ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
                    layoutParams.height = (int) dDip2Px;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
                }
                ImFrescoUtils.INSTANCE.bindImage(holder.b, data.getBannerUrl(), "BannerViewHolder");
                C1474605jB.LIZIZ(holder.itemView, data.getDisplayName());
            }
        };
        this.c = r2;
        boolean zBooleanValue = ((Boolean) ImEmojiShopBannerSetting.LIZ.getValue()).booleanValue();
        this.d = zBooleanValue;
        bannerViewPager.l = true;
        bannerViewPager.f9700m = true;
        bannerViewPager.n = true;
        bannerViewPager.d = r2;
        r2.c = bannerViewPager;
        if (((ArrayList) r2.a).size() > 0) {
            bannerViewPager.LIZ();
        }
        if (zBooleanValue) {
            bannerViewPager.k = ((Number) ImEmojiShopAutoIntervalSetting.LIZ.getValue()).intValue() * 1000;
            ViewExtensionKt.setMargin(bannerViewPager, 0, 0, 0, -1);
        }
    }
}
