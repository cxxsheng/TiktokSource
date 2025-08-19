package com.bytedance.android.ad.sheo.behavior.video.p002default;

import X.C19898512ma;
import X.C21475018uH;
import X.InterfaceC21476218uT;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ad.sdk.api.video.AdVideoDisplayMode;
import com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener;
import com.bytedance.android.ad.sdk.api.video.IAdVideoView;
import com.bytedance.android.ad.sheo.behavior.video.ISHVideoStatusListener;
import com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior;
import com.bytedance.android.ad.sheo.model.SHVideoDisplayMode;
import com.bytedance.android.ad.sheo.model.SHVideoParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class SHDefaultVideoBehavior implements SHVideoBehavior<View> {
    public final Lazy videoAgent$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(20));

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SHVideoDisplayMode.values().length];
            try {
                iArr[SHVideoDisplayMode.AspectFit.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.sheo.beh.vi.default.SHDefaultVideoBehavior$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[SHVideoDisplayMode.AspectFill.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.ad.sheo.beh.vi.default.SHDefaultVideoBehavior$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[SHVideoDisplayMode.ScaleToFill.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.ad.sheo.beh.vi.default.SHDefaultVideoBehavior$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setAutoPlay(boolean z) {
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setLoop(boolean z) {
    }

    private final InterfaceC21476218uT getVideoAgent() {
        return (InterfaceC21476218uT) this.videoAgent$delegate.getValue();
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void pause() {
        IAdVideoView adVideoView;
        InterfaceC21476218uT videoAgent = getVideoAgent();
        if (videoAgent != null && (adVideoView = videoAgent.getAdVideoView()) != null) {
            adVideoView.pause();
        }
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void play() {
        IAdVideoView adVideoView;
        InterfaceC21476218uT videoAgent = getVideoAgent();
        if (videoAgent != null && (adVideoView = videoAgent.getAdVideoView()) != null) {
            adVideoView.play();
        }
    }

    @Override // com.bytedance.android.ad.sheo.behavior.SHBehavior
    public void release() {
        IAdVideoView adVideoView;
        InterfaceC21476218uT videoAgent = getVideoAgent();
        if (videoAgent != null && (adVideoView = videoAgent.getAdVideoView()) != null) {
            adVideoView.release();
        }
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void stop() {
        IAdVideoView adVideoView;
        InterfaceC21476218uT videoAgent = getVideoAgent();
        if (videoAgent != null && (adVideoView = videoAgent.getAdVideoView()) != null) {
            adVideoView.stop();
        }
    }

    @Override // com.bytedance.android.ad.sheo.behavior.SHBehavior
    public void onViewCreated(View view) {
        SHVideoBehavior.DefaultImpls.onViewCreated(this, view);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setAutoPrepare(boolean z) {
        SHVideoBehavior.DefaultImpls.setAutoPrepare(this, z);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setCacheSize(int i) {
        SHVideoBehavior.DefaultImpls.setCacheSize(this, i);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setInitTime(float f) {
        SHVideoBehavior.DefaultImpls.setInitTime(this, f);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setPreloadKey(String str) {
        SHVideoBehavior.DefaultImpls.setPreloadKey(this, str);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setSubTag(String str) {
        SHVideoBehavior.DefaultImpls.setSubTag(this, str);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setTag(String str) {
        SHVideoBehavior.DefaultImpls.setTag(this, str);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setMuted(boolean z) {
        IAdVideoView adVideoView;
        InterfaceC21476218uT videoAgent = getVideoAgent();
        if (videoAgent != null && (adVideoView = videoAgent.getAdVideoView()) != null) {
            adVideoView.mute(z);
        }
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void registerVideoStatusListeners(final ISHVideoStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC21476218uT videoAgent = getVideoAgent();
        if (videoAgent != null) {
            videoAgent.addListener(new IAdVideoStatusListener() { // from class: com.bytedance.android.ad.sheo.behavior.video.default.SHDefaultVideoBehavior.registerVideoStatusListeners.1
                @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
                public void onBufferEnd(int i) {
                }

                @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
                public void onBufferStart(int i, int i2, int i3) {
                }

                @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
                public void onLoadStart() {
                }

                @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
                public void onRelease() {
                }

                @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
                public void onComplete() {
                    listener.onEnded();
                }

                @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
                public void onLoadFinish() {
                    listener.onPrepared();
                }

                @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
                public void onPause() {
                    listener.onPause();
                }

                @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
                public void onPlay() {
                    listener.onPlay();
                }

                @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
                public void onFirstFrame(long j) {
                    listener.onFirstFrame();
                }

                @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
                public void onProgress(int i, int i2) {
                    listener.onSeek();
                    listener.onTimeUpdate(i, i2);
                }

                @Override // com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener
                public void onError(Integer num, String str) {
                    int iIntValue;
                    ISHVideoStatusListener iSHVideoStatusListener = listener;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (str == null) {
                        str = "";
                    }
                    iSHVideoStatusListener.onError(iIntValue, str);
                }
            });
        }
    }

    @Override // com.bytedance.android.ad.sheo.behavior.SHBehavior
    public View createView(Context context) {
        IAdVideoView adVideoView;
        View view;
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC21476218uT videoAgent = getVideoAgent();
        if (videoAgent != null) {
            videoAgent.LIZ(context, new C19898512ma(true, 4));
        }
        InterfaceC21476218uT videoAgent2 = getVideoAgent();
        if (videoAgent2 == null || (adVideoView = videoAgent2.getAdVideoView()) == null || (view = adVideoView.getView()) == null) {
            return new View(context);
        }
        return view;
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setVideoParams(SHVideoParams videoParams) {
        IAdVideoView adVideoView;
        Intrinsics.checkNotNullParameter(videoParams, "videoParams");
        InterfaceC21476218uT videoAgent = getVideoAgent();
        if (videoAgent != null && (adVideoView = videoAgent.getAdVideoView()) != null) {
            adVideoView.setEntity(new C21475018uH(videoParams.getVideoId(), null, videoParams.getTag(), videoParams.getSubTag(), videoParams.getAutoPlay(), videoParams.getMuted(), null, 0, 0, 902));
        }
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setDisplayMode(SHVideoDisplayMode displayMode) {
        IAdVideoView adVideoView;
        IAdVideoView adVideoView2;
        InterfaceC21476218uT videoAgent;
        IAdVideoView adVideoView3;
        Intrinsics.checkNotNullParameter(displayMode, "displayMode");
        int i = WhenMappings.$EnumSwitchMapping$0[displayMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (videoAgent = getVideoAgent()) != null && (adVideoView3 = videoAgent.getAdVideoView()) != null) {
                    adVideoView3.setDisplayMode(AdVideoDisplayMode.DEFAULT);
                    return;
                }
                return;
            }
            InterfaceC21476218uT videoAgent2 = getVideoAgent();
            if (videoAgent2 == null || (adVideoView2 = videoAgent2.getAdVideoView()) == null) {
                return;
            }
            adVideoView2.setDisplayMode(AdVideoDisplayMode.ASPECT_COVER);
            return;
        }
        InterfaceC21476218uT videoAgent3 = getVideoAgent();
        if (videoAgent3 == null || (adVideoView = videoAgent3.getAdVideoView()) == null) {
            return;
        }
        adVideoView.setDisplayMode(AdVideoDisplayMode.ASPECT_FILL_Y);
    }
}
