package X;

import Y.ACListenerS81S0100000_44;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.image.IAdImageDownloadListener;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.ss.android.excitingvideo.BannerAdListener;
import com.ss.android.excitingvideo.BannerAdView;

/* renamed from: X.18tx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21473018tx implements IAdImageDownloadListener {
    public final /* synthetic */ AdImageParams LIZ;
    public final /* synthetic */ int LIZIZ;
    public final /* synthetic */ int LIZJ;
    public final /* synthetic */ BannerAdView LIZLLL;

    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDownloadListener
    public final void onFailed() {
        BannerAdListener bannerAdListener = this.LIZLLL.mListener;
        if (bannerAdListener != null) {
            bannerAdListener.error(8, "图片加载失败");
        }
    }

    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDownloadListener
    public final void onSuccess() {
        this.LIZLLL.mAdImageView.display(this.LIZ, null);
        if (this.LIZLLL.mBannerAd.isShowClose()) {
            this.LIZLLL.mCloseView.setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL.mCloseView, new ACListenerS81S0100000_44(this, 7));
        if (!TextUtils.isEmpty(this.LIZLLL.mBannerAd.getLabel())) {
            BannerAdView bannerAdView = this.LIZLLL;
            bannerAdView.mLabel.setText(bannerAdView.mBannerAd.getLabel());
        } else {
            this.LIZLLL.mLabel.setText("广告");
        }
        this.LIZLLL.mLabel.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL, new ACListenerS81S0100000_44(this, 8));
        BannerAdListener bannerAdListener = this.LIZLLL.mListener;
        if (bannerAdListener != null) {
            bannerAdListener.success(this.LIZIZ, this.LIZJ);
        }
    }

    public C21473018tx(BannerAdView bannerAdView, AdImageParams adImageParams, int i, int i2) {
        this.LIZLLL = bannerAdView;
        this.LIZ = adImageParams;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
