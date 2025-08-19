package X;

import Y.ACListenerS59S0100000_22;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeBasicInfo;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeStats;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideo;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideoModelContainer;
import com.ss.android.ugc.aweme.feed.model.live.vs.ReplayPaidInfo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0aW8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942210aW8 extends AbstractViewOnClickListenerC945310ab8 {
    public final C0M4N i;
    public boolean j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public C1684220tov f2740m;
    public final C942230aWA n;

    @Override // X.AbstractViewOnClickListenerC945310ab8
    public final SmartImageView getCoverView() {
        return (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_p);
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8
    public final DuxTextView k2() {
        return (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_w);
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8
    public final SmartImageView l2() {
        return (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_o);
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8
    public final DuxImageView m2() {
        return (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_v);
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8
    public final DuxTextView o2() {
        return (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_q);
    }

    public final DuxTextView v2() {
        return (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_z);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public final void i2() throws JSONException {
        InterfaceC909370ZfA live;
        q2();
        this.j = false;
        C1684220tov c1684220tov = this.f2740m;
        if (c1684220tov != null && (live = c1684220tov.getLive()) != null) {
            live.LJJLIIIJLJLI(this.n);
        }
        C1684220tov c1684220tov2 = this.f2740m;
        if (c1684220tov2 != null) {
            c1684220tov2.release();
        }
        this.f2740m = null;
    }

    public final long u2() {
        C945400abH c945400abHLIZ;
        Episode episodeLIZ;
        C2Model mCurrentData = getMCurrentData();
        if (mCurrentData != null && (c945400abHLIZ = C942270aWE.LIZ(mCurrentData)) != null && (episodeLIZ = c945400abHLIZ.LIZ()) != null) {
            return episodeLIZ.id;
        }
        return 0L;
    }

    public final void x2() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_4);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() != 0) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
    }

    public final boolean w2() {
        C945400abH c945400abHLIZ;
        Episode episodeLIZ;
        EpisodeBasicInfo episodeBasicInfo;
        C2Model mCurrentData = getMCurrentData();
        boolean z = false;
        if (mCurrentData != null && (c945400abHLIZ = C942270aWE.LIZ(mCurrentData)) != null && (episodeLIZ = c945400abHLIZ.LIZ()) != null && (episodeBasicInfo = episodeLIZ.episodeBasicInfo) != null && episodeBasicInfo.isUgc()) {
            z = true;
        }
        return !z;
    }

    public final void A2(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_y);
        if (z) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            t2(this, view);
        } else {
            OperateMonitor.onClick(view, C942210aW8.class.getName());
            t2(this, view);
        }
    }

    public final void z2(int i) {
        ViewGroup.LayoutParams layoutParams;
        DuxTextView duxTextViewV2 = v2();
        if (duxTextViewV2 != null && (layoutParams = duxTextViewV2.getLayoutParams()) != null) {
            layoutParams.width = i;
            DuxTextView duxTextViewV22 = v2();
            if (duxTextViewV22 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextViewV22, layoutParams);
            }
        }
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        InterfaceC909370ZfA live;
        InterfaceC909370ZfA live2;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        q2();
        p2();
        C1684220tov c1684220tov = this.f2740m;
        if (c1684220tov != null && (live2 = c1684220tov.getLive()) != null) {
            live2.LLILL();
        }
        C1684220tov c1684220tov2 = this.f2740m;
        if (c1684220tov2 != null && (live = c1684220tov2.getLive()) != null) {
            live.LJJLIIIJLJLI(this.n);
        }
        this.j = false;
        this.k = 0L;
        this.l = 0L;
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8
    public final void j2(InterfaceC945330abA model) {
        C945400abH c945400abH;
        Episode episodeLIZ;
        String upRightStatusStr;
        boolean z;
        Intrinsics.checkNotNullParameter(model, "model");
        super.j2(model);
        if (!(model instanceof C945400abH) || (c945400abH = (C945400abH) model) == null || (episodeLIZ = c945400abH.LIZ()) == null) {
            return;
        }
        C945400abH c945400abHLIZ = C942270aWE.LIZ(getMCurrentData());
        Intrinsics.checkNotNull(c945400abHLIZ);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_1);
        if (viewGroup != null) {
            C1683830toI c1683830toI = new C1683830toI(DPlayerScene.ML_CHANNEL_LIVE_REPLAY);
            C1683860toL c1683860toL = new C1683860toL();
            c1683860toL.LIZ = false;
            c1683830toI.LJFF(c1683860toL);
            C909210Zeu c909210Zeu = new C909210Zeu();
            DClientConfig dClientConfig = c1683830toI.LIZ;
            dClientConfig.LJIIZILJ = c909210Zeu;
            C1684220tov c1684220tovLIZJ = C1684210tou.LIZJ(viewGroup, dClientConfig);
            this.f2740m = c1684220tovLIZJ;
            c1684220tovLIZJ.LJIILL(c945400abHLIZ);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_0);
        EpisodeStats episodeStats = episodeLIZ.episodeTopRightStats;
        if (episodeStats == null || (upRightStatusStr = episodeStats.getUpRightStatusStr()) == null) {
            upRightStatusStr = "";
        }
        textView.setText(upRightStatusStr);
        x2();
        ReplayPaidInfo replayPaidInfo = episodeLIZ.replayPaidInfo;
        if (replayPaidInfo != null && replayPaidInfo.isPaidEpisode()) {
            A2(true);
            ReplayPaidInfo replayPaidInfo2 = episodeLIZ.replayPaidInfo;
            if (replayPaidInfo2 != null && replayPaidInfo2.hasViewRight()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_x);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                DuxTextView duxTextViewV2 = v2();
                if (duxTextViewV2 != null) {
                    duxTextViewV2.setVisibility(0);
                }
                z2(DuxUnitExtensionKt.dp2px(44));
                DuxTextView duxTextViewV22 = v2();
                if (duxTextViewV22 != null) {
                    duxTextViewV22.setText("已购买");
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_x);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                }
                DuxTextView duxTextViewV23 = v2();
                if (duxTextViewV23 != null) {
                    duxTextViewV23.setVisibility(8);
                }
            }
        } else {
            A2(false);
        }
        DuxImageView duxImageViewM2 = m2();
        if (duxImageViewM2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageViewM2, new ACListenerS59S0100000_22(this, 43));
        }
        if (C1BG0.LIZ()) {
            Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{l2(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_3), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_x), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_z), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_v)}).iterator();
            while (it.hasNext()) {
                C1BG0.LIZIZ((View) it.next());
            }
        }
    }

    public static void t2(C942210aW8 c942210aW8, View view) {
        InterfaceC945330abA interfaceC945330abA;
        C945400abH c945400abH;
        Episode episodeLIZ;
        String str;
        InterfaceC909370ZfA live;
        HashMap<Long, Long> map;
        C2362191HSc c2362191HScLJLLLLLL;
        InterfaceC909370ZfA live2;
        InterfaceC909370ZfA live3;
        EpisodeVideoModelContainer episodeVideoModelContainer;
        super.onClick(view);
        C2Model mCurrentData = c942210aW8.getMCurrentData();
        String simpleName = null;
        if ((mCurrentData instanceof InterfaceC945330abA) && (interfaceC945330abA = (InterfaceC945330abA) mCurrentData) != null && (interfaceC945330abA instanceof C945400abH) && (c945400abH = (C945400abH) interfaceC945330abA) != null && (episodeLIZ = c945400abH.LIZ()) != null) {
            Context context = c942210aW8.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C937500aOX c937500aOX = new C937500aOX(context, episodeLIZ.id);
            EpisodeVideo episodeVideo = episodeLIZ.video;
            if (episodeVideo != null && (episodeVideoModelContainer = episodeVideo.playInfo) != null) {
                str = episodeVideoModelContainer.json;
            } else {
                str = null;
            }
            c937500aOX.LIZJ = str;
            if (c942210aW8.j) {
                c937500aOX.LIZLLL = Boolean.TRUE;
                C1684220tov c1684220tov = c942210aW8.f2740m;
                if (c1684220tov != null && (live3 = c1684220tov.getLive()) != null) {
                    c2362191HScLJLLLLLL = live3.LJLLLLLL();
                } else {
                    c2362191HScLJLLLLLL = null;
                }
                C072D.LIZ = c2362191HScLJLLLLLL;
                C1684220tov c1684220tov2 = c942210aW8.f2740m;
                if (c1684220tov2 != null && (live2 = c1684220tov2.getLive()) != null) {
                    live2.LJLJLJ(false);
                }
            } else {
                c937500aOX.LIZLLL = Boolean.FALSE;
                C1684220tov c1684220tov3 = c942210aW8.f2740m;
                if (c1684220tov3 != null && (live = c1684220tov3.getLive()) != null) {
                    live.LJLJLJ(true);
                }
            }
            Bundle bundle = new Bundle();
            bundle.putString("enter_from_merge", "homepage_mediumvideo");
            bundle.putString("enter_method", "live_cell");
            Bundle bundle2 = new Bundle();
            bundle2.putString("show_order", String.valueOf(c942210aW8.getAdapterPosition()));
            bundle2.putString("is_medium_video_page", "2");
            bundle2.putString("data_type", "live");
            bundle2.putString("card_type", "large");
            bundle2.putString("id", String.valueOf(episodeLIZ.id));
            bundle.putBundle("replay_log_params", bundle2);
            c937500aOX.LJFF = bundle;
            LiveOuterService.LLLLLLIL().LJJLIL();
            C620150ODy.LIZ.LJIIIIZZ(c937500aOX, bundle);
            long jU2 = c942210aW8.u2();
            if (jU2 > 0 && (map = C942260aWD.LIZ) != null) {
                map.remove(Long.valueOf(jU2));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c942210aW8.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.car.pla5.l.LiveReplayFullSpanCardHolder", "com_ss_android_ugc_aweme_ml_video_channel_card_playable_live_LiveReplayFullSpanCardHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0190  */
    @Override // X.C1B93
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLZZLLIL(com.ss.android.ugc.aweme.o.focusplay.common.CardContextState r21, X.C1B9A r22) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C942210aW8.LLZZLLIL(com.ss.android.ugc.aweme.o.focusplay.common.CardContextState, X.1B9A):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0aWA] */
    public C942210aW8(View itemView, IC2DisplayListener displayListener, C0M4N c0m4n) {
        super(itemView, displayListener, c0m4n);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(displayListener, "displayListener");
        this.i = c0m4n;
        this.n = new InterfaceC942190aW6() { // from class: X.0aWA
            @Override // X.InterfaceC942190aW6
            public final void LJJIJL() {
            }

            @Override // X.InterfaceC942190aW6
            public final void onLiveEnd() {
            }

            @Override // X.InterfaceC942190aW6
            public final void onPlay() {
            }

            @Override // X.InterfaceC942190aW6
            public final void onPlayCompleted() {
            }

            @Override // X.InterfaceC942190aW6
            public final void onPlayFailed(String str) {
            }

            @Override // X.InterfaceC942190aW6
            public final void onStallStart() {
            }

            @Override // X.InterfaceC942190aW6
            public final void onStopped() {
            }

            @Override // X.InterfaceC942190aW6
            public final void onReplayFreePlayStart() {
                this.a.r2();
                this.a.x2();
                this.a.A2(true);
            }

            @Override // X.InterfaceC942190aW6
            public final void onReplayFreePlayEnd() {
                this.a.p2();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.itemView, R.id.o_4);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() != 8) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                this.a.A2(false);
            }

            @Override // X.InterfaceC942190aW6
            public final void onRenderFirstFrame() {
                SmartImageView coverView;
                C942210aW8 c942210aW8 = this.a;
                c942210aW8.j = true;
                c942210aW8.l = System.currentTimeMillis();
                C942210aW8 c942210aW82 = this.a;
                SmartImageView coverView2 = c942210aW82.getCoverView();
                if ((coverView2 == null || coverView2.getVisibility() != 8) && (coverView = c942210aW82.getCoverView()) != null) {
                    coverView.setVisibility(8);
                }
                this.a.r2();
                this.a.x2();
                long jU2 = this.a.u2();
                C942210aW8 c942210aW83 = this.a;
                C941400aUp.LIZ(jU2, c942210aW83.l - c942210aW83.k, "replay", c942210aW83.w2());
                this.a.k = 0L;
            }

            @Override // X.InterfaceC942190aW6
            public final void onReplayHasFullRight() {
                InterfaceC909370ZfA live;
                C945400abH c945400abHLIZ;
                Episode episodeLIZ;
                ReplayPaidInfo replayPaidInfo;
                C945400abH c945400abHLIZ2;
                Episode episodeLIZ2;
                ReplayPaidInfo replayPaidInfo2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.itemView, R.id.o_x);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                DuxTextView duxTextViewV2 = this.a.v2();
                if (duxTextViewV2 != null) {
                    duxTextViewV2.setVisibility(0);
                }
                this.a.z2(DuxUnitExtensionKt.dp2px(44));
                DuxTextView duxTextViewV22 = this.a.v2();
                if (duxTextViewV22 != null) {
                    duxTextViewV22.setText("已购买");
                }
                C2Model mCurrentData = this.a.getMCurrentData();
                if (mCurrentData != null && (c945400abHLIZ2 = C942270aWE.LIZ(mCurrentData)) != null && (episodeLIZ2 = c945400abHLIZ2.LIZ()) != null && (replayPaidInfo2 = episodeLIZ2.replayPaidInfo) != null) {
                    replayPaidInfo2.mockViewRight(true);
                }
                C2Model mCurrentData2 = this.a.getMCurrentData();
                if (mCurrentData2 != null && (c945400abHLIZ = C942270aWE.LIZ(mCurrentData2)) != null && (episodeLIZ = c945400abHLIZ.LIZ()) != null && (replayPaidInfo = episodeLIZ.replayPaidInfo) != null) {
                    replayPaidInfo.mockDelivery(true);
                }
                C1684220tov c1684220tov = this.a.f2740m;
                if (c1684220tov != null && (live = c1684220tov.getLive()) != null) {
                    live.LJJJLIIL(C1686790tt4.LIZ);
                }
                this.a.r2();
                this.a.x2();
                this.a.A2(true);
            }

            @Override // X.InterfaceC942190aW6
            public final void LIZIZ(Pair<Integer, Integer> size) {
                Intrinsics.checkNotNullParameter(size, "size");
            }

            @Override // X.InterfaceC942190aW6
            public final void onSeiUpdate(String sei) {
                Intrinsics.checkNotNullParameter(sei, "sei");
            }

            @Override // X.InterfaceC942190aW6
            public final void onReplayFreePlayCountDown(long j) {
                C945400abH c945400abHLIZ;
                Episode episodeLIZ;
                ReplayPaidInfo replayPaidInfo;
                C2Model mCurrentData = this.a.getMCurrentData();
                if (mCurrentData != null && (c945400abHLIZ = C942270aWE.LIZ(mCurrentData)) != null && (episodeLIZ = c945400abHLIZ.LIZ()) != null && (replayPaidInfo = episodeLIZ.replayPaidInfo) != null && !replayPaidInfo.hasViewRight()) {
                    DuxTextView duxTextViewV2 = this.a.v2();
                    if (duxTextViewV2 != null) {
                        duxTextViewV2.setVisibility(0);
                    }
                    this.a.z2(DuxUnitExtensionKt.dp2px(65));
                    DuxTextView duxTextViewV22 = this.a.v2();
                    if (duxTextViewV22 != null) {
                        duxTextViewV22.setText(C942350aWM.LIZJ(j / 1000));
                    }
                }
            }

            @Override // X.InterfaceC942190aW6
            public final void LIZ(int i, int i2) {
                long jU2 = this.a.u2();
                long j = i;
                if (jU2 > 0 && j > 0) {
                    if (C942260aWD.LIZ == null) {
                        C942260aWD.LIZ = new HashMap<>();
                    }
                    HashMap<Long, Long> map = C942260aWD.LIZ;
                    if (map != null) {
                        map.put(Long.valueOf(jU2), Long.valueOf(j));
                    }
                }
            }
        };
    }
}
