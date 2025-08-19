package com.bytedance.android.live.openplatform.impl.minigameanchor.cast;

import X.C1461850o2G;
import X.C1461910o2M;
import X.C1621630sBy;
import X.C268930AZc;
import X.C639220OvV;
import X.C639320Ovf;
import X.C639570Ow4;
import X.InterfaceC1162204Zt;
import X.InterfaceC1477200oR1;
import X.InterfaceC639290Ovc;
import X.InterfaceC639450Ovs;
import Y.AConsumerS102S0100000_15;
import android.graphics.Rect;
import android.view.Surface;
import com.bytedance.android.live.broadcastgame.api.xplay.LiveCoreUtilsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.engine.IShortVideoPushManager;
import com.ss.avframework.engine.ShortVideoPushManager;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.TEBundle;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes8.dex */
public final class MiniGameSingleCastStream implements InterfaceC1477200oR1 {
    public int LIZIZ;
    public int LIZJ;
    public VideoMixer.VideoMixerDescription LIZLLL;
    public C639320Ovf LJ;
    public VideoMixer.VideoMixerDescription LJI;
    public IInputVideoStream LJII;
    public IShortVideoPushManager LJIIIIZZ;
    public Surface LJIIIZ;
    public InterfaceC639450Ovs LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public final /* synthetic */ C639570Ow4 LIZ = new C639570Ow4();
    public int LJFF = -1;

