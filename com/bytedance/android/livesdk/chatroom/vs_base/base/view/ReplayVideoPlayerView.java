package com.bytedance.android.livesdk.chatroom.vs_base.base.view;

import X.AnonymousClass0732;
import X.C073G;
import X.InterfaceC1750906me;
import X.InterfaceC1758906nw;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayABSettingKeys;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.datasource.SimplePlayUrlConstructor;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayVideoPlayerView implements InterfaceC1750906me {
    public SimpleMediaView LIZ;
    public C073G LIZIZ;
    public List<? extends Resolution> LJ;
    public boolean LJFF;
    public boolean LJI;
    public String LIZJ = "vs_long_video";
    public String LIZLLL = "vs_video_unknown";
    public Function1<? super TTVideoEngine, Unit> LJII = AFLambdaS355S0000000_3.get$arr$(432);

    @Override // X.InterfaceC1750906me
    public final void pause() {
        SimpleMediaView simpleMediaView = this.LIZ;
        if (simpleMediaView != null) {
            simpleMediaView.pause();
        }
    }

    @Override // X.InterfaceC1750906me
    public final void resume() {
        SimpleMediaView simpleMediaView = this.LIZ;
        if (simpleMediaView != null) {
            simpleMediaView.play();
        }
    }

    @Override // X.InterfaceC1750906me
    public final boolean isPlaying() {
        SimpleMediaView simpleMediaView = this.LIZ;
        if (simpleMediaView == null || !simpleMediaView.isPlaying()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1750906me
    public final void release() {
        ViewParent parent;
        ViewGroup viewGroup;
        SimpleMediaView simpleMediaView = this.LIZ;
        if (simpleMediaView != null) {
            simpleMediaView.setAsyncRelease(true);
        }
        SimpleMediaView simpleMediaView2 = this.LIZ;
        if (simpleMediaView2 != null) {
            simpleMediaView2.release();
        }
        SimpleMediaView simpleMediaView3 = this.LIZ;
        if (simpleMediaView3 != null) {
            parent = simpleMediaView3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LIZ);
        }
        this.LIZ = null;
    }

    @Override // X.InterfaceC1750906me
    public final void LIZ(String videoInfo, FrameLayout container, long j, PlayEntity playEntity) {
        Resolution resolutionLIZIZ;
        C073G c073g;
        List<Resolution> listLIZ;
        ViewGroup viewGroup;
        Integer numValueOf;
        SimpleMediaView simpleMediaView;
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        Intrinsics.checkNotNullParameter(container, "container");
        boolean z = true;
        if (this.LIZ == null) {
            this.LIZ = new SimpleMediaView(container.getContext());
            VideoContext videoContext = VideoContext.getVideoContext(container.getContext());
            if (videoContext != null) {
                videoContext.setAutoChangeOrientation(false);
            }
            C073G c073g2 = this.LIZIZ;
            if (c073g2 != null && (numValueOf = Integer.valueOf(c073g2.c)) != null) {
                if (numValueOf.intValue() == 0) {
                    SimpleMediaView simpleMediaView2 = this.LIZ;
                    if (simpleMediaView2 != null) {
                        try {
                            Boolean value = ReplayABSettingKeys.LIVE_REPLAY_PLAYER_USE_SURFACEVIEW.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            simpleMediaView2.setUseSurfaceView(value.booleanValue());
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vs_.ba.v.rep64", "seusesurvfo", "java/lang/Throwable", ProfileManager.VERSION);
                            ALogger.e("ReplayVideoPlayerView", "setUseSurfaceViewFor", th);
                        }
                    }
                } else if (numValueOf.intValue() == 1) {
                    SimpleMediaView simpleMediaView3 = this.LIZ;
                    if (simpleMediaView3 != null) {
                        simpleMediaView3.setUseSurfaceView(true);
                    }
                } else if (numValueOf.intValue() == 2 && (simpleMediaView = this.LIZ) != null) {
                    simpleMediaView.setUseSurfaceView(false);
                }
            }
        }
        if (container.indexOfChild(this.LIZ) < 0) {
            SimpleMediaView simpleMediaView4 = this.LIZ;
            if (simpleMediaView4 != null) {
                simpleMediaView4.setVisibility(8);
                ViewParent parent = simpleMediaView4.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LIZ);
                }
            }
            SimpleMediaView simpleMediaView5 = this.LIZ;
            if (simpleMediaView5 != null) {
                simpleMediaView5.setVisibility(0);
            }
            container.addView(this.LIZ, 0);
        }
        if (playEntity != null) {
            SimpleMediaView simpleMediaView6 = this.LIZ;
            if (simpleMediaView6 != null) {
                simpleMediaView6.setPlayEntity(playEntity);
            }
        } else {
            PlayEntity playEntity2 = new PlayEntity();
            if (!TextUtils.isEmpty(null) && TextUtils.equals(null, videoInfo)) {
                playEntity2.setVideoModel(null);
            } else {
                playEntity2.setVideoModel(AnonymousClass0732.LJ(videoInfo));
            }
            PlaySettings defaultSettings = PlaySettings.getDefaultSettings();
            if (j > 0) {
                defaultSettings.setKeepPosition(false);
                playEntity2.setStartPosition(j);
            }
            C073G c073g3 = this.LIZIZ;
            if (c073g3 != null) {
                defaultSettings.setTextureLayout(c073g3.b);
            }
            playEntity2.setPlaySettings(defaultSettings);
            playEntity2.setTag(this.LIZJ);
            playEntity2.setSubTag(this.LIZLLL);
            SimpleMediaView simpleMediaView7 = this.LIZ;
            if (simpleMediaView7 != null) {
                simpleMediaView7.setPlayEntity(playEntity2);
            }
        }
        SimpleMediaView simpleMediaView8 = this.LIZ;
        if (simpleMediaView8 != null) {
            simpleMediaView8.setVideoEngineFactory(new IVideoEngineFactory() { // from class: X.074c
                @Override // com.ss.android.videoshop.api.IVideoEngineFactory
                public final TTVideoEngine newVideoEngine(Context context, int i, PlayEntity playEntity3, IVideoContext iVideoContext) {
                    TTVideoEngine tTVideoEngine = new TTVideoEngine(context, i);
                    tTVideoEngine.setIntOption(17, 1);
                    tTVideoEngine.setIntOption(BalanceExecutionNormalLow.ID, 1);
                    tTVideoEngine.setIntOption(198, 1);
                    tTVideoEngine.setIntOption(7, 1);
                    tTVideoEngine.setIntOption(5, 3);
                    this.LIZ.getClass();
                    tTVideoEngine.setVideoEngineInfoListener(null);
                    this.LIZ.LJII.invoke(tTVideoEngine);
                    return tTVideoEngine;
                }
            });
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = new C073G();
        }
        if (this.LJ == null) {
            VSApplicationScope scope = VSScopeUtil.INSTANCE.getScope();
            ScopeManager.LIZ.getClass();
            InterfaceC1758906nw interfaceC1758906nw = (InterfaceC1758906nw) ScopeManager.LJFF(scope, InterfaceC1758906nw.class);
            if (interfaceC1758906nw != null && (listLIZ = interfaceC1758906nw.LIZ(videoInfo)) != null) {
                this.LJ = listLIZ;
            }
        }
        C073G c073g4 = this.LIZIZ;
        if (c073g4 == null || c073g4.a == null) {
            VSApplicationScope scope2 = VSScopeUtil.INSTANCE.getScope();
            ScopeManager.LIZ.getClass();
            InterfaceC1758906nw interfaceC1758906nw2 = (InterfaceC1758906nw) ScopeManager.LJFF(scope2, InterfaceC1758906nw.class);
            if (interfaceC1758906nw2 != null && (resolutionLIZIZ = interfaceC1758906nw2.LIZIZ(videoInfo)) != null && (c073g = this.LIZIZ) != null) {
                c073g.a = resolutionLIZIZ;
            }
        }
        SimpleMediaView simpleMediaView9 = this.LIZ;
        if (simpleMediaView9 != null) {
            simpleMediaView9.setVideoPlayConfiger(this.LIZIZ);
        }
        SimpleMediaView simpleMediaView10 = this.LIZ;
        if (simpleMediaView10 != null) {
            simpleMediaView10.setReleaseEngineEnabled(true);
        }
        SimpleMediaView simpleMediaView11 = this.LIZ;
        if (simpleMediaView11 != null) {
            simpleMediaView11.setPlayUrlConstructor(new SimplePlayUrlConstructor());
        }
        SimpleMediaView simpleMediaView12 = this.LIZ;
        if (simpleMediaView12 != null) {
            simpleMediaView12.setAttachListener(null);
        }
        SimpleMediaView simpleMediaView13 = this.LIZ;
        if (simpleMediaView13 != null) {
            simpleMediaView13.setMute(this.LJI);
        }
        SimpleMediaView simpleMediaView14 = this.LIZ;
        if (simpleMediaView14 != null) {
            simpleMediaView14.setLoop(this.LJFF);
        }
        SimpleMediaView simpleMediaView15 = this.LIZ;
        if (simpleMediaView15 != null) {
            simpleMediaView15.play();
        }
        SimpleMediaView simpleMediaView16 = this.LIZ;
        if (simpleMediaView16 != null) {
            C073G c073g5 = this.LIZIZ;
            if (c073g5 != null) {
                z = c073g5.d;
            }
            simpleMediaView16.setZoomingEnabled(z);
        }
    }
}
