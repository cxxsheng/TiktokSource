package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Lc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19272110Lc extends AbstractC1331410kds<Aweme> {
    public final FixedRatioFrameLayout f;
    public final ImageView g;
    public final DmtTextView h;
    public final ImageView i;
    public final DmtTextView j;
    public final DmtTextView k;
    public final LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final SmartImageView f3905m;
    public final LinearLayout n;
    public final DmtTextView o;
    public final SmartCircleImageView p;
    public final DmtTextView q;
    public final ImageView r;
    public final DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public final ImageView f3906t;
    public final DmtTextView u;
    public final DmtTextView v;
    public final View w;
    public final ImageView x;

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        j2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j2() {
        Video video;
        UrlModel cover;
        String uri;
        IImageModel cover2;
        IImageModel cover3;
        T t2 = this.a;
        if (t2 == 0) {
            return;
        }
        List<String> urls = null;
        if (((Aweme) t2).isLive()) {
            UrlModel urlModel = new UrlModel();
            IRoom liveRoom = ((Aweme) this.a).getLiveRoom();
            if (liveRoom != null && (cover3 = liveRoom.getCover()) != null) {
                uri = cover3.getUri();
            } else {
                uri = null;
            }
            urlModel.setUri(uri);
            IRoom liveRoom2 = ((Aweme) this.a).getLiveRoom();
            if (liveRoom2 != null && (cover2 = liveRoom2.getCover()) != null) {
                urls = cover2.getUrls();
            }
            urlModel.setUrlList(urls);
            k2(urlModel);
            return;
        }
        Aweme aweme = (Aweme) this.a;
        if (aweme == null || (video = aweme.getVideo()) == null) {
            return;
        }
        if (video.isCallback()) {
            Aweme aweme2 = (Aweme) this.a;
            if (aweme2 != null && aweme2.isMeteor()) {
                if (C407680Frv.LIZ(video.blurCover)) {
                    cover = video.blurCover;
                } else {
                    cover = video.getCover();
                }
                Intrinsics.checkNotNullExpressionValue(cover, "getBlurCover(...)");
                k2(cover);
                return;
            }
            if (!video.isUseStaticCover()) {
                int i = C1893800zGx.LIZ;
                SmartImageView mCoverView = this.b;
                Intrinsics.checkNotNullExpressionValue(mCoverView, "mCoverView");
                C1893800zGx.LIZIZ(mCoverView, video, "FlsSearchVideoViewHolder", true, null, null, true, null);
                return;
            }
            if (!C407680Frv.LIZ(C407680Frv.LIZIZ(video))) {
                this.b.setImageResource(R.color.__res_0x7f061728);
                return;
            }
            UrlModel urlModelLIZIZ = C407680Frv.LIZIZ(video);
            Intrinsics.checkNotNullExpressionValue(urlModelLIZIZ, "getOptimizedCover(...)");
            k2(urlModelLIZIZ);
            return;
        }
        UrlModel urlModelLIZ = C407670Fru.LIZ(video);
        if (urlModelLIZ == null) {
            return;
        }
        k2(urlModelLIZ);
    }

    public final void k2(UrlModel urlModel) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        int[] iArrLIZ = C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
        if (iArrLIZ != null) {
            lightenImageRequestBuilderLoad.LIZLLL(iArrLIZ);
        }
        lightenImageRequestBuilderLoad.into(this.b);
        lightenImageRequestBuilderLoad.callerId("FlsAwemeViewHolder");
        lightenImageRequestBuilderLoad.display();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19272110Lc(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = (FixedRatioFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kok);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tie);
        this.g = imageView;
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._49c_res_0x7f0aca3f);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i9q);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._01b_res_0x7f0aafc7);
        this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._01z_res_0x7f0aafdf);
        this.l = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4jq_res_0x7f0ac631);
        this.f3905m = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._01y_res_0x7f0aafde);
        this.n = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wd__res_0x7f0a92cc);
        this.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3jt_res_0x7f0abfe5);
        this.p = (SmartCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1qb_res_0x7f0ab454);
        this.q = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3jw_res_0x7f0abfea);
        this.r = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k18);
        this.s = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1qc_res_0x7f0ab455);
        this.f3906t = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mme);
        this.u = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4fd_res_0x7f0ac582);
        this.v = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_t_res_0x7f0a6608);
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xcb);
        this.x = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ksu);
        C2193408bp.LIZ(imageView);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fca);
    }
}
