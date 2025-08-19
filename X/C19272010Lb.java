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
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsFragmentTab;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Lb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19272010Lb extends AbstractC1331410kds<Aweme> {
    public final AwemeListPanelParams f;
    public final FlsFragmentTab g;
    public final FixedRatioFrameLayout h;
    public final ImageView i;
    public final DmtTextView j;
    public final ImageView k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final LinearLayout f3904m;
    public final SmartCircleImageView n;
    public final DmtTextView o;
    public final ImageView p;
    public final View q;

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        j2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j2() {
        FlsFragmentTab flsFragmentTab;
        UrlModel cover;
        String uri;
        IImageModel cover2;
        IImageModel cover3;
        T t2 = this.a;
        if (t2 == 0) {
            return;
        }
        if (((Aweme) t2).isLive()) {
            UrlModel urlModel = new UrlModel();
            IRoom liveRoom = ((Aweme) this.a).getLiveRoom();
            List<String> urls = null;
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
        Video video = ((Aweme) this.a).getVideo();
        if (video == null) {
            return;
        }
        if (video.isCallback()) {
            if (((Aweme) this.a).isMeteor()) {
                if (C407680Frv.LIZ(video.blurCover)) {
                    cover = video.blurCover;
                } else {
                    cover = video.getCover();
                }
                Intrinsics.checkNotNullExpressionValue(cover, "getBlurCover(...)");
                k2(cover);
                return;
            }
            if (!video.isUseStaticCover() || ((flsFragmentTab = this.g) != FlsFragmentTab.Publish && flsFragmentTab != FlsFragmentTab.Favorite)) {
                int i = C1893800zGx.LIZ;
                SmartImageView mCoverView = this.b;
                Intrinsics.checkNotNullExpressionValue(mCoverView, "mCoverView");
                if (C1893800zGx.LIZIZ(mCoverView, video, "FlsAwemeViewHolder", true, null, null, true, null)) {
                    this.c = true;
                    return;
                }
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
    public C19272010Lb(View itemView, AwemeListPanelParams params, FlsFragmentTab fragmentTab) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(fragmentTab, "fragmentTab");
        this.f = params;
        this.g = fragmentTab;
        this.h = (FixedRatioFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kok);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tie);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._49c_res_0x7f0aca3f);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i9q);
        this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._01b_res_0x7f0aafc7);
        this.f3904m = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.crj);
        this.n = (SmartCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e3o);
        this.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e51);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ksu);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jae);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fca);
    }
}
