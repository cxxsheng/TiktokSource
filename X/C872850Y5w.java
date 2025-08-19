package X;

import Y.ACListenerS58S0100000_21;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C872850Y5w extends AbstractViewOnAttachStateChangeListenerC872800Y5r implements C0Y6O {
    public View H0;
    public ViewGroup L0;
    public ImageView P0;

    /* renamed from: X, reason: collision with root package name */
    public RemoteImageView f2507X;

    /* renamed from: Y, reason: collision with root package name */
    public ViewGroup f2508Y;
    public MentionTextView Z;

    @Override // X.C0YJ2
    public final void onDestroy() {
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
    public final void D2() {
        J2();
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
    public final void F2() {
        this.L0.setOutlineProvider(new C10838045p(this.L0.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0705dd)));
        this.L0.setClipToOutline(true);
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
    public final void H2() {
        int iLJJLIL;
        if (K2()) {
            iLJJLIL = PhotosService.LIZIZ.LJJLIL(this.G);
        } else {
            iLJJLIL = R.drawable.__res_0x7f081f70;
        }
        this.P0.setImageResource(iLJJLIL);
    }

    public final boolean K2() {
        Aweme aweme = this.G;
        if (aweme != null) {
            if (C21629519e6.LJJJJI(aweme.getForwardItem()) || C21629519e6.LJJJLIIL(this.G.getForwardItem())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
    public final void p2() {
        if (this.G.getForwardItem() != null && this.G.getForwardItem().getAuthor() != null) {
            q2(this.Z, this.G.getForwardItem());
        }
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
    public final void i2() {
        List<ImageInfo> imageInfos;
        ImageInfo imageInfo;
        if (K2()) {
            Video video = this.G.getForwardItem().getVideo();
            if (video != null) {
                I2(video.getWidth(), video.getHeight(), this.f2508Y);
                return;
            }
            return;
        }
        Aweme aweme = this.G;
        if (aweme != null && aweme.getForwardItem() != null && this.G.getForwardItem().getImageInfos() != null && (imageInfos = this.G.getForwardItem().getImageInfos()) != null && !imageInfos.isEmpty() && (imageInfo = imageInfos.get(0)) != null) {
            I2(imageInfo.getWidth(), imageInfo.getHeight(), this.f2508Y);
        }
    }

    public final void J2() {
        Aweme aweme = this.G;
        if (aweme != null && aweme.getForwardItem() != null) {
            FollowStatisticsServiceImpl.LJJI().LJIJJ(this.G, u2());
            ((C872880Y5z) this.S).LJIILIIL(15000L);
            C562600LvD.LIZ = this.F.LJJIJIIJIL();
            C872880Y5z c872880Y5z = (C872880Y5z) this.S;
            if (c872880Y5z.a.getContext() instanceof FragmentActivity) {
                C860410XiO.Yk1((FragmentActivity) c872880Y5z.a.getContext(), c872880Y5z.d).a = true;
            }
            Bundle bundle = new Bundle();
            bundle.putString("id", this.G.getAid());
            bundle.putString("refer", u2());
            bundle.putString("video_from", "from_user_state_tab");
            bundle.putInt("profile_enterprise_type", this.G.getEnterpriseType());
            bundle.putInt("page_type", 1);
            Intrinsics.checkNotNullExpressionValue(this.G.getAuthorUid(), "getAuthorUid(...)");
            String authorUid = this.G.getAuthorUid();
            Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
            bundle.putString("userid", authorUid);
            String secAuthorUid = this.G.getSecAuthorUid();
            Intrinsics.checkNotNullExpressionValue(secAuthorUid, "getSecAuthorUid(...)");
            bundle.putString("sec_userid", secAuthorUid);
            C1697090u9g.LJ(this.G, bundle, u2());
            ViewGroup viewGroup = this.f2508Y;
            C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(viewGroup, viewGroup.getWidth(), this.f2508Y.getHeight());
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.B, "aweme://aweme/detail/");
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
            smartRouteBuildRoute.open();
        }
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
    public final void t2() {
        ImageInfo imageInfo;
        super.t2();
        this.f2507X.setVisibility(0);
        if (K2()) {
            if (this.G.getForwardItem().getVideo() != null) {
                FrescoHelper.LIZLLL(this.f2507X, this.G.getForwardItem().getVideo().getCover(), this.f2507X.getWidth(), this.f2507X.getHeight(), null);
            }
        } else {
            if (this.G.getForwardItem() == null) {
                return;
            }
            List<ImageInfo> imageInfos = this.G.getForwardItem().getImageInfos();
            if (CollectionUtils.isEmpty(imageInfos) || (imageInfo = imageInfos.get(0)) == null) {
                return;
            }
            if (imageInfo.getLabelLarge() != null) {
                CollectionUtils.isEmpty(imageInfo.getLabelLarge().getUrlList());
            }
            FrescoHelper.LIZLLL(this.f2507X, imageInfo.getLabelLarge(), this.f2507X.getWidth(), this.f2507X.getHeight(), null);
        }
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
    public final void z2(View view) {
        super.z2(view);
        this.f2507X = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b3);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oc8);
        this.f2508Y = viewGroup;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS58S0100000_21(this, 105));
        this.Z = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2t__res_0x7f0abb3e);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oeo);
        this.H0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS58S0100000_21(this, 106));
        this.L0 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wid);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y___res_0x7f0aa4f9);
        this.P0 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lj__res_0x7f0a4e6c);
    }

    public C872850Y5w(FollowFeedLayout followFeedLayout, InterfaceC872300Y3t interfaceC872300Y3t, final a0 a0Var, InterfaceC868510XvS interfaceC868510XvS, InterfaceC872790Y5q interfaceC872790Y5q) {
        super(followFeedLayout, interfaceC872300Y3t, interfaceC868510XvS, interfaceC872790Y5q);
        this.S = new C872880Y5z(this, a0Var) { // from class: X.0Y60
            @Override // X.C872880Y5z, X.C0Y6K
            public final void onDetach() {
                super.onDetach();
                LJIIL();
            }

            @Override // X.C872880Y5z, X.C0Y6K
            public final void onAttach() {
                super.onAttach();
                this.c.LJFF();
            }

            @Override // X.C872880Y5z, X.C0Y6K
            public final void onPause() {
                if (!(this.a.getContext() instanceof FragmentActivity) || !C865590Xqk.LIZ((FragmentActivity) this.a.getContext(), this.d).a) {
                    super.onPause();
                }
            }

            @Override // X.C872880Y5z, X.C0Y6K
            public final void onResume() {
                this.f = false;
                if (this.a.getContext() instanceof FragmentActivity) {
                    C860410XiO.Yk1((FragmentActivity) this.a.getContext(), this.d).a = false;
                }
            }

            @Override // X.C872880Y5z
            public final void LJIIJ(int i) {
                super.LJIIJ(i);
                LJIILIIL(15000L);
            }
        };
    }
}
