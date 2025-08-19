package X;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.view.Surface;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.engine.IShortVideoPushManager;
import com.ss.avframework.engine.ShortVideoPushManager;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.TEBundle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0OvO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639150OvO implements InterfaceC1477200oR1 {
    public int LIZ;
    public VideoMixer.VideoMixerDescription LIZIZ;
    public IInputVideoStream LIZJ;
    public IShortVideoPushManager LIZLLL;
    public Surface LJ;
    public C627480OcZ LJFF;

    @Override // X.InterfaceC1477200oR1
    public final void LIZ(float f, float f2, float f3, float f4, int i, int i2) {
    }

    @Override // X.InterfaceC1477200oR1
    public final void pause() {
    }

    @Override // X.InterfaceC1477200oR1
    public final void resume() {
    }

    @Override // X.InterfaceC1477200oR1
    public final void LIZJ(boolean z) {
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        IInputVideoStream originInputVideoStream;
        if (this.LIZLLL != null) {
            ALogger.i("SingleCastStream", "real stop cast");
            IShortVideoPushManager iShortVideoPushManager = this.LIZLLL;
            if (iShortVideoPushManager != null) {
                iShortVideoPushManager.releaseSurface(this.LJ);
            }
            IShortVideoPushManager iShortVideoPushManager2 = this.LIZLLL;
            if (iShortVideoPushManager2 != null) {
                iShortVideoPushManager2.release();
            }
            IInputVideoStream iInputVideoStream = this.LIZJ;
            if (iInputVideoStream != null) {
                iInputVideoStream.stop();
            }
            IInputVideoStream iInputVideoStream2 = this.LIZJ;
            if (iInputVideoStream2 != null) {
                iInputVideoStream2.release();
            }
            C627480OcZ c627480OcZ = this.LJFF;
            if (c627480OcZ != null) {
                c627480OcZ.LJ.stop();
                c627480OcZ.LJ.release();
                c627480OcZ.LIZJ.release();
            }
            this.LJFF = null;
            this.LIZLLL = null;
            this.LIZJ = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null && (value = liveStream.getValue()) != null) {
                LiveCore liveCore = value.getLiveCore();
                if (liveCore != null && (originInputVideoStream = liveCore.getOriginInputVideoStream()) != null) {
                    originInputVideoStream.setMixerDescription(this.LIZIZ);
                }
                LiveCore liveCore2 = value.getLiveCore();
                if (liveCore2 != null) {
                    TEBundle tEBundle = new TEBundle();
                    tEBundle.setInt("height", this.LIZ);
                    liveCore2.updateSdkParams(tEBundle);
                }
                LiveCore liveCore3 = value.getLiveCore();
                if (liveCore3 != null) {
                    liveCore3.setOriginVideoTrack(value.getLiveCore().getOriginInputVideoStream().name());
                }
            }
        }
    }

    @Override // X.InterfaceC1477200oR1
    public final void LIZIZ(final C639220OvV castOptions) {
        final InterfaceC639450Ovs value;
        int height;
        int width;
        VideoMixer.VideoMixerDescription videoMixerDescription;
        VideoMixer.VideoMixerDescription mixerDescription;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        LiveCore liveCore;
        Intrinsics.checkNotNullParameter(castOptions, "castOptions");
        IInputVideoStream originInputVideoStream = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null) {
            value = liveStream.getValue();
            if (value != null && (liveCore = value.getLiveCore()) != null) {
                originInputVideoStream = liveCore.getOriginInputVideoStream();
            }
        } else {
            value = null;
        }
        int i = castOptions.LJI;
        int i2 = castOptions.LJII;
        if (originInputVideoStream != null) {
            height = originInputVideoStream.getHeight();
        } else {
            height = 0;
        }
        this.LIZ = height;
        if (originInputVideoStream != null) {
            width = originInputVideoStream.getWidth();
        } else {
            width = 0;
        }
        if (value != null && i != 0 && i2 != 0 && this.LIZ != 0 && width != 0) {
            float f = width;
            float f2 = i;
            int i3 = (int) ((f / i2) * f2);
            float screenHeight = (ScreenUtils.getScreenHeight() - i) / 2.0f;
            float screenHeight2 = screenHeight / ScreenUtils.getScreenHeight();
            float screenHeight3 = (screenHeight + f2) / ScreenUtils.getScreenHeight();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("castToAudience ");
            sb.append(width);
            sb.append(' ');
            sb.append(i3);
            sb.append(' ');
            sb.append(screenHeight2);
            ALogger.i("SingleCastStream", StringBuilderCache.release(sb));
            if (originInputVideoStream != null && (mixerDescription = originInputVideoStream.getMixerDescription()) != null) {
                videoMixerDescription = new VideoMixer.VideoMixerDescription();
                videoMixerDescription.copy(mixerDescription);
            } else {
                videoMixerDescription = new VideoMixer.VideoMixerDescription(0.0f, 0.0f, 1.0f, 1.0f, 0, 32L);
            }
            this.LIZIZ = videoMixerDescription;
            float fLIZIZ = C1621630sBy.LIZIZ(80.0f);
            float fLIZIZ2 = C1621630sBy.LIZIZ(80.0f);
            float fLIZIZ3 = C1621630sBy.LIZIZ(10.0f);
            float screenWidth = fLIZIZ3 / ScreenUtils.getScreenWidth();
            float screenWidth2 = (1.0f - (fLIZIZ / ScreenUtils.getScreenWidth())) - screenWidth;
            float f3 = 1.0f - screenWidth;
            float fLIZIZ4 = C1621630sBy.LIZIZ(70.0f) / ScreenUtils.getScreenHeight();
            float screenHeight4 = (1.0f - (fLIZIZ2 / ScreenUtils.getScreenHeight())) - fLIZIZ4;
            float f4 = 1.0f - fLIZIZ4;
            if (originInputVideoStream != null) {
                originInputVideoStream.setMixerDescription(new VideoMixer.VideoMixerDescription(screenWidth2, screenHeight4, f3, f4, 2, 32L));
            }
            IInputVideoStream iInputVideoStreamCreateInputVideoStream = value.getLiveCore().createInputVideoStream(castOptions.LIZJ);
            this.LIZJ = iInputVideoStreamCreateInputVideoStream;
            if (iInputVideoStreamCreateInputVideoStream != null) {
                iInputVideoStreamCreateInputVideoStream.start();
            }
            IInputVideoStream iInputVideoStream = this.LIZJ;
            if (iInputVideoStream != null) {
                iInputVideoStream.setMixerDescription(new VideoMixer.VideoMixerDescription(0.0f, screenHeight2, 1.0f, screenHeight3, 1, 32L));
            }
            value.getLiveCore().setOriginVideoTrack(castOptions.LIZJ);
            LiveCore liveCore2 = value.getLiveCore();
            TEBundle tEBundle = new TEBundle();
            tEBundle.setInt("height", (int) ((ScreenUtils.getScreenHeight() / ScreenUtils.getScreenWidth()) * f));
            tEBundle.setInt("fps", 30);
            liveCore2.updateSdkParams(tEBundle);
            final Ref.IntRef intRef = new Ref.IntRef();
            if (castOptions.LJIIJ != null) {
                LiveCore liveCore3 = value.getLiveCore();
                int i4 = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(castOptions.LIZJ);
                sb2.append("_background");
                StringBuilderCache.release(sb2);
                VideoMixer.VideoMixerDescription.FILL();
                final C627480OcZ c627480OcZ = new C627480OcZ(liveCore3, width, i4, VideoMixer.VideoMixerDescription.FILL());
                this.LJFF = c627480OcZ;
                final Bitmap bitmap = castOptions.LJIIJ;
                c627480OcZ.LIZJ.post(new Runnable() { // from class: X.0Ocb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GLES20.glBindTexture(3553, c627480OcZ.LIZLLL[0]);
                        GLUtils.texImage2D(3553, 0, bitmap, 0);
                        GLES20.glBindTexture(3553, 0);
                    }
                });
            }
            IShortVideoPushManager iShortVideoPushManagerCreateShortVideoPushManager = ShortVideoPushManager.createShortVideoPushManager(castOptions.LJIIIIZZ, width, i3, 30, new ShortVideoPushManager.IFrameAvailableListener() { // from class: X.0OvQ
                @Override // com.ss.avframework.engine.ShortVideoPushManager.IFrameAvailableListener
                public final void onFrameAvailable(int i5, int i6, int i7, long j) {
                    InterfaceC639290Ovc interfaceC639290Ovc = castOptions.LJIIIZ;
                    if (interfaceC639290Ovc != null) {
                        interfaceC639290Ovc.onFrameAvailable(i5, i6, i7, j);
                    }
                    IInputVideoStream iInputVideoStream2 = this.LIZJ;
                    if (iInputVideoStream2 != null) {
                        iInputVideoStream2.pushVideoFrame(i5, false, i6, i7, 0, null, j);
                    }
                    if (intRef.element != i6) {
                        LiveCore liveCore4 = value.getLiveCore();
                        TEBundle tEBundle2 = new TEBundle();
                        tEBundle2.setInt("fps", 30);
                        liveCore4.updateSdkParams(tEBundle2);
                    }
                    intRef.element = i6;
                }
            });
            Surface surface = iShortVideoPushManagerCreateShortVideoPushManager.getSurface();
            this.LJ = surface;
            iShortVideoPushManagerCreateShortVideoPushManager.activeSurface(surface, width, i3);
            InterfaceC639290Ovc interfaceC639290Ovc = castOptions.LJIIIZ;
            if (interfaceC639290Ovc != null) {
                interfaceC639290Ovc.setSurface(this.LJ);
            }
            C627480OcZ c627480OcZ2 = this.LJFF;
            if (c627480OcZ2 != null) {
                c627480OcZ2.LJ.pushVideoFrame(c627480OcZ2.LIZLLL[0], false, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, 0, null, System.currentTimeMillis() * 1000);
                new VideoMixer.VideoMixerTexture(c627480OcZ2.LIZ, c627480OcZ2.LIZIZ, 0, VideoMixer.TEXTURE_TYPE_2D, new int[]{c627480OcZ2.LIZLLL[0], 0, 0}, null, 0);
            }
            this.LIZLLL = iShortVideoPushManagerCreateShortVideoPushManager;
            InterfaceC639290Ovc interfaceC639290Ovc2 = castOptions.LJIIIZ;
            if (interfaceC639290Ovc2 != null) {
                IInputVideoStream iInputVideoStream2 = this.LIZJ;
                Intrinsics.checkNotNull(iInputVideoStream2);
                interfaceC639290Ovc2.LIZ(iInputVideoStream2);
            }
            if (castOptions.LIZ == 1) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119188));
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("castToAudience return ");
        sb3.append(value);
        sb3.append(' ');
        sb3.append(i);
        sb3.append(' ');
        sb3.append(i2);
        sb3.append(' ');
        sb3.append(this.LIZ);
        sb3.append("  ");
        sb3.append(width);
        ALogger.i("SingleCastStream", StringBuilderCache.release(sb3));
    }
}
