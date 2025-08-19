package X;

import android.graphics.Matrix;
import android.view.Surface;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.avframework.engine.IShortVideoPushManager;
import com.ss.avframework.engine.ShortVideoPushManager;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.IPreMixControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.RendererCommon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OvT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639200OvT implements InterfaceC1477200oR1 {
    public IShortVideoPushManager LIZIZ;
    public Surface LIZJ;
    public IInputVideoStream LIZLLL;
    public IPreMixControl LJ;
    public Integer LJFF;
    public final float[] LIZ = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(new Matrix());
    public C639220OvV LJI = new C639220OvV();

    public static boolean LJFF() {
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
        DataCenter value;
        Integer num;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        boolean z = false;
        if (roomContextLIZLLL != null && (interfaceC1162704ZyYl1 = roomContextLIZLLL.yl1()) != null && (value = interfaceC1162704ZyYl1.getValue()) != null && (num = (Integer) value.get("data_link_state", (String) 0)) != null && num.intValue() == 0) {
            z = true;
        }
        return !z;
    }

    @Override // X.InterfaceC1477200oR1
    public final void pause() {
        IInputVideoStream iInputVideoStream = this.LIZLLL;
        if (iInputVideoStream != null) {
            VideoMixer.VideoMixerDescription mixerDescription = iInputVideoStream.getMixerDescription();
            mixerDescription.setVisibility(false);
            iInputVideoStream.setMixerDescription(mixerDescription);
        }
        IPreMixControl iPreMixControl = this.LJ;
        if (iPreMixControl != null) {
            VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
            videoMixerDescription.setVisibility(false);
            Integer num = this.LJFF;
            if (num != null) {
                iPreMixControl.updatePreMixTrackDescription(num.intValue(), videoMixerDescription);
            }
        }
    }

    @Override // X.InterfaceC1477200oR1
    public final void resume() {
        IInputVideoStream iInputVideoStream = this.LIZLLL;
        if (iInputVideoStream != null) {
            VideoMixer.VideoMixerDescription mixerDescription = iInputVideoStream.getMixerDescription();
            mixerDescription.setVisibility(true);
            iInputVideoStream.setMixerDescription(mixerDescription);
        }
        IPreMixControl iPreMixControl = this.LJ;
        if (iPreMixControl != null) {
            C639220OvV c639220OvV = this.LJI;
            VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription(c639220OvV.LJIILJJIL, c639220OvV.LJIILL, c639220OvV.LJIIZILJ, c639220OvV.LJIILLIIL, 100, 1L);
            videoMixerDescription.setEnableAlphaMode(true);
            videoMixerDescription.setVisibility(true);
            Integer num = this.LJFF;
            if (num != null) {
                iPreMixControl.updatePreMixTrackDescription(num.intValue(), videoMixerDescription);
            }
        }
    }

    public final void LIZLLL() {
        IPreMixControl preMixControl;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        LiveCore liveCore;
        IInputVideoStream iInputVideoStream = this.LIZLLL;
        if (iInputVideoStream != null) {
            iInputVideoStream.stop();
        }
        if (this.LJ == null) {
            Integer numValueOf = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null && (value = liveStream.getValue()) != null && (liveCore = value.getLiveCore()) != null) {
                preMixControl = liveCore.getPreMixControl();
            } else {
                preMixControl = null;
            }
            this.LJ = preMixControl;
            if (preMixControl != null) {
                preMixControl.enablePreMixAlpha(true);
            }
            C639220OvV c639220OvV = this.LJI;
            VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription(c639220OvV.LJIILJJIL, c639220OvV.LJIILL, c639220OvV.LJIIZILJ, c639220OvV.LJIILLIIL, 100, 1L);
            videoMixerDescription.setEnableAlphaMode(true);
            IPreMixControl iPreMixControl = this.LJ;
            if (iPreMixControl != null) {
                numValueOf = Integer.valueOf(iPreMixControl.createPreMixTrack(videoMixerDescription));
            }
            this.LJFF = numValueOf;
        }
        IPreMixControl iPreMixControl2 = this.LJ;
        if (iPreMixControl2 != null) {
            iPreMixControl2.enablePreMix(true);
        }
    }

    public final void LJ() {
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        IPreMixControl iPreMixControl = this.LJ;
        if (iPreMixControl != null) {
            iPreMixControl.enablePreMix(false);
        }
        if (this.LIZLLL == null) {
            IInputVideoStream iInputVideoStreamCreateInputVideoStream = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null && (value = liveStream.getValue()) != null) {
                value.setPublishPlanarRender(false);
                LiveCore liveCore = value.getLiveCore();
                if (liveCore != null) {
                    String str = this.LJI.LIZJ;
                    if (str == null) {
                        str = "interact_plugin";
                    }
                    iInputVideoStreamCreateInputVideoStream = liveCore.createInputVideoStream(str);
                }
            }
            this.LIZLLL = iInputVideoStreamCreateInputVideoStream;
            C639220OvV c639220OvV = this.LJI;
            VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription(c639220OvV.LJIILJJIL, c639220OvV.LJIILL, c639220OvV.LJIIZILJ, c639220OvV.LJIILLIIL, 1, 1L);
            videoMixerDescription.setEnableAlphaMode(true);
            IInputVideoStream iInputVideoStream = this.LIZLLL;
            if (iInputVideoStream != null) {
                iInputVideoStream.setMixerDescription(videoMixerDescription);
            }
        }
        IInputVideoStream iInputVideoStream2 = this.LIZLLL;
        if (iInputVideoStream2 != null) {
            iInputVideoStream2.start();
        }
    }

    @Override // X.InterfaceC1477200oR1
    public final void LIZIZ(final C639220OvV castOptions) {
        Intrinsics.checkNotNullParameter(castOptions, "castOptions");
        this.LJI = castOptions;
        int i = castOptions.LJI;
        int i2 = castOptions.LJII;
        if (castOptions.LIZIZ) {
            LIZLLL();
        } else {
            LJ();
        }
        IShortVideoPushManager iShortVideoPushManagerCreateShortVideoPushManager = ShortVideoPushManager.createShortVideoPushManager(castOptions.LJIIIIZZ, i2, i, C639230OvW.LIZ.getValue().LIZJ(), new ShortVideoPushManager.IFrameAvailableListener() { // from class: X.0OvU
            @Override // com.ss.avframework.engine.ShortVideoPushManager.IFrameAvailableListener
            public final void onFrameAvailable(int i3, int i4, int i5, long j) {
                InterfaceC639290Ovc interfaceC639290Ovc = castOptions.LJIIIZ;
                if (interfaceC639290Ovc != null) {
                    interfaceC639290Ovc.onFrameAvailable(i3, i4, i5, j);
                }
                this.getClass();
                if (C639200OvT.LJFF()) {
                    this.LIZLLL();
                    C639200OvT c639200OvT = this;
                    Integer num = c639200OvT.LJFF;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        IPreMixControl iPreMixControl = c639200OvT.LJ;
                        if (iPreMixControl != null) {
                            iPreMixControl.pushVideoFrame(iIntValue, i3, false, i4, i5, 0, c639200OvT.LIZ, j);
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.LJ();
                IInputVideoStream iInputVideoStream = this.LIZLLL;
                if (iInputVideoStream == null) {
                    return;
                }
                iInputVideoStream.pushVideoFrame(i3, false, i4, i5, 0, null, j);
            }
        });
        Surface surface = iShortVideoPushManagerCreateShortVideoPushManager.getSurface();
        this.LIZJ = surface;
        iShortVideoPushManagerCreateShortVideoPushManager.activeSurface(surface, i2, i);
        InterfaceC639290Ovc interfaceC639290Ovc = castOptions.LJIIIZ;
        if (interfaceC639290Ovc != null) {
            interfaceC639290Ovc.setSurface(this.LIZJ);
        }
        this.LIZIZ = iShortVideoPushManagerCreateShortVideoPushManager;
    }

    @Override // X.InterfaceC1477200oR1
    public final void LIZJ(boolean z) {
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        if (this.LIZIZ != null) {
            ALogger.i("InteractPluginCastStream", "stop interact plugin cast");
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null && (value = liveStream.getValue()) != null) {
                value.setPublishPlanarRender(z);
            }
            IShortVideoPushManager iShortVideoPushManager = this.LIZIZ;
            if (iShortVideoPushManager != null) {
                iShortVideoPushManager.releaseSurface(this.LIZJ);
            }
            IShortVideoPushManager iShortVideoPushManager2 = this.LIZIZ;
            if (iShortVideoPushManager2 != null) {
                iShortVideoPushManager2.release();
            }
            IInputVideoStream iInputVideoStream = this.LIZLLL;
            if (iInputVideoStream != null) {
                iInputVideoStream.stop();
            }
            IInputVideoStream iInputVideoStream2 = this.LIZLLL;
            if (iInputVideoStream2 != null) {
                iInputVideoStream2.release();
            }
            Integer num = this.LJFF;
            if (num != null) {
                int iIntValue = num.intValue();
                IPreMixControl iPreMixControl = this.LJ;
                if (iPreMixControl != null) {
                    iPreMixControl.removePreMixTrack(iIntValue);
                }
            }
            IPreMixControl iPreMixControl2 = this.LJ;
            if (iPreMixControl2 != null) {
                iPreMixControl2.enablePreMix(false);
            }
            IPreMixControl iPreMixControl3 = this.LJ;
            if (iPreMixControl3 != null) {
                iPreMixControl3.enablePreMixAlpha(false);
            }
            this.LIZIZ = null;
            this.LJ = null;
            this.LJFF = null;
            this.LIZLLL = null;
        }
    }

    @Override // X.InterfaceC1477200oR1
    public final void LIZ(float f, float f2, float f3, float f4, int i, int i2) {
        VideoMixer.VideoMixerDescription mixerDescription;
        if (LJFF()) {
            VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription(f, f2, f3, f4, 100, 1L);
            videoMixerDescription.setEnableAlphaMode(true);
            Integer num = this.LJFF;
            if (num != null) {
                int iIntValue = num.intValue();
                IPreMixControl iPreMixControl = this.LJ;
                if (iPreMixControl != null) {
                    iPreMixControl.updatePreMixTrackDescription(iIntValue, videoMixerDescription);
                }
            }
        } else {
            IShortVideoPushManager iShortVideoPushManager = this.LIZIZ;
            if (iShortVideoPushManager != null) {
                iShortVideoPushManager.activeSurface(this.LIZJ, i, i2);
            }
            IShortVideoPushManager iShortVideoPushManager2 = this.LIZIZ;
            if (iShortVideoPushManager2 != null) {
                iShortVideoPushManager2.updateOutputSize(i, i2);
            }
            IInputVideoStream iInputVideoStream = this.LIZLLL;
            if (iInputVideoStream != null) {
                mixerDescription = iInputVideoStream.getMixerDescription();
                if (mixerDescription != null) {
                    mixerDescription.left = f;
                    mixerDescription.right = f3;
                    mixerDescription.top = f2;
                    mixerDescription.bottom = f4;
                }
            } else {
                mixerDescription = null;
            }
            IInputVideoStream iInputVideoStream2 = this.LIZLLL;
            if (iInputVideoStream2 != null) {
                iInputVideoStream2.setMixerDescription(mixerDescription);
            }
        }
        C639220OvV c639220OvV = this.LJI;
        c639220OvV.LJIILJJIL = f;
        c639220OvV.LJIIZILJ = f3;
        c639220OvV.LJIILL = f2;
        c639220OvV.LJIILLIIL = f4;
    }
}
