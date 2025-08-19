package X;

import Y.ACListenerS34S0200000_21;
import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder;
import com.ss.android.ugc.aweme.discover.model.KYAladdinAlbumInfo;
import com.ss.android.ugc.aweme.discover.model.KYAladdinSearchInfo;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.miniapp_api.model.Scene;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayFinishMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayTimeMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.aweme.search.widget.KYSearchAlbumLayoutWithOverlay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0Xql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865600Xql extends SearchMixCommonVideoViewHolder implements InterfaceC887490Yky {
    public static final /* synthetic */ int Z5 = 0;
    public TextView K5;
    public TextView L5;
    public ViewGroup M5;
    public ViewGroup N5;
    public ViewGroup O5;
    public SmartImageView P5;
    public String Q5;
    public String R5;
    public final int S5;
    public final Lazy T5;
    public final Lazy U5;
    public final Lazy V5;
    public final C865620Xqn W5;
    public KYAladdinSearchInfo X5;
    public String Y5;

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void G2() {
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void H3(Aweme aweme) {
    }

    @Override // X.InterfaceC887490Yky
    public final void LLLLZIL() {
        C869900Xxh.LIZ(this.P);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB
    public final void k4() {
        i4();
        y5("click_compilation");
        InterfaceC871420Y0j interfaceC871420Y0j = this.t5;
        if (interfaceC871420Y0j != null) {
            interfaceC871420Y0j.onEvent(PopularRecommendEvent.EXPAND_VIDEO, null);
        }
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void L3() throws Resources.NotFoundException {
        int dimensionPixelOffset;
        Resources resources;
        ViewGroup viewGroup = this.N5;
        if (viewGroup != null) {
            ViewGroup viewGroup2 = this.N5;
            if (viewGroup2 != null && (resources = viewGroup2.getResources()) != null) {
                dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.__res_0x7f0705dd);
            } else {
                dimensionPixelOffset = 0;
            }
            viewGroup.setOutlineProvider(new C10838045p(dimensionPixelOffset));
        }
        ViewGroup viewGroup3 = this.N5;
        if (viewGroup3 != null) {
            viewGroup3.setClipToOutline(true);
        }
    }

    @Override // X.C868340XvB
    public final void U4() {
        if (this.b == null) {
            return;
        }
        VideoPlayFinishMobEvent videoPlayFinishMobEvent = new VideoPlayFinishMobEvent(LJJJIL());
        videoPlayFinishMobEvent.LIZJ = this.p1;
        videoPlayFinishMobEvent.LJJLIIIIJ = this.x1;
        videoPlayFinishMobEvent.LJJJJJ(this.b);
        videoPlayFinishMobEvent.LJJL = this.C2;
        videoPlayFinishMobEvent.LJIJJLI = this.v2;
        videoPlayFinishMobEvent.LJJLIIIJJIZ = 0;
        videoPlayFinishMobEvent.LJJIIZI = this.Y5;
        videoPlayFinishMobEvent.LJJIL = C1176270gbe.LIZLLL();
        videoPlayFinishMobEvent.LJ("compilation_id", this.Q5, InterfaceC1992507kW.LIZ);
        videoPlayFinishMobEvent.post();
    }

    @Override // X.C868340XvB
    public final void T4() {
        p pVarF3 = f3();
        if (pVarF3 != null && !pVarF3.LJ) {
            pVarF3.LJ = true;
            if (this.b == null) {
                return;
            }
            VideoPlayMobEvent videoPlayMobEvent = new VideoPlayMobEvent(LJJJIL());
            videoPlayMobEvent.LIZJ = this.p1;
            videoPlayMobEvent.LJJLIIIJJIZ = this.x1;
            videoPlayMobEvent.LJJJJJ(this.b);
            videoPlayMobEvent.LJJIIZI = this.Y5;
            videoPlayMobEvent.LJIJJLI = this.v2;
            videoPlayMobEvent.LJJLJLI = this.C2;
            videoPlayMobEvent.LJJLIIJ = 0;
            videoPlayMobEvent.LJJIL = C1176270gbe.LIZLLL();
            videoPlayMobEvent.LJ("compilation_id", this.Q5, InterfaceC1992507kW.LIZ);
            videoPlayMobEvent.post();
        }
    }

    @Override // X.C868340XvB
    public final void c5() {
        String requestId;
        p pVarF3 = f3();
        if (pVarF3 != null && pVarF3.LIZLLL != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - pVarF3.LIZLLL;
            pVarF3.LIZLLL = -1L;
            if (this.b != null && jCurrentTimeMillis >= 0) {
                VideoPlayTimeMobEvent videoPlayTimeMobEvent = new VideoPlayTimeMobEvent(LJJJIL());
                videoPlayTimeMobEvent.LIZJ = this.p1;
                videoPlayTimeMobEvent.LJJLIIJ = this.x1;
                videoPlayTimeMobEvent.LJJJJL(this.b);
                videoPlayTimeMobEvent.LJJJLIIL = jCurrentTimeMillis;
                videoPlayTimeMobEvent.LJJLIIIJJI = this.C2;
                videoPlayTimeMobEvent.LJIJJLI = this.v2;
                videoPlayTimeMobEvent.LJJL = 0;
                Aweme aweme = this.b;
                if (aweme != null) {
                    requestId = aweme.getRequestId();
                } else {
                    requestId = null;
                }
                videoPlayTimeMobEvent.LJJLIIIJ = requestId;
                videoPlayTimeMobEvent.LJJIIZI = this.Y5;
                videoPlayTimeMobEvent.LJJIL = C1176270gbe.LIZLLL();
                videoPlayTimeMobEvent.LJ("compilation_id", this.Q5, InterfaceC1992507kW.LIZ);
                videoPlayTimeMobEvent.post();
            }
        }
    }

    @Override // X.C868340XvB
    public final void i4() {
        if (!TextUtils.isEmpty(this.Q5) && !TextUtils.isEmpty(this.R5)) {
            String strX5 = x5(this.U4.LIZLLL() / 1000, this.Q5, this.R5);
            Bundle bundle = new Bundle();
            C1697090u9g.LJ(this.b, bundle, this.p1);
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), strX5);
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open();
            SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
            SearchMediaCenter.LJIILLIIL(l5());
            c5();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void L2() {
        int height;
        int width;
        String strLIZIZ;
        String strLJ;
        long jLIZLLL;
        KYAladdinAlbumInfo kYAladdinAlbumInfoLIZIZ;
        KYAladdinAlbumInfo kYAladdinAlbumInfoLIZIZ2;
        KYAladdinAlbumInfo kYAladdinAlbumInfoLIZIZ3;
        KYAladdinAlbumInfo kYAladdinAlbumInfoLIZIZ4;
        String strLIZLLL;
        String strLJ2;
        KYAladdinAlbumInfo kYAladdinAlbumInfoLIZIZ5;
        ViewGroup.LayoutParams layoutParams;
        Aweme awemeLIZ;
        Video video;
        Aweme awemeLIZ2;
        Video video2;
        if (this.b == null) {
            return;
        }
        k3();
        KYAladdinSearchInfo kYAladdinSearchInfo = this.X5;
        if (kYAladdinSearchInfo != null && (awemeLIZ2 = kYAladdinSearchInfo.LIZ()) != null && (video2 = awemeLIZ2.getVideo()) != null) {
            height = video2.getHeight();
        } else {
            height = 0;
        }
        KYAladdinSearchInfo kYAladdinSearchInfo2 = this.X5;
        if (kYAladdinSearchInfo2 != null && (awemeLIZ = kYAladdinSearchInfo2.LIZ()) != null && (video = awemeLIZ.getVideo()) != null) {
            width = video.getWidth();
        } else {
            width = 0;
        }
        Integer numValueOf = null;
        if (height > 0 && width > 0) {
            float f = height / width;
            int[] iArr = new int[2];
            int iIntValue = ((Number) this.T5.getValue()).intValue();
            int iIntValue2 = ((Number) this.U5.getValue()).intValue();
            if (C860380XiL.LIZ()) {
                iIntValue = C860380XiL.LIZIZ();
                iIntValue2 = C860380XiL.LIZJ();
            }
            w5(width, height, iIntValue2, iIntValue, ((Number) this.V5.getValue()).floatValue(), f, iArr);
            ViewGroup viewGroup = this.M5;
            if (viewGroup != null) {
                layoutParams = viewGroup.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = iArr[0];
                }
            } else {
                layoutParams = null;
            }
            ViewGroup viewGroup2 = this.M5;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
            }
        }
        TextView textView = this.K5;
        if (textView != null) {
            KYAladdinSearchInfo kYAladdinSearchInfo3 = this.X5;
            if (kYAladdinSearchInfo3 != null && (kYAladdinAlbumInfoLIZIZ5 = kYAladdinSearchInfo3.LIZIZ()) != null) {
                strLJ2 = kYAladdinAlbumInfoLIZIZ5.LJ();
            } else {
                strLJ2 = null;
            }
            textView.setText(strLJ2);
        }
        TextView textView2 = this.L5;
        if (textView2 != null) {
            KYAladdinSearchInfo kYAladdinSearchInfo4 = this.X5;
            if (kYAladdinSearchInfo4 != null) {
                strLIZLLL = kYAladdinSearchInfo4.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            textView2.setText(strLIZLLL);
        }
        KYAladdinSearchInfo kYAladdinSearchInfo5 = this.X5;
        if (kYAladdinSearchInfo5 == null || (kYAladdinAlbumInfoLIZIZ4 = kYAladdinSearchInfo5.LIZIZ()) == null || (strLIZIZ = kYAladdinAlbumInfoLIZIZ4.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZIZ);
        lightenImageRequestBuilderLoad.callerId("SearchCompilation");
        lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(101));
        lightenImageRequestBuilderLoad.into(this.P5);
        lightenImageRequestBuilderLoad.display();
        this.W5.LIZIZ.setVisibility(0);
        this.W5.LIZJ.setVisibility(0);
        TextView textView3 = this.W5.LIZJ;
        KYAladdinSearchInfo kYAladdinSearchInfo6 = this.X5;
        if (kYAladdinSearchInfo6 != null) {
            strLJ = kYAladdinSearchInfo6.LJ();
        } else {
            strLJ = null;
        }
        textView3.setText(strLJ);
        KYAladdinSearchInfo kYAladdinSearchInfo7 = this.X5;
        if (kYAladdinSearchInfo7 != null && (kYAladdinAlbumInfoLIZIZ3 = kYAladdinSearchInfo7.LIZIZ()) != null) {
            jLIZLLL = kYAladdinAlbumInfoLIZIZ3.LIZLLL();
        } else {
            jLIZLLL = 0;
        }
        if (jLIZLLL >= this.S5) {
            TextView textView4 = this.W5.LIZIZ;
            Context context = this.itemView.getContext();
            Object[] objArr = new Object[2];
            KYAladdinSearchInfo kYAladdinSearchInfo8 = this.X5;
            if (kYAladdinSearchInfo8 != null && (kYAladdinAlbumInfoLIZIZ2 = kYAladdinSearchInfo8.LIZIZ()) != null) {
                numValueOf = Integer.valueOf(kYAladdinAlbumInfoLIZIZ2.LIZJ());
            }
            objArr[0] = numValueOf;
            objArr[1] = C865630Xqo.LIZ(jLIZLLL);
            textView4.setText(context.getString(R.string.__res_0x7f117878, objArr));
        } else {
            TextView textView5 = this.W5.LIZIZ;
            Context context2 = this.itemView.getContext();
            Object[] objArr2 = new Object[1];
            KYAladdinSearchInfo kYAladdinSearchInfo9 = this.X5;
            if (kYAladdinSearchInfo9 != null && (kYAladdinAlbumInfoLIZIZ = kYAladdinSearchInfo9.LIZIZ()) != null) {
                numValueOf = Integer.valueOf(kYAladdinAlbumInfoLIZIZ.LIZJ());
            }
            objArr2[0] = numValueOf;
            textView5.setText(context2.getString(R.string.__res_0x7f117877, objArr2));
        }
        Y3();
        TextView textView6 = this.q4;
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        ImageView imageView = this.p4;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        super.onPausePlay(str);
        KeepSurfaceTextureView keepSurfaceTextureView = this.o4;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setKeepScreenOn(false);
        }
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        super.onRenderReady(playerEvent);
        KeepSurfaceTextureView keepSurfaceTextureView = this.o4;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setKeepScreenOn(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        super.onResumePlay(str);
        KeepSurfaceTextureView keepSurfaceTextureView = this.o4;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setKeepScreenOn(true);
        }
    }

    @Override // X.C868340XvB
    public final void L4(int i) {
        if (i != 0) {
            if (i == 1) {
                y5("click_pause_button");
                return;
            }
            return;
        }
        y5("click_play_button");
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void i3(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_k_res_0x7f0aa506);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d30ff);
        viewStub.inflate();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4gr_res_0x7f0ac5ba);
    }

    public final void y5(String str) {
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(LJJJIL());
        searchResultClickMobEventLIZIZ.LJZ("douyin_teen_mix");
        searchResultClickMobEventLIZIZ.LJJIJIIJI(LJJJIL().LJII);
        searchResultClickMobEventLIZIZ.LJJLIIIJ(LJJJIL().LJIILJJIL);
        searchResultClickMobEventLIZIZ.LJJLIIIJL(LJJJIL().LJIILLIIL);
        searchResultClickMobEventLIZIZ.LJJLL(LJJJIL().LJIIL);
        searchResultClickMobEventLIZIZ.LJJZ(LJJJIL().LJFF);
        searchResultClickMobEventLIZIZ.LJLI(this.Y5);
        searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(l5()));
        searchResultClickMobEventLIZIZ.LJLLI(ProfileManager.VERSION);
        searchResultClickMobEventLIZIZ.LJJI("button_type", str);
        searchResultClickMobEventLIZIZ.LJ("compilation_id", this.Q5, InterfaceC1992507kW.LIZ);
        searchResultClickMobEventLIZIZ.post();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void n3(FollowFeedLayout followFeedLayout) {
        TextView textView;
        TextView textView2;
        ViewGroup viewGroup;
        SmartImageView smartImageView;
        ViewGroup viewGroup2;
        super.n3(followFeedLayout);
        ViewGroup viewGroup3 = null;
        if (followFeedLayout != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.rej);
        } else {
            textView = null;
        }
        this.K5 = textView;
        if (followFeedLayout != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._2jh_res_0x7f0ab989);
        } else {
            textView2 = null;
        }
        this.L5 = textView2;
        if (followFeedLayout != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.rd7);
        } else {
            viewGroup = null;
        }
        this.M5 = viewGroup;
        if (followFeedLayout != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.agi);
        } else {
            smartImageView = null;
        }
        this.P5 = smartImageView;
        if (followFeedLayout != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.fks);
        } else {
            viewGroup2 = null;
        }
        this.N5 = viewGroup2;
        if (followFeedLayout != null) {
            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.stg);
        }
        this.O5 = viewGroup3;
        TextView textView3 = this.L5;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS58S0100000_21(this, 40));
        }
        ViewGroup viewGroup4 = this.M5;
        if (viewGroup4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup4, new ACListenerS58S0100000_21(this, 41));
        }
        if (followFeedLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(followFeedLayout, new ACListenerS34S0200000_21(followFeedLayout, this, 30));
        }
    }

    public final void v5(C887790YlS c887790YlS, MixItemInteractListener mixItemInteractListener) {
        KYAladdinSearchInfo kYAladdinSearchInfoLJI;
        String strLIZ;
        Aweme awemeLIZ;
        String strLIZJ;
        KYAladdinAlbumInfo kYAladdinAlbumInfoLIZIZ;
        if (c887790YlS != null && (kYAladdinSearchInfoLJI = c887790YlS.LJI()) != null) {
            this.X5 = kYAladdinSearchInfoLJI;
            String strLJFF = c887790YlS.LJFF();
            String str = "";
            if (strLJFF == null) {
                strLJFF = "";
            }
            this.Y5 = strLJFF;
            KYAladdinSearchInfo kYAladdinSearchInfo = this.X5;
            if (kYAladdinSearchInfo != null && kYAladdinSearchInfo.LIZ() != null) {
                KYAladdinSearchInfo kYAladdinSearchInfo2 = this.X5;
                if (kYAladdinSearchInfo2 == null || (kYAladdinAlbumInfoLIZIZ = kYAladdinSearchInfo2.LIZIZ()) == null || (strLIZ = kYAladdinAlbumInfoLIZIZ.LIZ()) == null) {
                    strLIZ = "";
                }
                this.Q5 = strLIZ;
                KYAladdinSearchInfo kYAladdinSearchInfo3 = this.X5;
                if (kYAladdinSearchInfo3 != null && (strLIZJ = kYAladdinSearchInfo3.LIZJ()) != null) {
                    str = strLIZJ;
                }
                this.R5 = str;
                KYAladdinSearchInfo kYAladdinSearchInfo4 = this.X5;
                if (kYAladdinSearchInfo4 != null) {
                    awemeLIZ = kYAladdinSearchInfo4.LIZ();
                } else {
                    awemeLIZ = null;
                }
                t2(awemeLIZ, null, null, mixItemInteractListener);
                final KYSearchAlbumLayoutWithOverlay kYSearchAlbumLayoutWithOverlay = this.W5.LIZ;
                TimonTransmit.android_view_View_post(kYSearchAlbumLayoutWithOverlay, new Runnable() { // from class: X.0XlH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "access$getContext(...)");
                        int iIntValue = (C2303808td.LIZ(context).getFirst().intValue() - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2)) - kYSearchAlbumLayoutWithOverlay.getWidth();
                        SearchTouchDelegate searchTouchDelegateO5 = this.a.o5(kYSearchAlbumLayoutWithOverlay);
                        if (searchTouchDelegateO5 != null) {
                            SearchTouchDelegate.LIZIZ(searchTouchDelegateO5, kYSearchAlbumLayoutWithOverlay, 0, 0, iIntValue, 0, null, null, false, false, 480);
                        }
                    }
                });
                String strX5 = x5(0L, this.Q5, this.R5);
                if (strX5.length() > 0) {
                    MiniAppServiceProxy.inst().getService().preloadMiniApp(strX5);
                }
                C1192970h2a.LIZ(this.itemView, new Runnable() { // from class: X.0Xm9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final C865600Xql c865600Xql = this.a;
                        TimonTransmit.android_view_View_post(c865600Xql.itemView, new Runnable() { // from class: X.0Xm8
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                final C865600Xql c865600Xql2 = c865600Xql;
                                C1192970h2a.LIZ(c865600Xql2.itemView, new Runnable() { // from class: X.0Xm7
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(c865600Xql2.LJJJIL());
                                        searchResultShowMobEventLIZJ.LJZ("douyin_teen_mix");
                                        searchResultShowMobEventLIZJ.LJJIJIIJI(c865600Xql2.LJJJIL().LJII);
                                        searchResultShowMobEventLIZJ.LJJLIIIJ(c865600Xql2.LJJJIL().LJIILJJIL);
                                        searchResultShowMobEventLIZJ.LJJLIIIJL(c865600Xql2.LJJJIL().LJIILLIIL);
                                        searchResultShowMobEventLIZJ.LJJLL(c865600Xql2.LJJJIL().LJIIL);
                                        searchResultShowMobEventLIZJ.LJJZ(c865600Xql2.LJJJIL().LJFF);
                                        searchResultShowMobEventLIZJ.LJLI(c865600Xql2.Y5);
                                        searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(c865600Xql2.l5()));
                                        searchResultShowMobEventLIZJ.LJLLI(ProfileManager.VERSION);
                                        searchResultShowMobEventLIZJ.LJ("compilation_id", c865600Xql2.Q5, InterfaceC1992507kW.LIZ);
                                        searchResultShowMobEventLIZJ.post();
                                    }
                                });
                            }
                        });
                    }
                });
                LJJJIL().LJIL = new ALambdaS905S0100000_21(this, 60);
            }
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void a4(int i, int i2, final View view) {
        if (view == null) {
            return;
        }
        int[] iArr = new int[2];
        float f = i2 / i;
        int iIntValue = ((Number) this.T5.getValue()).intValue();
        int iIntValue2 = ((Number) this.U5.getValue()).intValue();
        if (C860380XiL.LIZ()) {
            iIntValue = C860380XiL.LIZIZ();
            iIntValue2 = C860380XiL.LIZJ();
        }
        w5(i, i2, iIntValue2, iIntValue, ((Number) this.V5.getValue()).floatValue(), f, iArr);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = iArr[0];
        layoutParams.height = iArr[1];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Xqm
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this);
                ViewGroup viewGroup = this.N5;
                int width = view.getWidth();
                if (viewGroup != null) {
                    viewGroup.getLayoutParams().width = width;
                }
                ViewGroup viewGroup2 = this.O5;
                int width2 = view.getWidth();
                if (viewGroup2 != null) {
                    viewGroup2.getLayoutParams().width = width2;
                }
            }
        });
    }

    public final String x5(long j, String albumID, String itemID) {
        String schema;
        Intrinsics.checkNotNullParameter(albumID, "albumID");
        Intrinsics.checkNotNullParameter(itemID, "itemID");
        HashMap map = new HashMap();
        map.put("enter_from", "aladdin");
        map.put("tech_type", ProfileManager.VERSION);
        map.put("albumID", albumID);
        map.put("itemID", itemID);
        map.put("start_time", String.valueOf(j));
        map.put("search_result_id", this.Y5);
        map.put("search_id", C1176270gbe.LIZLLL());
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.host(SchemaInfo.Host.MICROAPP);
        builder.appId("tt8c13faae1328a1a9");
        builder.startPageAndQuery("pages/detail/index", map);
        builder.bdpLogLaunchFrom("general_search_aladdin");
        String ALADDIN = Scene.ALADDIN;
        Intrinsics.checkNotNullExpressionValue(ALADDIN, "ALADDIN");
        builder.scene(ALADDIN);
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
            return schema;
        }
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C865600Xql(FollowFeedLayout itemView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH) {
        super(itemView, interfaceC872300Y3t, a0Var, c1074360dxH);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.Q5 = "";
        this.R5 = "";
        this.S5 = SettingsManager.getInstance().getIntValue("search_teen_play_count", 1000);
        this.T5 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 393));
        this.U5 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 394));
        this.V5 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 395));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4ga_res_0x7f0ac5a9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.W5 = new C865620Xqn((KYSearchAlbumLayoutWithOverlay) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.Y5 = "";
    }

    public static void w5(int i, int i2, int i3, int i4, float f, float f2, int[] iArr) {
        if (i * 4 > i2 * 3) {
            int i5 = (int) (i3 - (f * 2));
            iArr[0] = i5;
            iArr[1] = (int) (i5 * f2);
        } else {
            int i6 = (int) (i3 * 0.72f);
            iArr[0] = i6;
            iArr[1] = (int) (i6 * f2);
        }
        float f3 = i4 * 0.72f;
        if (iArr[1] > f3) {
            int i7 = (int) f3;
            iArr[1] = i7;
            iArr[0] = (int) (i7 / f2);
        }
    }
}
