package X;

import Y.ACListenerS81S0100000_44;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.image.IAdImageDownloadListener;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.ss.android.excitingvideo.BannerAdListener;
import com.ss.android.excitingvideo.FeedBannerAdView;

/* renamed from: X.18ty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21473118ty implements IAdImageDownloadListener {
    public final /* synthetic */ AdImageParams LIZ;
    public final /* synthetic */ int LIZIZ;
    public final /* synthetic */ FeedBannerAdView LIZJ;

    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDownloadListener
    public final void onFailed() {
        BannerAdListener bannerAdListener = this.LIZJ.mListener;
        if (bannerAdListener != null) {
            bannerAdListener.error(8, "图片加载失败");
        }
    }

    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDownloadListener
    public final void onSuccess() {
        this.LIZJ.mAdImageView.display(this.LIZ, null);
        if (this.LIZJ.mBannerAd.isShowClose()) {
            this.LIZJ.mCloseView.setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ.mCloseView, new ACListenerS81S0100000_44(this, 9));
        if (!TextUtils.isEmpty(this.LIZJ.mBannerAd.getLabel())) {
            FeedBannerAdView feedBannerAdView = this.LIZJ;
            feedBannerAdView.mLabel.setText(feedBannerAdView.mBannerAd.getLabel());
        } else {
            this.LIZJ.mLabel.setText("广告");
        }
        this.LIZJ.mLabel.setVisibility(0);
        this.LIZJ.setViewOnClickListener();
        FeedBannerAdView feedBannerAdView2 = this.LIZJ;
        BannerAdListener bannerAdListener = feedBannerAdView2.mListener;
        if (bannerAdListener != null) {
            bannerAdListener.success(feedBannerAdView2.mBannerWidth, this.LIZIZ);
        }
    }

    public C21473118ty(FeedBannerAdView feedBannerAdView, AdImageParams adImageParams, int i) {
        this.LIZJ = feedBannerAdView;
        this.LIZ = adImageParams;
        this.LIZIZ = i;
    }
}