    public static void LIZLLL(LiveCore liveCore, int i) {
        if (HeliosOptimize.shouldSkip(9200021, liveCore)) {
            liveCore.switchVideoCapture(i);
            return;
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(9200021, liveCore, objArr)) {
            liveCore.switchVideoCapture(i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
        extraInfo.setHashTokenValue(2010883736);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200021, "com/ss/avframework/livestreamv2/core/LiveCore", "switchVideoCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.switchVideoCapture(i);
    }

    @Override // X.InterfaceC1477200oR1
    public final void LIZ(float f, float f2, float f3, float f4, int i, int i2) {
    }

    @Override // X.InterfaceC1477200oR1
    public final void pause() {
    }

    @Override // X.InterfaceC1477200oR1
    public final void resume() {
    }

    public final void LJ(boolean z) {
        LiveCore liveCore;
        IInputVideoStream originInputVideoStream;
        InterfaceC639450Ovs interfaceC639450Ovs = this.LJIIJ;
        if (interfaceC639450Ovs != null && (liveCore = interfaceC639450Ovs.getLiveCore()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setRadioMode ");
            sb.append(z);
            sb.append(", old video device=");
            sb.append(this.LJFF);
            C268930AZc.LIZJ("MiniGameSingleCastStream", StringBuilderCache.release(sb));
            if (z) {
                if (this.LJFF == -1) {
                    this.LJFF = liveCore.getVideoCaptureDevice();
                }
                LIZLLL(liveCore, 5);
                IInputVideoStream originInputVideoStream2 = liveCore.getOriginInputVideoStream();
                if (originInputVideoStream2 != null) {
                    VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
                    videoMixerDescription.flags = 8L;
                    originInputVideoStream2.setMixerDescription(videoMixerDescription);
                    return;
                }
                return;
            }
            int i = this.LJFF;
            if (i == -1) {
                return;
            }
            LIZLLL(liveCore, i);
            if (this.LJI != null && (originInputVideoStream = liveCore.getOriginInputVideoStream()) != null) {
                originInputVideoStream.setMixerDescription(this.LJI);
            }
            this.LJFF = -1;
        }
    }

    @Override // X.InterfaceC1477200oR1
    public final void LIZJ(boolean z) {
        LiveCore liveCore;
        LiveCore liveCore2;
        IInputVideoStream originInputVideoStream;
        LiveCore liveCore3;
        LiveCore liveCore4;
        IInputVideoStream originInputVideoStream2;
        this.LIZ.LIZIZ();
        if (this.LJIIIIZZ != null) {
            ALogger.i("MiniGameSingleCastStream", "real stop cast");
            IShortVideoPushManager iShortVideoPushManager = this.LJIIIIZZ;
            if (iShortVideoPushManager != null) {
                iShortVideoPushManager.releaseSurface(this.LJIIIZ);
            }
            IShortVideoPushManager iShortVideoPushManager2 = this.LJIIIIZZ;
            if (iShortVideoPushManager2 != null) {
                iShortVideoPushManager2.release();
            }
            IInputVideoStream iInputVideoStream = this.LJII;
            if (iInputVideoStream != null) {
                iInputVideoStream.stop();
            }
            IInputVideoStream iInputVideoStream2 = this.LJII;
            if (iInputVideoStream2 != null) {
                iInputVideoStream2.release();
            }
            String strName = null;
            this.LJIIIIZZ = null;
            this.LJII = null;
            VideoMixer.VideoMixerDescription videoMixerDescription = this.LIZLLL;
            if (videoMixerDescription != null) {
                InterfaceC639450Ovs interfaceC639450Ovs = this.LJIIJ;
                if (interfaceC639450Ovs != null && (liveCore4 = interfaceC639450Ovs.getLiveCore()) != null && (originInputVideoStream2 = liveCore4.getOriginInputVideoStream()) != null) {
                    originInputVideoStream2.setMixerDescription(videoMixerDescription);
                }
                this.LIZLLL = null;
            }
            C639320Ovf c639320Ovf = this.LJ;
            if (c639320Ovf != null) {
                InterfaceC639450Ovs interfaceC639450Ovs2 = this.LJIIJ;
                if (interfaceC639450Ovs2 != null && (liveCore3 = interfaceC639450Ovs2.getLiveCore()) != null) {
                    LiveCoreUtilsKt.LIZIZ(liveCore3, c639320Ovf);
                }
                this.LJ = null;
            }
            InterfaceC639450Ovs interfaceC639450Ovs3 = this.LJIIJ;
            if (interfaceC639450Ovs3 != null && (liveCore = interfaceC639450Ovs3.getLiveCore()) != null) {
                InterfaceC639450Ovs interfaceC639450Ovs4 = this.LJIIJ;
                if (interfaceC639450Ovs4 != null && (liveCore2 = interfaceC639450Ovs4.getLiveCore()) != null && (originInputVideoStream = liveCore2.getOriginInputVideoStream()) != null) {
                    strName = originInputVideoStream.name();
                }
                liveCore.setOriginVideoTrack(strName);
            }
        }
    }

    public final void LJFF(Rect rect) {
        boolean z;
        int iLIZIZ;
        int iLIZIZ2;
        LiveCore liveCore;
        IInputVideoStream originInputVideoStream;
        int i = rect.left;
        int i2 = rect.top;
        Integer numValueOf = Integer.valueOf(rect.width());
        if (numValueOf.intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iLIZIZ = numValueOf.intValue();
        } else {
            iLIZIZ = (int) C1621630sBy.LIZIZ(80.0f);
        }
        Integer numValueOf2 = Integer.valueOf(rect.height());
        if (numValueOf2.intValue() > 0) {
            iLIZIZ2 = numValueOf2.intValue();
        } else {
            iLIZIZ2 = (int) C1621630sBy.LIZIZ(80.0f);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("compute camera mixer desc: sw=");
        sb.append(this.LJIIL);
        sb.append(", sh=");
        sb.append(this.LJIIJJI);
        sb.append(", x=");
        sb.append(i);
        sb.append(", y=");
        sb.append(i2);
        sb.append(", w=");
        sb.append(iLIZIZ);
        sb.append(", h=");
        sb.append(iLIZIZ2);
        C268930AZc.LIZ("MiniGameSingleCastStream", StringBuilderCache.release(sb));
        float f = this.LJIIL;
        float f2 = this.LJIIJJI;
        this.LJI = new VideoMixer.VideoMixerDescription(i / f, i2 / f2, (iLIZIZ + i) / f, (iLIZIZ2 + i2) / f2, 2, 32L);
        InterfaceC639450Ovs interfaceC639450Ovs = this.LJIIJ;
        if (interfaceC639450Ovs != null && (liveCore = interfaceC639450Ovs.getLiveCore()) != null && (originInputVideoStream = liveCore.getOriginInputVideoStream()) != null) {
            originInputVideoStream.setMixerDescription(this.LJI);
        }
    }

    @Override // X.InterfaceC1477200oR1
    public final void LIZIZ(final C639220OvV castOptions) {
        IInputVideoStream originInputVideoStream;
        int height;
        VideoMixer.VideoMixerDescription videoMixerDescription;
        InterfaceC1162204Zt<Rect> interfaceC1162204ZtZk1;
        Observable<Rect> observableOnValueChanged;
        Disposable disposableSubscribe;
        LiveCore liveCore;
        LiveCore liveCore2;
        LiveCore liveCore3;
        InterfaceC1162204Zt<Rect> interfaceC1162204ZtZk12;
        Rect value;
        LiveCore liveCore4;
        VideoMixer.VideoMixerDescription mixerDescription;
        LiveCore liveCore5;
        Intrinsics.checkNotNullParameter(castOptions, "castOptions");
        InterfaceC639450Ovs pushLiveStream = ((IPushStreamService) ServiceManager.LJIIJ(IPushStreamService.class)).getPushLiveStream();
        this.LJIIJ = pushLiveStream;
        IInputVideoStream iInputVideoStreamCreateInputVideoStream = null;
        if (pushLiveStream != null && (liveCore5 = pushLiveStream.getLiveCore()) != null) {
            originInputVideoStream = liveCore5.getOriginInputVideoStream();
        } else {
            originInputVideoStream = null;
        }
        this.LJIIJJI = castOptions.LJI;
        this.LJIIL = castOptions.LJII;
        int width = 0;
        if (originInputVideoStream != null) {
            height = originInputVideoStream.getHeight();
        } else {
            height = 0;
        }
        this.LIZJ = height;
        if (originInputVideoStream != null) {
            width = originInputVideoStream.getWidth();
        }
        this.LIZIZ = width;
        InterfaceC639450Ovs interfaceC639450Ovs = this.LJIIJ;
        if (interfaceC639450Ovs != null) {
            Intrinsics.checkNotNull(interfaceC639450Ovs);
            if (interfaceC639450Ovs.getLiveCore() != null && this.LJIIJJI != 0 && this.LJIIL != 0 && this.LIZJ != 0 && this.LIZIZ != 0) {
                if (originInputVideoStream != null && (mixerDescription = originInputVideoStream.getMixerDescription()) != null) {
                    videoMixerDescription = new VideoMixer.VideoMixerDescription();
                    videoMixerDescription.copy(mixerDescription);
                } else {
                    videoMixerDescription = new VideoMixer.VideoMixerDescription(0.0f, 0.0f, 1.0f, 1.0f, 0, 32L);
                }
                this.LIZLLL = videoMixerDescription;
                if (this.LJ == null) {
                    C639320Ovf c639320Ovf = new C639320Ovf();
                    InterfaceC639450Ovs interfaceC639450Ovs2 = this.LJIIJ;
                    if (interfaceC639450Ovs2 != null && (liveCore4 = interfaceC639450Ovs2.getLiveCore()) != null) {
                        LiveCoreUtilsKt.LIZ(liveCore4, c639320Ovf);
                    }
                    this.LJ = c639320Ovf;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("backup old push params: ");
                    sb.append(this.LJ);
                    ALogger.d("MiniGameSingleCastStream", StringBuilderCache.release(sb));
                }
                C1461850o2G.o.getClass();
                C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                if (c1461850o2GLIZ != null && (interfaceC1162204ZtZk12 = c1461850o2GLIZ.Zk1()) != null && (value = interfaceC1162204ZtZk12.getValue()) != null) {
                    LJFF(value);
                }
                InterfaceC639450Ovs interfaceC639450Ovs3 = this.LJIIJ;
                if (interfaceC639450Ovs3 != null && (liveCore3 = interfaceC639450Ovs3.getLiveCore()) != null) {
                    iInputVideoStreamCreateInputVideoStream = liveCore3.createInputVideoStream(castOptions.LIZJ);
                }
                this.LJII = iInputVideoStreamCreateInputVideoStream;
                if (iInputVideoStreamCreateInputVideoStream != null) {
                    iInputVideoStreamCreateInputVideoStream.start();
                }
                IInputVideoStream iInputVideoStream = this.LJII;
                if (iInputVideoStream != null) {
                    iInputVideoStream.setMixerDescription(new VideoMixer.VideoMixerDescription(0.0f, 0.0f, 1.0f, 1.0f, 1, 32L));
                }
                InterfaceC639450Ovs interfaceC639450Ovs4 = this.LJIIJ;
                if (interfaceC639450Ovs4 != null && (liveCore2 = interfaceC639450Ovs4.getLiveCore()) != null) {
                    liveCore2.setOriginVideoTrack(castOptions.LIZJ);
                }
                InterfaceC639450Ovs interfaceC639450Ovs5 = this.LJIIJ;
                if (interfaceC639450Ovs5 != null && (liveCore = interfaceC639450Ovs5.getLiveCore()) != null) {
                    TEBundle tEBundle = new TEBundle();
                    tEBundle.setInt("width", this.LJIIL);
                    tEBundle.setInt("height", this.LJIIJJI);
                    tEBundle.setInt("fps", 30);
                    liveCore.updateSdkParams(tEBundle);
                }
                final Ref.IntRef intRef = new Ref.IntRef();
                IShortVideoPushManager iShortVideoPushManagerCreateShortVideoPushManager = ShortVideoPushManager.createShortVideoPushManager(castOptions.LJIIIIZZ, this.LJIIL, this.LJIIJJI, 30, new ShortVideoPushManager.IFrameAvailableListener() { // from class: X.0Ova
                    @Override // com.ss.avframework.engine.ShortVideoPushManager.IFrameAvailableListener
                    public final void onFrameAvailable(int i, int i2, int i3, long j) {
                        InterfaceC639450Ovs interfaceC639450Ovs6;
                        LiveCore liveCore6;
                        InterfaceC639290Ovc interfaceC639290Ovc = castOptions.LJIIIZ;
                        if (interfaceC639290Ovc != null) {
                            interfaceC639290Ovc.onFrameAvailable(i, i2, i3, j);
                        }
                        IInputVideoStream iInputVideoStream2 = this.LJII;
                        if (iInputVideoStream2 != null) {
                            iInputVideoStream2.pushVideoFrame(i, false, i2, i3, 0, null, j);
                        }
                        if (intRef.element != i2 && (interfaceC639450Ovs6 = this.LJIIJ) != null && (liveCore6 = interfaceC639450Ovs6.getLiveCore()) != null) {
                            TEBundle tEBundle2 = new TEBundle();
                            tEBundle2.setInt("fps", 30);
                            liveCore6.updateSdkParams(tEBundle2);
                        }
                        intRef.element = i2;
                    }
                });
                Surface surface = iShortVideoPushManagerCreateShortVideoPushManager.getSurface();
                this.LJIIIZ = surface;
                iShortVideoPushManagerCreateShortVideoPushManager.activeSurface(surface, this.LJIIL, this.LJIIJJI);
                InterfaceC639290Ovc interfaceC639290Ovc = castOptions.LJIIIZ;
                if (interfaceC639290Ovc != null) {
                    interfaceC639290Ovc.setSurface(this.LJIIIZ);
                }
                this.LJIIIIZZ = iShortVideoPushManagerCreateShortVideoPushManager;
                InterfaceC639290Ovc interfaceC639290Ovc2 = castOptions.LJIIIZ;
                if (interfaceC639290Ovc2 != null) {
                    IInputVideoStream iInputVideoStream2 = this.LJII;
                    Intrinsics.checkNotNull(iInputVideoStream2);
                    interfaceC639290Ovc2.LIZ(iInputVideoStream2);
                }
                C1461850o2G c1461850o2GLIZ2 = C1461910o2M.LIZ();
                if (c1461850o2GLIZ2 != null && (interfaceC1162204ZtZk1 = c1461850o2GLIZ2.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 307), 133))) != null) {
                    this.LIZ.LIZ(disposableSubscribe);
                    return;
                }
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("castToAudience return ");
        sb2.append(this.LJIIJ);
        sb2.append(' ');
        sb2.append(this.LJIIJJI);
        sb2.append(' ');
        sb2.append(this.LJIIL);
        sb2.append(' ');
        sb2.append(this.LIZJ);
        sb2.append("  ");
        sb2.append(this.LIZIZ);
        ALogger.i("MiniGameSingleCastStream", StringBuilderCache.release(sb2));
    }
}
