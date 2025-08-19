package com.bytedance.android.livesdk.chatroom.replay.player;

import X.AnonymousClass0732;
import X.AnonymousClass0755;
import X.C073G;
import X.C1712206gP;
import X.C18397072i;
import X.C18402072n;
import X.C18496076d;
import X.C21248617yr;
import X.C2362191HSc;
import X.C942900aXF;
import X.InterfaceC1819506xi;
import X.InterfaceC18398072j;
import X.InterfaceC18401072m;
import X.InterfaceC18403072o;
import Y.AUListenerS191S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.replay.paid.PaidReplayPresenter;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.base.view.ReplayVideoPlayerView;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ReplayVideoPlayerHelper implements IReplayPlayerHelper {
    public final FrameLayout LIZ;
    public FrameLayout LIZIZ;
    public FrameLayout LIZJ;
    public final int LIZLLL;
    public final ReplayVideoPlayerView LJ;
    public C18397072i LJFF;
    public InterfaceC18403072o LJI;
    public final InterfaceC18401072m LJII;
    public IMessageManager LJIIIIZZ;
    public final C18402072n LJIIIZ;

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper, X.InterfaceC1750906me
    public final boolean isPlaying() {
        return this.LJ.isPlaying();
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper, X.InterfaceC1750906me
    public final void pause() {
        this.LJ.pause();
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper, X.InterfaceC1750906me
    public final void resume() {
        this.LJ.resume();
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final MutableLiveData<Integer> LLIIIILZ() {
        InterfaceC18401072m interfaceC18401072m = this.LJII;
        if (interfaceC18401072m != null) {
            return interfaceC18401072m.LIZ();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final MutableLiveData<Long> getReplayPaidCountDown() {
        InterfaceC18401072m interfaceC18401072m = this.LJII;
        if (interfaceC18401072m != null) {
            return interfaceC18401072m.getReplayPaidCountDown();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final C2362191HSc getVideoSnapshotInfo() {
        SimpleMediaView simpleMediaView = this.LJ.LIZ;
        if (simpleMediaView != null) {
            return simpleMediaView.fetchVideoSnapshotInfo();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void showCover() {
        C18496076d view;
        C18397072i c18397072i = this.LJFF;
        if (c18397072i != null && c18397072i.LIZ != null) {
            c18397072i.LIZIZ();
            InterfaceC18398072j interfaceC18398072j = c18397072i.LIZJ;
            if (interfaceC18398072j != null && (view = interfaceC18398072j.getView()) != null) {
                view.setVisibility(0);
                view.setAlpha(1.0f);
            }
        }
    }

    public final void LIZIZ() {
        FrameLayout frameLayout = this.LIZIZ;
        if (frameLayout != null && this.LIZ.indexOfChild(frameLayout) > -1) {
            return;
        }
        FrameLayout frameLayout2 = this.LIZIZ;
        if (frameLayout2 != null) {
            LIZJ(frameLayout2);
        }
        FrameLayout frameLayout3 = new FrameLayout(this.LIZ.getContext());
        this.LIZIZ = frameLayout3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, new ViewGroup.LayoutParams(-1, -1));
        this.LIZ.addView(frameLayout3);
        FrameLayout frameLayout4 = this.LIZJ;
        if (frameLayout4 != null) {
            LIZJ(frameLayout4);
        }
        this.LIZJ = null;
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper, X.InterfaceC1750906me
    public final void release() {
        InterfaceC18401072m interfaceC18401072m = this.LJII;
        if (interfaceC18401072m != null) {
            interfaceC18401072m.release();
        }
        FrameLayout frameLayout = this.LIZIZ;
        if (frameLayout != null) {
            LIZJ(frameLayout);
        }
        this.LIZIZ = null;
        FrameLayout frameLayout2 = this.LIZJ;
        if (frameLayout2 != null) {
            LIZJ(frameLayout2);
        }
        this.LIZJ = null;
        this.LJ.release();
        C18397072i c18397072i = this.LJFF;
        if (c18397072i != null) {
            c18397072i.LIZIZ();
            c18397072i.LIZIZ = null;
            c18397072i.LIZLLL = null;
        }
        this.LJFF = null;
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void resolutionDegrade() {
        C073G c073g;
        Resolution resolution;
        int iIndexOf;
        ReplayVideoPlayerView replayVideoPlayerView = this.LJ;
        List<? extends Resolution> list = replayVideoPlayerView.LJ;
        if (list != null && (c073g = replayVideoPlayerView.LIZIZ) != null && (resolution = c073g.a) != null && (iIndexOf = list.indexOf(resolution)) > 0) {
            List<? extends Resolution> list2 = replayVideoPlayerView.LJ;
            Intrinsics.checkNotNull(list2);
            Resolution resolution2 = list2.get(iIndexOf - 1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resolutionDegrade,curr=");
            sb.append(resolution.name());
            sb.append(",target=");
            sb.append(resolution2.name());
            String event = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(event, "event");
            C073G c073g2 = replayVideoPlayerView.LIZIZ;
            if (c073g2 != null) {
                c073g2.a = resolution2;
            }
            SimpleMediaView simpleMediaView = replayVideoPlayerView.LIZ;
            if (simpleMediaView != null) {
                simpleMediaView.setResolution(resolution2, false);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void hideCover() {
        InterfaceC18398072j interfaceC18398072j;
        C18496076d view;
        AnimatorSet animatorSet;
        final C18397072i c18397072i = this.LJFF;
        if (c18397072i != null && (interfaceC18398072j = c18397072i.LIZJ) != null && (view = interfaceC18398072j.getView()) != null && view.getVisibility() == 0) {
            if (c18397072i.LIZLLL == null) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(500L);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS191S0100000_3(c18397072i, 0));
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.setDuration(1000L);
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS191S0100000_3(c18397072i, 1));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.072k
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation, boolean z) {
                        C18496076d view2;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        InterfaceC18398072j interfaceC18398072j2 = c18397072i.LIZJ;
                        if (interfaceC18398072j2 != null && (view2 = interfaceC18398072j2.getView()) != null) {
                            view2.setVisibility(8);
                        }
                        InterfaceC18398072j interfaceC18398072j3 = c18397072i.LIZJ;
                        if (interfaceC18398072j3 != null) {
                            interfaceC18398072j3.LIZIZ(1.0f);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation, boolean z) {
                        C18496076d view2;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        InterfaceC18398072j interfaceC18398072j2 = c18397072i.LIZJ;
                        if (interfaceC18398072j2 != null && (view2 = interfaceC18398072j2.getView()) != null) {
                            view2.setVisibility(0);
                        }
                        InterfaceC18398072j interfaceC18398072j3 = c18397072i.LIZJ;
                        if (interfaceC18398072j3 != null) {
                            interfaceC18398072j3.LIZIZ(1.0f);
                        }
                    }
                });
                animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                c18397072i.LIZLLL = animatorSet2;
            }
            AnimatorSet animatorSet3 = c18397072i.LIZLLL;
            if ((animatorSet3 != null && animatorSet3.isRunning()) || (animatorSet = c18397072i.LIZLLL) == null) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void setPlayerConfiger(C073G c073g) {
        this.LJ.LIZIZ = c073g;
    }

    public static void LIZJ(View view) {
        ViewGroup viewGroup;
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void LLIFFJFJJ(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC18401072m interfaceC18401072m = this.LJII;
        if (interfaceC18401072m != null) {
            interfaceC18401072m.LLIFFJFJJ(action);
        }
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void seek(long j) {
        SimpleMediaView simpleMediaView = this.LJ.LIZ;
        if (simpleMediaView != null) {
            simpleMediaView.seekTo(j);
        }
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void setLoop(boolean z) {
        ReplayVideoPlayerView replayVideoPlayerView = this.LJ;
        replayVideoPlayerView.LJFF = z;
        SimpleMediaView simpleMediaView = replayVideoPlayerView.LIZ;
        if (simpleMediaView != null) {
            simpleMediaView.setLoop(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void setMute(boolean z) {
        ReplayVideoPlayerView replayVideoPlayerView = this.LJ;
        replayVideoPlayerView.LJI = z;
        SimpleMediaView simpleMediaView = replayVideoPlayerView.LIZ;
        if (simpleMediaView != null) {
            simpleMediaView.setMute(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void setReleaseEnable(boolean z) {
        SimpleMediaView simpleMediaView = this.LJ.LIZ;
        if (simpleMediaView != null) {
            simpleMediaView.setReleaseEngineEnabled(z);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.072n] */
    public ReplayVideoPlayerHelper(FrameLayout mVideoPlayerContainer) {
        PaidReplayPresenter paidReplayPresenterLIZJ;
        Intrinsics.checkNotNullParameter(mVideoPlayerContainer, "mVideoPlayerContainer");
        this.LIZ = mVideoPlayerContainer;
        this.LIZLLL = 1000;
        ReplayVideoPlayerView replayVideoPlayerView = new ReplayVideoPlayerView();
        AFLambdaS380S0000000_22 aFLambdaS380S0000000_22 = AFLambdaS380S0000000_22.get$arr$(82);
        Intrinsics.checkNotNullParameter(aFLambdaS380S0000000_22, "<set-?>");
        replayVideoPlayerView.LJII = aFLambdaS380S0000000_22;
        this.LJ = replayVideoPlayerView;
        VSApplicationScope scope = VSScopeUtil.INSTANCE.getScope();
        ScopeManager.LIZ.getClass();
        InterfaceC1819506xi interfaceC1819506xi = (InterfaceC1819506xi) ScopeManager.LJFF(scope, InterfaceC1819506xi.class);
        if (interfaceC1819506xi != null) {
            paidReplayPresenterLIZJ = interfaceC1819506xi.LIZJ();
        } else {
            paidReplayPresenterLIZJ = null;
        }
        this.LJII = paidReplayPresenterLIZJ;
        this.LJIIIZ = new IVideoPlayListener.Stub() { // from class: X.072n
            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoPause(videoStateInquirer, playEntity);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onPlaybackStateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
                super.onPlaybackStateChanged(videoStateInquirer, playEntity, i);
                InterfaceC18403072o interfaceC18403072o = this.a.LJI;
                if (interfaceC18403072o != null) {
                    interfaceC18403072o.LIZ(i);
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
                String str;
                super.onError(videoStateInquirer, playEntity, error);
                InterfaceC18403072o interfaceC18403072o = this.a.LJI;
                if (interfaceC18403072o != null) {
                    if (error == null || (str = error.description) == null) {
                        str = "unknown error";
                    }
                    interfaceC18403072o.onError(str);
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                super.onProgressUpdate(videoStateInquirer, playEntity, i, i2);
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void LLIIIJ(Context context, C942900aXF listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJI = null;
        LLIIIZ(context, this.LJIIIZ);
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void LLIIIZ(Context context, IVideoPlayListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        VideoContext.getVideoContext(context).unregisterVideoPlayListener(listener);
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void LLIIJLIL(Context context, C942900aXF listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJI = listener;
        LLIIIL(context, this.LJIIIZ);
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void LLIIIL(Context context, IVideoPlayListener listener) {
        VideoContext videoContext;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (PadConfigUtils.LIZJ() && (videoContext = VideoContext.getVideoContext(context)) != null) {
            videoContext.setAutoUpdateUiFlags(false);
        }
        VideoContext.getVideoContext(context).registerVideoPlayListener(listener);
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void LLIIJI(Episode episode, ImageView.ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        if (this.LJFF == null) {
            this.LJFF = new C18397072i();
        }
        LIZIZ();
        C18397072i c18397072i = this.LJFF;
        if (c18397072i != null) {
            c18397072i.LIZ(episode.cover(), this.LIZIZ, R.drawable.__res_0x7f0860ae, scaleType);
        }
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void setTag(String tag, String subTag) {
        TTVideoEngine videoEngine;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        ReplayVideoPlayerView replayVideoPlayerView = this.LJ;
        replayVideoPlayerView.getClass();
        replayVideoPlayerView.LIZJ = tag;
        replayVideoPlayerView.LIZLLL = subTag;
        SimpleMediaView simpleMediaView = replayVideoPlayerView.LIZ;
        if (simpleMediaView != null && (videoEngine = simpleMediaView.getVideoEngine()) != null) {
            videoEngine.setTag(tag);
            videoEngine.setSubTag(subTag);
        }
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void LLIIII(String coverUrl, int i, ImageView.ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        if (this.LJFF == null) {
            this.LJFF = new C18397072i();
        }
        IImageModel iImageModel = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
        ArrayList arrayList = new ArrayList();
        arrayList.add(coverUrl);
        iImageModel.setUrls(arrayList);
        LIZIZ();
        C18397072i c18397072i = this.LJFF;
        if (c18397072i != null) {
            c18397072i.LIZ(iImageModel, this.LIZIZ, i, scaleType);
        }
    }

    @Override // X.InterfaceC1750906me
    public final void LIZ(String videoInfo, FrameLayout container, long j, PlayEntity playEntity) {
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LJ.LIZ(videoInfo, container, j, playEntity);
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void LLIIL(String scene, String videoInfo, long j, long j2, String anchorId, PlayEntity playEntity, ReplayPaidInfo replayPaidInfo, Map mobParams, boolean z) {
        int videoRefInt;
        long j3 = j;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        VideoModel videoModelLJ = AnonymousClass0732.LJ(videoInfo);
        if (videoModelLJ != null) {
            videoRefInt = videoModelLJ.getVideoRefInt(3);
        } else {
            videoRefInt = 0;
        }
        if (j3 >= videoRefInt * this.LIZLLL) {
            j3 = 0;
        }
        LIZIZ();
        if (replayPaidInfo != null && this.LIZJ == null) {
            FrameLayout frameLayout = new FrameLayout(this.LIZ.getContext());
            this.LIZJ = frameLayout;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            this.LIZ.addView(frameLayout);
        }
        FrameLayout frameLayout2 = this.LIZJ;
        if (frameLayout2 != null) {
            WRDSManager wRDSManagerLIZ = C1712206gP.LIZIZ().LIZ(j2);
            AnonymousClass0755 anonymousClass0755LIZIZ = C1712206gP.LIZIZ();
            Context context = frameLayout2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.LJIIIIZZ = anonymousClass0755LIZIZ.LIZIZ(context, j2, "live-replay_search_preview", wRDSManagerLIZ, anchorId);
            HashMap map = new HashMap(mobParams);
            map.put("room_id", String.valueOf(j2));
            anchorId.toString();
            map.put("anchor_id", anchorId);
            map.put("is_paidlive", ProfileManager.VERSION);
            map.put("buyticket_module_form", "paidlive_window_tryend_card_replay");
            InterfaceC18401072m interfaceC18401072m = this.LJII;
            if (interfaceC18401072m != null) {
                interfaceC18401072m.LIZIZ(frameLayout2, replayPaidInfo, scene, map, this.LJIIIIZZ, z);
            }
            InterfaceC18401072m interfaceC18401072m2 = this.LJII;
            if (interfaceC18401072m2 != null) {
                interfaceC18401072m2.LIZLLL(j3);
            } else {
                j3 = 0;
            }
        }
        FrameLayout frameLayout3 = this.LIZIZ;
        if (frameLayout3 != null) {
            this.LJ.LIZ(videoInfo, frameLayout3, j3, playEntity);
        }
    }

    @Override // com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper
    public final void LLII(String scene, String videoInfo, long j, long j2, long j3, String anchorId, PlayEntity playEntity, String str, Map<String, String> mobParams, boolean z) {
        ReplayPaidInfo replayPaidInfo;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        if (!TextUtils.isEmpty(str)) {
            try {
                replayPaidInfo = (ReplayPaidInfo) GsonHelper.get().fromJson(str, ReplayPaidInfo.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.pl.rep34", "pl", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            replayPaidInfo = null;
        }
        LLIIL(scene, videoInfo, j, j2, anchorId, playEntity, replayPaidInfo, mobParams, z);
    }
}
