package com.bytedance.android.live.broadcastgame.xplay.singlecast;

import X.C04YG;
import X.C1467060oAf;
import X.C1621630sBy;
import X.C20893080i;
import X.C639220OvV;
import X.C639350Ovi;
import X.C639370Ovk;
import X.InterfaceC1477200oR1;
import X.InterfaceC1702406ep;
import X.InterfaceC639290Ovc;
import X.InterfaceC639360Ovj;
import X.InterfaceC639380Ovl;
import X.InterfaceC639450Ovs;
import Y.AActionS579S0100000_15;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.TEBundle;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS238S0300000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class XplaySingleCastStream implements InterfaceC1477200oR1 {
    public final InterfaceC639360Ovj LIZ;
    public final InterfaceC639380Ovl LIZIZ;
    public VideoMixer.VideoMixerDescription LIZJ;
    public final CompositeDisposable LIZLLL;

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
        LiveCore liveCore;
        String strName;
        ALogger.i("XplaySingleCastStream", "real stop cast");
        this.LIZLLL.clear();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null && (value = liveStream.getValue()) != null && (liveCore = value.getLiveCore()) != null) {
            VideoMixer.VideoMixerDescription videoMixerDescription = this.LIZJ;
            if (videoMixerDescription != null) {
                liveCore.getOriginInputVideoStream().setMixerDescription(videoMixerDescription);
                this.LIZJ = null;
            }
            this.LIZIZ.LIZ();
            if (!C20893080i.LIZ.getValue().booleanValue()) {
                IInputVideoStream originInputVideoStream = liveCore.getOriginInputVideoStream();
                if (originInputVideoStream == null || (strName = originInputVideoStream.name()) == null) {
                    strName = "";
                }
                liveCore.setOriginVideoTrack(strName);
            }
        }
    }

    @Override // X.InterfaceC1477200oR1
    public final void LIZIZ(C639220OvV castOptions) {
        InterfaceC639450Ovs value;
        VideoMixer.VideoMixerDescription videoMixerDescription;
        long j;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        Intrinsics.checkNotNullParameter(castOptions, "castOptions");
        LiveCore liveCore = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null) {
            value = liveStream.getValue();
        } else {
            value = null;
        }
        if (value != null) {
            LiveCore liveCore2 = value.getLiveCore();
            if (liveCore2 != null) {
                Boolean value2 = new SettingKey<Boolean>() { // from class: X.080u
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                liveCore2.setPublishPlanarRender(value2.booleanValue());
            }
            liveCore = value.getLiveCore();
        }
        if (liveCore == null) {
            XplayLog.LIZIZ("XplaySingleCastStream", "could not obtain liveCore instance");
            return;
        }
        IInputVideoStream originInputVideoStream = liveCore.getOriginInputVideoStream();
        if (this.LIZJ == null) {
            VideoMixer.VideoMixerDescription videoMixerDescription2 = new VideoMixer.VideoMixerDescription(0.0f, 0.0f, 1.0f, 1.0f, 0, 32L);
            VideoMixer.VideoMixerDescription videoMixerDescription3 = new VideoMixer.VideoMixerDescription();
            videoMixerDescription3.copy(videoMixerDescription2);
            this.LIZJ = videoMixerDescription3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("backup old mixer desc: ");
            sb.append(this.LIZJ);
            XplayLog.LIZ("XplaySingleCastStream", StringBuilderCache.release(sb));
        }
        this.LIZIZ.LIZJ();
        int i = castOptions.LJI;
        int i2 = castOptions.LJII;
        int height = originInputVideoStream.getHeight();
        int width = originInputVideoStream.getWidth();
        if (i != 0 && i2 != 0 && height != 0 && width != 0) {
            PublishSubject<Unit> publishSubject = C1467060oAf.LIZ;
            Boolean value3 = C639370Ovk.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            boolean zBooleanValue = value3.booleanValue();
            Intrinsics.checkNotNull(originInputVideoStream);
            LIZLLL(originInputVideoStream, castOptions);
            Integer value4 = new SettingKey<Integer>() { // from class: X.04TW
            }.getValue();
            String str = castOptions.LIZJ;
            IInputVideoStream iInputVideoStreamCreateInputVideoStream = value.getLiveCore().createInputVideoStream(str);
            if (iInputVideoStreamCreateInputVideoStream == null) {
                XplayLog.LIZIZ("XplaySingleCastStream", "failed to create game input video stream");
                return;
            }
            RxUtilKt.LIZIZ(Disposables.LIZ(new AActionS579S0100000_15(iInputVideoStreamCreateInputVideoStream, 2)), this.LIZLLL);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("create game input stream: ");
            sb2.append(iInputVideoStreamCreateInputVideoStream.name());
            XplayLog.LIZ("XplaySingleCastStream", StringBuilderCache.release(sb2));
            iInputVideoStreamCreateInputVideoStream.start();
            if (zBooleanValue) {
                if (C1467060oAf.LIZJ(castOptions.LIZJ)) {
                    j = 1;
                } else {
                    j = 32;
                }
                videoMixerDescription = new VideoMixer.VideoMixerDescription(0.0f, 0.0f, 1.0f, 1.0f, 1, j);
            } else {
                float screenHeight = (ScreenUtils.getScreenHeight() - i) / 2.0f;
                videoMixerDescription = new VideoMixer.VideoMixerDescription(0.0f, screenHeight / ScreenUtils.getScreenHeight(), 1.0f, (screenHeight + i) / ScreenUtils.getScreenHeight(), 1, 32L);
            }
            iInputVideoStreamCreateInputVideoStream.setMixerDescription(videoMixerDescription);
            XplayLog.LIZJ("XplaySingleCastStream", "set game input stream mixer desc: " + iInputVideoStreamCreateInputVideoStream.getMixerDescription());
            C20893080i c20893080i = C20893080i.LIZ;
            if (!c20893080i.getValue().booleanValue()) {
                value.getLiveCore().setOriginVideoTrack(str);
            }
            LiveCore liveCore3 = value.getLiveCore();
            TEBundle tEBundle = new TEBundle();
            if (!zBooleanValue) {
                int screenHeight2 = (int) ((ScreenUtils.getScreenHeight() / ScreenUtils.getScreenWidth()) * width);
                if (screenHeight2 % 2 != 0) {
                    screenHeight2++;
                }
                tEBundle.setInt("height", screenHeight2);
            }
            if (!c20893080i.getValue().booleanValue()) {
                Intrinsics.checkNotNull(value4);
                tEBundle.setInt("fps", value4.intValue());
            }
            liveCore3.updateSdkParams(tEBundle);
            InterfaceC639290Ovc interfaceC639290Ovc = castOptions.LJIIIZ;
            if (interfaceC639290Ovc != null) {
                interfaceC639290Ovc.LIZ(iInputVideoStreamCreateInputVideoStream);
            }
            if (castOptions.LIZ == 1) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119d15));
            }
            this.LIZ.LIZJ().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS238S0300000_15(this, originInputVideoStream, castOptions, 3), 47));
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
        sb3.append(height);
        sb3.append("  ");
        sb3.append(width);
        ALogger.i("XplaySingleCastStream", StringBuilderCache.release(sb3));
    }

    public XplaySingleCastStream(InterfaceC639360Ovj littleWindowService, InterfaceC639380Ovl xplayLittleWindowCastManager) {
        Intrinsics.checkNotNullParameter(littleWindowService, "littleWindowService");
        Intrinsics.checkNotNullParameter(xplayLittleWindowCastManager, "xplayLittleWindowCastManager");
        this.LIZ = littleWindowService;
        this.LIZIZ = xplayLittleWindowCastManager;
        this.LIZLLL = new CompositeDisposable();
    }

    public final void LIZLLL(IInputVideoStream iInputVideoStream, C639220OvV c639220OvV) {
        C639350Ovi c639350OviLIZIZ = this.LIZIZ.LIZIZ(c639220OvV.LJII, c639220OvV.LJI);
        iInputVideoStream.setMixerDescription(new VideoMixer.VideoMixerDescription(c639350OviLIZIZ.LIZ, c639350OviLIZIZ.LIZIZ, c639350OviLIZIZ.LIZJ, c639350OviLIZIZ.LIZLLL, c639350OviLIZIZ.LJ, c639350OviLIZIZ.LJFF));
    }
}
