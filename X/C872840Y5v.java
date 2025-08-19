package X;

import Y.ACListenerS58S0100000_21;
import Y.AObserverS251S0100000_21;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.MarqueeView;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.l;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPlayerProgressbar;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import java.util.List;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* renamed from: X.0Y5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C872840Y5v extends AbstractViewOnAttachStateChangeListenerC872800Y5r implements C0Y6L, InterfaceC1665460tKf {
    public ImageView C1;
    public View H0;
    public ViewGroup H1;
    public ViewGroup L0;
    public ViewGroup L1;
    public KeepSurfaceTextureView P0;
    public TextView P1;
    public FeedInteractStickerManager T1;
    public ImageView V0;
    public RotateAnimation V1;

    /* renamed from: X, reason: collision with root package name */
    public RemoteImageView f2505X;

    /* renamed from: Y, reason: collision with root package name */
    public ViewGroup f2506Y;
    public MentionTextView Z;
    public TextView b1;
    public final boolean b2;
    public MarqueeView g1;
    public FrameLayout p1;
    public VideoPlayerProgressbar u1;
    public ImageView v1;
    public ViewGroup x1;
    public ImageView y1;

    public String L2() {
        return "from_follow_page";
    }

    public int M2() {
        return 1;
    }

    public String N2() {
        return null;
    }

    public String O2() {
        return null;
    }

    @Override // X.InterfaceC1665460tKf
    public final Function1<InteractStickerStruct, Boolean> getInteractStickerFilter() {
        return null;
    }

    @Override // X.C0YJ2
    public final void onDestroy() {
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
    public boolean A2() {
        return this.b2;
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
    public final void D2() {
        K2();
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
    public void G2() {
        this.w.setVisibility(4);
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r, X.C0Y66
    public final void pauseAnimation() {
        MarqueeView marqueeView = this.g1;
        if (marqueeView != null) {
            marqueeView.LIZ();
        }
    }

    @Override // X.C0Y6L
    public final void Z1() {
        VideoPlayerProgressbar videoPlayerProgressbar = this.u1;
        if (videoPlayerProgressbar != null) {
            videoPlayerProgressbar.setVisibility(8);
        }
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r, X.C0Y66
    public final void startAnimation() {
        super.startAnimation();
        TimonTransmit.android_view_View_postDelayed(this.g1, new Runnable() { // from class: X.0Y6J
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C872840Y5v c872840Y5v = this.a;
                MarqueeView marqueeView = c872840Y5v.g1;
                if (marqueeView != null && c872840Y5v.K) {
                    marqueeView.LIZIZ();
                }
            }
        }, 100L);
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r, X.C0Y66
    public final void stopAnimation() {
        super.stopAnimation();
        MarqueeView marqueeView = this.g1;
        if (marqueeView != null) {
            marqueeView.LIZJ();
        }
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
    public final void F2() {
        this.L0.setOutlineProvider(new C10838045p(this.L0.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0705dd)));
        this.L0.setClipToOutline(true);
    }

    @Override // X.InterfaceC1665460tKf
    public final AbstractC1665450tKe LLJJJIL() {
        AbstractC1665450tKe abstractC1665450tKeNewInstanceInteractStickerWidget = C0Z1W.LIZ().newInstanceInteractStickerWidget();
        this.R.load(R.id.l3o, abstractC1665450tKeNewInstanceInteractStickerWidget);
        return abstractC1665450tKeNewInstanceInteractStickerWidget;
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
    public final void p2() {
        if (this.G.getForwardItem() != null && this.G.getForwardItem().getAuthor() != null) {
            q2(this.Z, this.G.getForwardItem());
        }
    }

    @Override // X.C0Y6L
    public final void LLJJL() {
        if (this.P0 == null) {
            return;
        }
        float[] fArr = new float[9];
        Matrix matrix = new Matrix();
        this.P0.getTransform(matrix);
        matrix.getValues(fArr);
        J2((int) (this.f2506Y.getLayoutParams().width * fArr[0]), (int) (this.f2506Y.getLayoutParams().height * fArr[4]), (int) fArr[2], (int) fArr[5]);
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
    public final void i2() {
        if (this.G.getForwardItem() != null && this.G.getForwardItem().getVideo() != null) {
            I2(this.G.getForwardItem().getVideo().getWidth(), this.G.getForwardItem().getVideo().getHeight(), this.f2506Y);
            J2(this.f2506Y.getLayoutParams().width, this.f2506Y.getLayoutParams().height, 0, 0);
        }
    }

    public final void K2() {
        if (this.G == null) {
            return;
        }
        FollowStatisticsServiceImpl.LJJI().LJIJJ(this.G, u2());
        C0Y1L.LIZIZ().LIZLLL(((C872870Y5y) this.S).LJIILJJIL());
        C0Y1L.LIZIZ().LIZJ = ((C872880Y5z) this.S).LJFF().LIZLLL;
        C562600LvD.LIZ = this.F.LJJIJIIJIL();
        C872880Y5z c872880Y5z = (C872880Y5z) this.S;
        if (c872880Y5z.a.getContext() instanceof FragmentActivity) {
            C860410XiO.Yk1((FragmentActivity) c872880Y5z.a.getContext(), c872880Y5z.d).a = true;
        }
        C872870Y5y c872870Y5y = (C872870Y5y) this.S;
        p pVarLJFF = c872870Y5y.LJFF();
        if (pVarLJFF != null) {
            pVarLJFF.LJI = null;
            c872870Y5y.k.LJIILJJIL(null);
            c872870Y5y.f2510m = null;
        }
        ((C872870Y5y) this.S).q = true;
        Bundle bundle = new Bundle();
        bundle.putString("id", this.G.getAid());
        bundle.putString("refer", u2());
        bundle.putString("video_from", L2());
        bundle.putInt("profile_enterprise_type", this.G.getEnterpriseType());
        bundle.putInt("page_type", M2());
        if (O2() != null) {
            bundle.putString("userid", O2());
            bundle.putString("sec_userid", N2());
        }
        C1697090u9g.LJ(this.G, bundle, u2());
        ViewGroup viewGroup = this.f2506Y;
        C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(viewGroup, viewGroup.getWidth(), this.f2506Y.getHeight());
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.B, "aweme://aweme/detail/");
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
        smartRouteBuildRoute.open();
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
    public final void t2() {
        String nickname;
        super.t2();
        if (this.G.getForwardItem() == null) {
            return;
        }
        LJJJJLL(true);
        ViewGroup.LayoutParams layoutParams = this.x1.getLayoutParams();
        layoutParams.width = (int) (this.f2506Y.getLayoutParams().width * 0.6f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.x1, layoutParams);
        Music music = this.G.getForwardItem().getMusic();
        TextView textView = this.b1;
        ImageView imageView = this.V0;
        textView.setVisibility(8);
        imageView.setImageResource(R.drawable.__res_0x7f08421c);
        if (music != null) {
            this.g1.setText(this.itemView.getResources().getString(R.string.__res_0x7f1160cf, music.getMusicName(), music.getAuthorName()));
        } else {
            MarqueeView marqueeView = this.g1;
            Resources resources = this.itemView.getResources();
            Object[] objArr = new Object[2];
            objArr[0] = this.itemView.getResources().getString(R.string.__res_0x7f116028);
            if (this.G.getForwardItem().getAuthor() == null) {
                nickname = "";
            } else {
                nickname = this.G.getForwardItem().getAuthor().getNickname();
            }
            objArr[1] = nickname;
            marqueeView.setText(resources.getString(R.string.__res_0x7f1160ce, objArr));
        }
        VideoPlayerProgressbar videoPlayerProgressbar = this.u1;
        if (videoPlayerProgressbar != null) {
            videoPlayerProgressbar.setVisibility(8);
        }
        LJJLJLI(1);
        l.LIZIZ(this.B, this.G.getForwardItem(), this.L1, this.P1, u2(), false, null);
    }

    @Override // X.C0Y6L
    public final void LLJJIJIIJIL(C871930Y2i c871930Y2i) {
        VideoPlayerProgressbar videoPlayerProgressbar = this.u1;
        if (videoPlayerProgressbar != null) {
            videoPlayerProgressbar.LIZ((int) c871930Y2i.LIZ, c871930Y2i);
        }
    }

    public final void P2(boolean z) {
        if (z) {
            if (this.v1.getVisibility() != 0) {
                this.v1.startAnimation(this.V1);
                this.v1.setVisibility(0);
                return;
            }
            return;
        }
        if (this.v1.getVisibility() == 8) {
            return;
        }
        this.v1.clearAnimation();
        this.v1.setVisibility(8);
    }

    @Override // X.C0Y6L
    public final void LJJJJLL(boolean z) {
        if (z) {
            this.f2505X.setVisibility(0);
            Aweme aweme = this.G;
            if (aweme != null && aweme.getForwardItem() != null && this.G.getForwardItem().getVideo() != null) {
                FrescoHelper.LIZLLL(this.f2505X, this.G.getForwardItem().getVideo().getOriginCover(), this.f2505X.getWidth(), this.f2505X.getHeight(), null);
                return;
            }
            return;
        }
        this.f2505X.setVisibility(8);
    }

    @Override // X.C0Y6L
    public final void LJJLJLI(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.y1.setVisibility(8);
                        P2(false);
                        this.C1.setVisibility(8);
                        return;
                    }
                    return;
                }
                this.y1.setVisibility(8);
                this.C1.setVisibility(8);
                P2(true);
                return;
            }
            P2(false);
            this.C1.setVisibility(8);
            this.y1.setVisibility(0);
            return;
        }
        this.y1.setVisibility(8);
        P2(false);
        this.C1.setVisibility(0);
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
    public void x2(View view) {
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_k_res_0x7f0aa506);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d118e);
        h2(4.0f, 0.0f, viewStub.inflate());
        ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_5_res_0x7f0aa4f3);
        viewStub2.setLayoutResource(R.layout.__res_0x7f0d118b);
        h2(6.0f, 0.0f, viewStub2.inflate());
        ViewStub viewStub3 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_e_res_0x7f0aa500);
        viewStub3.setLayoutResource(R.layout.__res_0x7f0d1191);
        h2(10.0f, 0.0f, viewStub3.inflate());
        ViewStub viewStub4 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_d_res_0x7f0aa4ff);
        viewStub4.setLayoutResource(R.layout.__res_0x7f0d117e);
        h2(12.0f, 0.0f, viewStub4.inflate());
        ViewStub viewStub5 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_z_res_0x7f0aa4ec);
        viewStub5.setLayoutResource(R.layout.__res_0x7f0d1180);
        h2(12.0f, 0.0f, viewStub5.inflate());
        ViewStub viewStub6 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_g_res_0x7f0aa502);
        viewStub6.setLayoutResource(R.layout.__res_0x7f0d1189);
        h2(12.0f, 0.0f, viewStub6.inflate());
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
    public final void z2(View view) {
        super.z2(view);
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b3);
        this.f2505X = remoteImageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS58S0100000_21(this, 107));
        this.f2506Y = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lk0);
        this.Z = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2t__res_0x7f0abb3e);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oeo);
        this.H0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS58S0100000_21(this, 108));
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wie);
        this.L0 = viewGroup;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS58S0100000_21(this, 109));
        this.P0 = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ff_res_0x7f0aac3f);
        this.V0 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rsx);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rtp);
        this.b1 = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS58S0100000_21(this, 110));
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.od9);
        this.p1 = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS58S0100000_21(this, 111));
        this.g1 = (MarqueeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rux);
        this.u1 = (VideoPlayerProgressbar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4hu_res_0x7f0ac5e5);
        this.v1 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kf__res_0x7f0a4712);
        this.x1 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.od7);
        this.y1 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_play);
        this.C1 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.naa);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.y1, new ACListenerS58S0100000_21(this, 112));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.C1, new ACListenerS58S0100000_21(this, 113));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y___res_0x7f0aa4f9);
        this.H1 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l3o);
        this.L1 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rd3);
        this.P1 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rdj);
    }

    public final void J2(int i, int i2, int i3, int i4) {
        if (this.G.getForwardItem() == null) {
            return;
        }
        C1665280tKN c1665280tKN = new C1665280tKN();
        c1665280tKN.LIZIZ = this.G.getForwardItem().getAuthorUid();
        c1665280tKN.LIZ = u2();
        c1665280tKN.LIZJ = this.G.getForwardItem().getAid();
        c1665280tKN.LIZLLL = C1972707hK.LIZ.LIZIZ(this.G.getForwardItem().getRequestId());
        this.T1.LJIIJJI(this.G.getForwardItem());
        FeedInteractStickerManager feedInteractStickerManager = this.T1;
        feedInteractStickerManager.LIZLLL = new C1665380tKX(i, i2, i3, i4);
        feedInteractStickerManager.LJ = c1665280tKN;
        feedInteractStickerManager.LJIIIIZZ = false;
        feedInteractStickerManager.LIZIZ();
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC872800Y5r
    public final void j2(Aweme aweme, List<Comment> list, List<User> list2, String str, String str2) {
        super.j2(aweme, list, list2, str, str2);
        if (this.G.getForwardItem() != null) {
            this.T1.LJIIJJI(this.G.getForwardItem());
            this.T1.LIZJ();
        }
        if (this.G.getForwardItem() != null) {
            this.T1.LJIIJJI(this.G.getForwardItem());
            this.T1.LIZ();
        }
    }

    public C872840Y5v(FollowFeedLayout followFeedLayout, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, InterfaceC868510XvS interfaceC868510XvS, InterfaceC872790Y5q interfaceC872790Y5q) {
        super(followFeedLayout, interfaceC872300Y3t, interfaceC868510XvS, interfaceC872790Y5q);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
        this.V1 = rotateAnimation;
        rotateAnimation.setRepeatCount(-1);
        this.V1.setInterpolator(new LinearInterpolator());
        this.V1.setDuration(1000L);
        this.b2 = true;
        C872830Y5u c872830Y5u = (C872830Y5u) this;
        this.S = new C872870Y5y(c872830Y5u, a0Var, 1);
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) currentActivity;
            C0M4G.LIZ(fragmentActivity).g.observe(fragmentActivity, new AObserverS251S0100000_21(c872830Y5u, 22));
        }
        this.T1 = new FeedInteractStickerManager(this);
    }
}
