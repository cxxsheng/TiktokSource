package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS160S0100000_22;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.player.ReplayVideoPlayerHelper;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService;
import com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeBasicInfo;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideo;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideoModelContainer;
import com.ss.android.ugc.aweme.feed.model.live.vs.ReplayPaidInfo;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributePlayerListener;
import com.ss.android.ugc.aweme.live.distribute.ReplayDistributePlayerConfig;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import java.net.URLDecoder;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aV4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941550aV4 implements IReplayDistributePlayerHelper {
    public final ReplayDistributePlayerConfig LIZ;
    public final SmartImageView LIZIZ;
    public final FrameLayout LIZJ;
    public final C941410aUq LIZLLL;
    public final DuxImageView LJ;
    public final Episode LJFF;
    public boolean LJI;
    public long LJII;
    public long LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public boolean LJIIJJI;
    public LiveDistributePlayerListener LJIIL;
    public IReplayPlayerHelper LJIILIIL;
    public final C941560aV5 LJIILJJIL;
    public final AObjectS160S0100000_22 LJIILL;
    public final AObjectS160S0100000_22 LJIILLIIL;

    @Override // com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper
    public final void onHide() {
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper
    public final void onRelease() {
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper
    public final boolean isVS() {
        return C941580aV7.LIZJ(this.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper
    public final boolean isVerticalStream() {
        Episode episode = this.LJFF;
        if (episode == null || episode.style != 2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper
    public final void hideCover() {
        if (this.LIZ.getCoverUrl() == null || this.LIZIZ.getVisibility() == 8) {
            return;
        }
        this.LIZIZ.setVisibility(8);
        DuxImageView duxImageView = this.LJ;
        if (duxImageView != null) {
            duxImageView.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper
    public final void showCover() {
        if (this.LIZ.getCoverUrl() == null || this.LIZIZ.getVisibility() == 0) {
            return;
        }
        this.LIZIZ.setVisibility(0);
        DuxImageView duxImageView = this.LJ;
        if (duxImageView != null) {
            duxImageView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper
    public final void onShow() {
        Episode episode = this.LJFF;
        HashMap<String, String> logParams = this.LIZ.getLogParams();
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        HashMap mapLIZIZ = C941380aUn.LIZIZ(episode);
        mapLIZIZ.putAll(logParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_replay_video_window_show", mapLIZIZ, "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "mobReplayPreviewWindowCardShow", "(Lcom/ss/android/ugc/aweme/feed/model/live/vs/Episode;Ljava/util/HashMap;)V", "0");
        Episode episode2 = this.LJFF;
        HashMap<String, String> logParams2 = this.LIZ.getLogParams();
        Intrinsics.checkNotNullParameter(logParams2, "logParams");
        HashMap mapLIZIZ2 = C941380aUn.LIZIZ(episode2);
        mapLIZIZ2.putAll(logParams2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_replay_video_show", mapLIZIZ2, "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "mobReplayPreviewCardShow", "(Lcom/ss/android/ugc/aweme/feed/model/live/vs/Episode;Ljava/util/HashMap;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper
    public final void release() {
        MutableLiveData<Integer> mutableLiveDataLLIIIILZ;
        MutableLiveData<Long> replayPaidCountDown;
        this.LJII = 0L;
        this.LJIIIIZZ = 0L;
        this.LJI = false;
        IReplayPlayerHelper iReplayPlayerHelper = this.LJIILIIL;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.pause();
        }
        IReplayPlayerHelper iReplayPlayerHelper2 = this.LJIILIIL;
        if (iReplayPlayerHelper2 != null && (replayPaidCountDown = iReplayPlayerHelper2.getReplayPaidCountDown()) != null) {
            replayPaidCountDown.removeObserver(this.LJIILL);
        }
        IReplayPlayerHelper iReplayPlayerHelper3 = this.LJIILIIL;
        if (iReplayPlayerHelper3 != null && (mutableLiveDataLLIIIILZ = iReplayPlayerHelper3.LLIIIILZ()) != null) {
            mutableLiveDataLLIIIILZ.removeObserver(this.LJIILLIIL);
        }
        Context contextLIZ = C941580aV7.LIZ(this.LIZ);
        IReplayPlayerHelper iReplayPlayerHelper4 = this.LJIILIIL;
        if (iReplayPlayerHelper4 != null) {
            iReplayPlayerHelper4.LLIIIZ(contextLIZ, this.LJIILJJIL);
        }
        IReplayPlayerHelper iReplayPlayerHelper5 = this.LJIILIIL;
        if (iReplayPlayerHelper5 != null) {
            iReplayPlayerHelper5.release();
        }
        this.LJIILIIL = null;
        this.LJIIL = null;
        C2127608Fb.LIZ(C941580aV7.LIZIZ(this.LIZ));
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper
    public final void stop() {
        MutableLiveData<Integer> mutableLiveDataLLIIIILZ;
        MutableLiveData<Long> replayPaidCountDown;
        boolean z;
        ReplayPaidInfo replayPaidInfo;
        if (this.LJI) {
            LIZIZ(true);
        }
        C941410aUq c941410aUq = this.LIZLLL;
        if (c941410aUq != null) {
            Episode episode = this.LJFF;
            if (episode != null && (replayPaidInfo = episode.replayPaidInfo) != null && replayPaidInfo.hasViewRight()) {
                z = true;
            } else {
                z = false;
            }
            c941410aUq.updatePaidStatus(true, z, 0L);
        }
        IReplayPlayerHelper iReplayPlayerHelper = this.LJIILIIL;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.pause();
        }
        IReplayPlayerHelper iReplayPlayerHelper2 = this.LJIILIIL;
        if (iReplayPlayerHelper2 != null && (replayPaidCountDown = iReplayPlayerHelper2.getReplayPaidCountDown()) != null) {
            replayPaidCountDown.removeObserver(this.LJIILL);
        }
        IReplayPlayerHelper iReplayPlayerHelper3 = this.LJIILIIL;
        if (iReplayPlayerHelper3 != null && (mutableLiveDataLLIIIILZ = iReplayPlayerHelper3.LLIIIILZ()) != null) {
            mutableLiveDataLLIIIILZ.removeObserver(this.LJIILLIIL);
        }
        Context contextLIZ = C941580aV7.LIZ(this.LIZ);
        IReplayPlayerHelper iReplayPlayerHelper4 = this.LJIILIIL;
        if (iReplayPlayerHelper4 != null) {
            iReplayPlayerHelper4.LLIIIZ(contextLIZ, this.LJIILJJIL);
        }
        showCover();
        this.LJI = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
    @Override // com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void enterRoom() {
        /*
            r11 = this;
            com.ss.android.ugc.aweme.feed.model.live.vs.Episode r2 = r11.LJFF
            com.ss.android.ugc.aweme.live.distribute.ReplayDistributePlayerConfig r0 = r11.LIZ
            java.util.HashMap r1 = r0.getLogParams()
            java.lang.String r0 = "logParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r3 = "livesdk_replay_video_window_cover_click"
            java.util.HashMap r4 = X.C941380aUn.LIZIZ(r2)
            r4.putAll(r1)
            java.lang.String r5 = "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob"
            java.lang.String r6 = "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob"
            java.lang.String r7 = "mobReplayPreviewWindowCardClick"
            java.lang.String r8 = "(Lcom/ss/android/ugc/aweme/feed/model/live/vs/Episode;Ljava/util/HashMap;)V"
            java.lang.String r9 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r3, r4, r5, r6, r7, r8, r9)
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            com.ss.android.ugc.aweme.feed.model.live.vs.Episode r0 = r11.LJFF
            java.util.HashMap r0 = X.C941380aUn.LIZIZ(r0)
            r10.putAll(r0)
            com.ss.android.ugc.aweme.live.distribute.ReplayDistributePlayerConfig r0 = r11.LIZ
            java.util.HashMap r0 = r0.getLogParams()
            r10.putAll(r0)
            boolean r0 = r11.LJI
            r4 = 0
            r9 = 1
            java.lang.String r8 = ""
            if (r0 == 0) goto L87
            com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper r0 = r11.LJIILIIL
            r1 = 0
            if (r0 == 0) goto L87
            X.1HSc r0 = r0.getVideoSnapshotInfo()
            if (r0 == 0) goto L87
            com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper r0 = r11.LJIILIIL
            if (r0 == 0) goto L55
            X.1HSc r1 = r0.getVideoSnapshotInfo()
        L55:
            X.C072D.LIZ = r1
            com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper r0 = r11.LJIILIIL
            if (r0 == 0) goto L5e
            r0.setReleaseEnable(r4)
        L5e:
            com.ss.android.ugc.aweme.live.distribute.ReplayDistributePlayerConfig r0 = r11.LIZ
            android.content.Context r5 = X.C941580aV7.LIZ(r0)
            com.ss.android.ugc.aweme.feed.model.live.vs.Episode r6 = r11.LJFF
            java.lang.String r7 = r11.LJIIIZ
            if (r7 != 0) goto L6b
            r7 = r8
        L6b:
            java.lang.String r0 = r11.LJIIJ
            if (r0 == 0) goto L70
            r8 = r0
        L70:
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardActionHandler.LIZLLL(r5, r6, r7, r8, r9, r10)
        L78:
            r11.LJI = r4
            r11.LIZIZ(r9)
            com.ss.android.ugc.aweme.live.distribute.ReplayDistributePlayerConfig r0 = r11.LIZ
            long r0 = X.C941580aV7.LIZIZ(r0)
            X.C2127608Fb.LIZ(r0)
            return
        L87:
            com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper r0 = r11.LJIILIIL
            if (r0 == 0) goto L8e
            r0.setReleaseEnable(r9)
        L8e:
            com.ss.android.ugc.aweme.live.distribute.ReplayDistributePlayerConfig r0 = r11.LIZ
            android.content.Context r3 = X.C941580aV7.LIZ(r0)
            com.ss.android.ugc.aweme.feed.model.live.vs.Episode r2 = r11.LJFF
            java.lang.String r1 = r11.LJIIIZ
            if (r1 != 0) goto L9b
            r1 = r8
        L9b:
            java.lang.String r0 = r11.LJIIJ
            if (r0 == 0) goto La0
            r8 = r0
        La0:
            com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardActionHandler.LIZJ(r3, r2, r1, r8, r10)
            goto L78
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C941550aV4.enterRoom():void");
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper
    public final void registerReplayListener(LiveDistributePlayerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIL = listener;
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper
    public final void mute(boolean z) {
        IReplayPlayerHelper iReplayPlayerHelper = this.LJIILIIL;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.setMute(z);
        }
        LIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper
    public final void unregisterReplayListener(LiveDistributePlayerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIL = null;
    }

    public final void LIZ(boolean z) {
        LiveDistributePlayerListener liveDistributePlayerListener = this.LJIIL;
        if (liveDistributePlayerListener != null) {
            liveDistributePlayerListener.onMute(z);
        }
        if (z) {
            DuxImageView duxImageView = this.LJ;
            if (duxImageView != null) {
                duxImageView.setImageResource(R.drawable.__res_0x7f082edb);
            }
        } else {
            DuxImageView duxImageView2 = this.LJ;
            if (duxImageView2 != null) {
                duxImageView2.setImageResource(R.drawable.__res_0x7f082ee5);
            }
        }
        DuxImageView duxImageView3 = this.LJ;
        if (duxImageView3 != null) {
            duxImageView3.setImageTintList(ContextCompat.getColorStateList(C941580aV7.LIZ(this.LIZ), R.color.ConstTextInverse));
        }
    }

    public final void LIZIZ(boolean z) {
        if (this.LJII > 0) {
            this.LJIIIIZZ += System.currentTimeMillis() - this.LJII;
        }
        this.LJII = 0L;
        if (z) {
            Episode episode = this.LJFF;
            long j = this.LJIIIIZZ;
            HashMap<String, String> logParams = this.LIZ.getLogParams();
            Intrinsics.checkNotNullParameter(logParams, "logParams");
            if (j > 0) {
                HashMap mapLIZIZ = C941380aUn.LIZIZ(episode);
                mapLIZIZ.put("duration", String.valueOf(j));
                mapLIZIZ.putAll(logParams);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_replay_video_window_duration_v2", mapLIZIZ, "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "mobReplayPreviewWindowCardDuration", "(Lcom/ss/android/ugc/aweme/feed/model/live/vs/Episode;JLjava/util/HashMap;)V", "0");
            }
            this.LJIIIIZZ = 0L;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0aV5] */
    public C941550aV4(ReplayDistributePlayerConfig config) {
        String str;
        String str2;
        Long lValueOf;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        EpisodeBasicInfo episodeBasicInfo;
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        SmartImageView smartImageView = new SmartImageView(C941580aV7.LIZ(config));
        this.LIZIZ = smartImageView;
        FrameLayout frameLayout = new FrameLayout(C941580aV7.LIZ(config));
        this.LIZJ = frameLayout;
        this.LJIILJJIL = new IVideoPlayListener.Stub() { // from class: X.0aV5
            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoPause(videoStateInquirer, playEntity);
                this.a.LJI = false;
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoCompleted(videoStateInquirer, playEntity);
                C941550aV4 c941550aV4 = this.a;
                c941550aV4.LJI = false;
                c941550aV4.showCover();
                LiveDistributePlayerListener liveDistributePlayerListener = this.a.LJIIL;
                if (liveDistributePlayerListener != null) {
                    liveDistributePlayerListener.onPlayEnd();
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onRenderStart(videoStateInquirer, playEntity);
                C941550aV4 c941550aV4 = this.a;
                c941550aV4.LJI = true;
                c941550aV4.hideCover();
                LiveDistributePlayerListener liveDistributePlayerListener = this.a.LJIIL;
                if (liveDistributePlayerListener != null) {
                    liveDistributePlayerListener.onFirstFrame();
                }
                C941550aV4 c941550aV42 = this.a;
                Episode episode = c941550aV42.LJFF;
                HashMap<String, String> logParams = c941550aV42.LIZ.getLogParams();
                Intrinsics.checkNotNullParameter(logParams, "logParams");
                HashMap mapLIZIZ = C941380aUn.LIZIZ(episode);
                mapLIZIZ.putAll(logParams);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_replay_video_window_play", mapLIZIZ, "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardMob", "mobReplayPreviewWindowCardPlay", "(Lcom/ss/android/ugc/aweme/feed/model/live/vs/Episode;Ljava/util/HashMap;)V", "0");
                String scene = this.a.LIZ.getScene();
                long jLIZIZ = C941580aV7.LIZIZ(this.a.LIZ);
                long jCurrentTimeMillis = System.currentTimeMillis();
                C941550aV4 c941550aV43 = this.a;
                C941380aUn.LIZJ(jLIZIZ, jCurrentTimeMillis - c941550aV43.LJII, scene, "replay", C941580aV7.LIZJ(c941550aV43.LIZ));
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                super.onProgressUpdate(videoStateInquirer, playEntity, i, i2);
                C2127608Fb.LIZJ(C941580aV7.LIZIZ(this.a.LIZ), i, i2);
            }
        };
        this.LJIILL = new AObjectS160S0100000_22(this, 241);
        this.LJIILLIIL = new AObjectS160S0100000_22(this, 242);
        Episode episode = config.getEpisode();
        this.LJFF = episode;
        this.LJIIIZ = config.getLogParams().get("enter_from_merge");
        this.LJIIJ = config.getLogParams().get("enter_method");
        HashMap<String, String> logParams = config.getLogParams();
        if (episode != null && (episodeBasicInfo = episode.episodeBasicInfo) != null && episodeBasicInfo.isUgc()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        logParams.put("is_vs", str);
        if (episode != null) {
            str2 = episode.seasonId;
        } else {
            str2 = null;
        }
        logParams.put("vs_season_id", String.valueOf(str2));
        if (episode != null) {
            lValueOf = Long.valueOf(episode.id);
        } else {
            lValueOf = null;
        }
        logParams.put("vs_episode_id", String.valueOf(lValueOf));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(config.getContainer());
        config.getContainer().addView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        if (config.getCoverUrl() != null) {
            smartImageView.setVisibility(0);
            config.getContainer().addView(smartImageView, new ViewGroup.LayoutParams(-1, -1));
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) config.getCoverUrl());
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
        if (config.getMuteIconConfig().getEnable() && episode != null) {
            DuxImageView duxImageView = new DuxImageView(C941580aV7.LIZ(config), null, 6, 0);
            this.LJ = duxImageView;
            duxImageView.setVisibility(8);
            duxImageView.setImageResource(R.drawable.__res_0x7f082edb);
            duxImageView.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C941580aV7.LIZ(config), R.color.ConstTextInverse)));
            config.getContainer().addView(duxImageView, new ViewGroup.LayoutParams(config.getMuteIconConfig().getSize(), config.getMuteIconConfig().getSize()));
            ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.leftMargin = config.getMuteIconConfig().getMargin();
                marginLayoutParams2.rightMargin = config.getMuteIconConfig().getMargin();
                marginLayoutParams2.topMargin = config.getMuteIconConfig().getMargin();
                marginLayoutParams2.bottomMargin = config.getMuteIconConfig().getMargin();
            }
            LayoutParamExtensionsKt.setLayoutGravity(duxImageView, config.getMuteIconConfig().getLocate());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(duxImageView, this, 738));
        }
        if (config.getTagConfig().getEnable() && episode != null) {
            C941410aUq c941410aUq = new C941410aUq(C941580aV7.LIZ(config), config.getTagConfig().getSize());
            this.LIZLLL = c941410aUq;
            Intrinsics.checkNotNull(episode);
            c941410aUq.updateReplayTag(episode, true);
            config.getContainer().addView(c941410aUq, new ViewGroup.LayoutParams(-2, -2));
            ViewGroup.LayoutParams layoutParams2 = c941410aUq.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.leftMargin = config.getTagConfig().getMargin();
                marginLayoutParams.rightMargin = config.getTagConfig().getMargin();
                marginLayoutParams.topMargin = config.getTagConfig().getMargin();
                marginLayoutParams.bottomMargin = config.getTagConfig().getMargin();
            }
            LayoutParamExtensionsKt.setLayoutGravity(c941410aUq, config.getTagConfig().getLocate());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(config.getContainer(), new ACListenerS40S0100000_2(this, 3036));
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.IReplayDistributePlayerHelper
    public final void play(boolean z) {
        MutableLiveData<Integer> mutableLiveDataLLIIIILZ;
        MutableLiveData<Long> replayPaidCountDown;
        int i;
        String str;
        long j;
        String string;
        ReplayPaidInfo replayPaidInfo;
        String json;
        EpisodeVideo episodeVideo;
        EpisodeVideoModelContainer episodeVideoModelContainer;
        ReplayVideoPlayerHelper replayVideoPlayerHelperLIZ;
        if (this.LJI) {
            return;
        }
        C941380aUn.LIZLLL(C941580aV7.LIZIZ(this.LIZ), this.LIZ.getScene(), "replay", C941580aV7.LIZJ(this.LIZ));
        this.LJII = System.currentTimeMillis();
        if (this.LJIILIIL == null) {
            IReplayExternalVideoService replayVideoPlayerService = Live.getService().getReplayVideoPlayerService();
            if (replayVideoPlayerService != null) {
                replayVideoPlayerHelperLIZ = replayVideoPlayerService.LIZ(this.LIZJ);
            } else {
                replayVideoPlayerHelperLIZ = null;
            }
            this.LJIILIIL = replayVideoPlayerHelperLIZ;
        }
        showCover();
        this.LJIIJJI = z;
        IReplayPlayerHelper iReplayPlayerHelper = this.LJIILIIL;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.setMute(z);
        }
        LIZ(this.LJIIJJI);
        IReplayPlayerHelper iReplayPlayerHelper2 = this.LJIILIIL;
        if (iReplayPlayerHelper2 != null) {
            iReplayPlayerHelper2.setReleaseEnable(true);
        }
        HashMap map = new HashMap();
        map.putAll(this.LIZ.getLogParams());
        map.put("extra_log", URLDecoder.decode(GsonProtectorUtils.toJson(C09E0.LIZ(), this.LIZ.getLogParams())));
        IReplayPlayerHelper iReplayPlayerHelper3 = this.LJIILIIL;
        if (iReplayPlayerHelper3 != null) {
            ReplayDistributePlayerConfig replayDistributePlayerConfig = this.LIZ;
            Intrinsics.checkNotNullParameter(replayDistributePlayerConfig, "<this>");
            String scene = replayDistributePlayerConfig.getPaidBusiness().getScene();
            Episode episode = this.LJFF;
            String str2 = "";
            if (episode == null || (episodeVideo = episode.video) == null || (episodeVideoModelContainer = episodeVideo.playInfo) == null || (str = episodeVideoModelContainer.json) == null) {
                str = "";
            }
            long jLIZIZ = C2127608Fb.LIZIZ(C941580aV7.LIZIZ(this.LIZ));
            Episode episode2 = this.LJFF;
            long j2 = 0;
            if (episode2 != null) {
                j = episode2.roomId;
                j2 = episode2.id;
            } else {
                j = 0;
            }
            if (episode2 == null || (string = Long.valueOf(episode2.ownerUserId).toString()) == null) {
                string = "";
            }
            Episode episode3 = this.LJFF;
            if (episode3 != null && (replayPaidInfo = episode3.replayPaidInfo) != null && (json = GsonProtectorUtils.toJson(C09E0.LIZ(), replayPaidInfo)) != null) {
                str2 = json;
            }
            iReplayPlayerHelper3.LLII(scene, str, jLIZIZ, j, j2, string, null, str2, map, false);
        }
        IReplayPlayerHelper iReplayPlayerHelper4 = this.LJIILIIL;
        if (iReplayPlayerHelper4 != null) {
            C073G c073g = new C073G();
            if (isVerticalStream()) {
                i = 0;
            } else {
                i = 2;
            }
            c073g.b = i;
            iReplayPlayerHelper4.setPlayerConfiger(c073g);
        }
        Context contextLIZ = C941580aV7.LIZ(this.LIZ);
        IReplayPlayerHelper iReplayPlayerHelper5 = this.LJIILIIL;
        if (iReplayPlayerHelper5 != null) {
            iReplayPlayerHelper5.LLIIIL(contextLIZ, this.LJIILJJIL);
        }
        IReplayPlayerHelper iReplayPlayerHelper6 = this.LJIILIIL;
        if (iReplayPlayerHelper6 != null && (replayPaidCountDown = iReplayPlayerHelper6.getReplayPaidCountDown()) != null) {
            replayPaidCountDown.observeForever(this.LJIILL);
        }
        IReplayPlayerHelper iReplayPlayerHelper7 = this.LJIILIIL;
        if (iReplayPlayerHelper7 != null && (mutableLiveDataLLIIIILZ = iReplayPlayerHelper7.LLIIIILZ()) != null) {
            mutableLiveDataLLIIIILZ.observeForever(this.LJIILLIIL);
        }
    }
}
