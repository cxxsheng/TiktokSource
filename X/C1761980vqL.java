package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.VETrackParams;
import com.ss.android.ttve.nativePort.TEVideoUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.vesdk.TERecorder;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VEVolumeParam;
import com.ss.android.vesdk.filterparam.VEVideoEffectStreamFilterParam;
import com.ss.android.vesdk.model.VEPrePlayParams;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Stack;

/* renamed from: X.0vqL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1761980vqL implements InterfaceC1762730vrY, InterfaceC1763150vsE, InterfaceC699400ROt {
    public final TERecorder LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public long LJIIIIZZ;
    public C0RPL LJIIJ;
    public int LJ = -1;
    public int LJFF = -1;
    public int LJI = -1;
    public final Stack<Long> LJIIIZ = new Stack<>();
    public boolean LJII = false;

    @Override // X.InterfaceC1763140vsD
    public final void LIZIZ(boolean z) {
    }

    @Override // X.InterfaceC1763140vsD
    public final void LIZJ(int i, String str) {
    }

    @Override // X.InterfaceC1762730vrY
    public final void onCreate() {
        this.LIZ.addRecorderStateListener(this);
        LJIILJJIL();
    }

    @Override // X.InterfaceC1762730vrY
    public final synchronized void LJ() {
        C1765120vvP.LJI("TEVideoBGProxy", "tryRestore");
        this.LJII = false;
        if (this.LJ >= 0) {
            VEVolumeParam vEVolumeParam = new VEVolumeParam();
            vEVolumeParam.a = this.LJ;
            vEVolumeParam.b = 1.0f;
            this.LIZ.setVolume(vEVolumeParam);
        }
        start();
    }

    @Override // X.InterfaceC1762730vrY
    public final synchronized void LJFF() {
        long jLongValue;
        Long lPeek;
        try {
            this.LJIIIZ.pop();
            lPeek = this.LJIIIZ.peek();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.pro15.TEVideoBGProxy", "deleteLastFrag", "java/lang/Exception", ProfileManager.VERSION);
            C1765120vvP.LJI("TEVideoBGProxy", "Seek to 0");
        }
        if (lPeek == null) {
            jLongValue = 0;
        } else {
            jLongValue = lPeek.longValue();
        }
        LJIIL(jLongValue);
    }

    public final void LJIIJ() {
        int i = this.LJ;
        if (i >= 0) {
            this.LIZ.pausePlayTrack(i, 1);
            this.LIZ.LJIIZILJ(1, this.LJ, true);
            this.LJ = -1;
        }
        int i2 = this.LJFF;
        if (i2 >= 0) {
            this.LIZ.pausePlayTrack(i2, 0);
            this.LIZ.LJIIZILJ(0, this.LJFF, true);
            this.LJFF = -1;
            this.LJI = -1;
        }
    }

    public final void LJIILL() {
        C1759790vmo c1759790vmo = new C1759790vmo();
        c1759790vmo.LIZ("camera_path");
        c1759790vmo.LIZLLL();
        c1759790vmo.LJ();
        c1759790vmo.LJFF(UserPublishActiveness.INVALID_VALUE);
        c1759790vmo.LIZIZ();
        c1759790vmo.LIZJ(UserPublishActiveness.INVALID_VALUE);
        VETrackParams vETrackParams = c1759790vmo.LIZ;
        vETrackParams.g = 0;
        vETrackParams.h = VETrackParams.TrackPriority.HOST;
        this.LIZ.LJIJJ(0, 0, vETrackParams, true);
    }

    @Override // X.InterfaceC1762730vrY
    public final synchronized void onDestroy() {
        if (VEConfigCenter.getInstance().getValue("ve_enable_titan_video_decode_opt", false).booleanValue()) {
            this.LIZ.stopPrePlay(null);
        }
        LJIIJ();
        this.LIZ.removeRecorderStateListener(this);
    }

    @Override // X.InterfaceC699400ROt
    public final synchronized void pause() {
        C1765120vvP.LJI("TEVideoBGProxy", "pause");
        if (VEConfigCenter.getInstance().getValue("ve_enable_titan_video_decode_opt", false).booleanValue()) {
            this.LIZ.stopPrePlay(null);
        }
        int i = this.LJ;
        if (i >= 0) {
            this.LIZ.pausePlayTrack(i, 1);
        } else {
            int i2 = this.LJFF;
            if (i2 >= 0) {
                this.LIZ.pausePlayTrack(i2, 0);
            }
        }
    }

    @Override // X.InterfaceC699400ROt
    public final synchronized void start() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start, aTrack=");
        sb.append(this.LJ);
        sb.append(", vTrack=");
        sb.append(this.LJFF);
        C1765120vvP.LJI("TEVideoBGProxy", StringBuilderCache.release(sb));
        int i = this.LJ;
        if (i >= 0) {
            this.LIZ.startPlayTrack(i, 1, true);
        } else {
            int i2 = this.LJFF;
            if (i2 >= 0) {
                this.LIZ.startPlayTrack(i2, 0, true);
            }
        }
    }

    @Override // X.InterfaceC1762730vrY
    public final synchronized void stopRecord() {
        pause();
        if (this.LJIIIZ.isEmpty()) {
            this.LJIIIZ.push(0L);
        }
        this.LJIIIZ.push(Long.valueOf(this.LIZ.getEndFrameTime() - this.LJIIIIZZ));
    }

    public final synchronized void LJIILJJIL() {
        LJII(this.LIZLLL);
        LJIIIIZZ(this.LIZJ);
        LJIILL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setup v(");
        sb.append(this.LJFF);
        sb.append("), a(");
        sb.append(this.LJ);
        sb.append(")");
        C1765120vvP.LJI("TEVideoBGProxy", StringBuilderCache.release(sb));
        int iAlignTo = this.LIZ.alignTo(this.LJFF, 0, this.LJ, 1);
        start();
        int[] iArr = new int[12];
        if (VEConfigCenter.getInstance().getValue("ve_enable_titan_video_decode_opt", false).booleanValue() && TEVideoUtils.getVideoFileInfo(this.LIZJ, iArr) != null) {
            this.LIZ.startPrePlay(new VEPrePlayParams(iArr[3], true));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("alignTo ret: ");
        sb2.append(iAlignTo);
        sb2.append(", duration: ");
        sb2.append(iArr[3]);
        C1765120vvP.LJI("TEVideoBGProxy", StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC699400ROt
    public final synchronized void LJI(C697420RHd c697420RHd) {
        this.LJIIJ = c697420RHd;
        C1765120vvP.LJI("TEVideoBGProxy", "setVEOnVideoEOFListener");
    }

    @Override // X.InterfaceC699400ROt
    public final synchronized void LIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableEffCtrl ");
        sb.append(z);
        C1765120vvP.LJI("TEVideoBGProxy", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1762730vrY
    public final synchronized void LIZLLL(float f) {
        if (!this.LJII) {
            this.LJII = true;
            LJIIL(0L);
        }
        start();
        this.LJIIIIZZ = this.LIZ.getEndFrameTime();
    }

    public final synchronized void LJIIJJI(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeRecordBGM ");
        sb.append(i);
        C1765120vvP.LJI("TEVideoBGProxy", StringBuilderCache.release(sb));
    }

    public final synchronized void LJIILLIIL(float f) {
        int i = this.LJ;
        if (i >= 0) {
            this.LIZ.setTrackSpeed(i, 1, 1.0f / f);
        }
        int i2 = this.LJFF;
        if (i2 >= 0) {
            this.LIZ.setTrackSpeed(i2, 0, 1.0f / f);
        }
    }

    public final void LJII(String str) {
        C1759790vmo c1759790vmo = new C1759790vmo();
        c1759790vmo.LIZ(str);
        c1759790vmo.LIZLLL();
        c1759790vmo.LJ();
        c1759790vmo.LJFF(-1);
        VETrackParams.TrackPriority trackPriority = VETrackParams.TrackPriority.External;
        VETrackParams vETrackParams = c1759790vmo.LIZ;
        vETrackParams.h = trackPriority;
        int iLIZLLL = this.LIZ.LIZLLL(1, vETrackParams, true);
        this.LJ = iLIZLLL;
        this.LIZ.seekTrack(iLIZLLL, 1, 0L);
    }

    public final synchronized void LJIIL(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seek ");
        sb.append(j);
        C1765120vvP.LJI("TEVideoBGProxy", StringBuilderCache.release(sb));
        int i = this.LJ;
        if (i >= 0) {
            this.LIZ.seekTrack(i, 1, j);
        } else {
            int i2 = this.LJFF;
            if (i2 >= 0) {
                this.LIZ.seekTrack(i2, 0, j);
            }
        }
    }

    public final void LJIIIIZZ(String str) {
        C1759790vmo c1759790vmo = new C1759790vmo();
        c1759790vmo.LIZ(str);
        c1759790vmo.LIZLLL();
        c1759790vmo.LJ();
        c1759790vmo.LJFF(-1);
        VETrackParams vETrackParams = c1759790vmo.LIZ;
        vETrackParams.g = 1;
        vETrackParams.h = VETrackParams.TrackPriority.External;
        int iLIZLLL = this.LIZ.LIZLLL(0, vETrackParams, true);
        this.LJFF = iLIZLLL;
        this.LIZ.seekTrack(iLIZLLL, 0, 0L);
        int i = this.LJFF;
        VEVideoEffectStreamFilterParam vEVideoEffectStreamFilterParam = new VEVideoEffectStreamFilterParam();
        vEVideoEffectStreamFilterParam.a = 6;
        vEVideoEffectStreamFilterParam.b = this.LIZIZ;
        int i2 = this.LJI;
        if (i2 >= 0) {
            updateTrackFilterParam(i2, vEVideoEffectStreamFilterParam);
        } else {
            this.LJI = addTrackFilter(0, i, vEVideoEffectStreamFilterParam, -1, -1);
        }
    }

    public final synchronized void LJIILIIL(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRecordBGM , trackIndex=");
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(0);
        sb.append(", bgmPath=");
        sb.append(str);
        C1765120vvP.LJI("TEVideoBGProxy", StringBuilderCache.release(sb));
        if (VEConfigCenter.getInstance().getValue("ve_enable_titan_video_decode_opt", false).booleanValue()) {
            this.LIZ.stopPrePlay(null);
        }
        if (i < 0) {
            if (this.LJ < 0) {
                LJII(this.LIZLLL);
                this.LIZ.alignTo(this.LJFF, 0, this.LJ, 1);
            }
        } else {
            int i2 = this.LJ;
            if (i2 >= 0) {
                this.LIZ.pausePlayTrack(i2, 1);
                this.LIZ.LJIIZILJ(1, this.LJ, true);
                this.LJ = -1;
                if (VEConfigCenter.getInstance().getValue("ve_enable_titan_multitrack_decode", false).booleanValue()) {
                    TERecorder tERecorder = this.LIZ;
                    tERecorder.LIZIZ.LJJJI("SeparateVideoTrack", this.LJFF);
                } else {
                    this.LIZ.alignTo(this.LJFF, 0, 1, 0);
                }
            }
        }
    }

    public final synchronized void LJIIIZ(String str, String str2, String str3) {
        String str4;
        String str5;
        String str6 = this.LIZIZ;
        if ((str6 == str || (str6 != null && str6.equals(str))) && (((str4 = this.LIZJ) == str2 || (str4 != null && str4.equals(str2))) && ((str5 = this.LIZLLL) == str3 || (str5 != null && str5.equals(str3))))) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeVideo ");
        sb.append(str);
        sb.append(", vPath=");
        sb.append(str2);
        sb.append(", aPath=");
        sb.append(str3);
        C1765120vvP.LJI("TEVideoBGProxy", StringBuilderCache.release(sb));
        this.LJIIIZ.clear();
        this.LJII = false;
        LJIIJ();
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        if (str2 != null && str3 != null) {
            LJIILJJIL();
        }
    }

    @Override // X.InterfaceC1763150vsE
    public final void onInfo(int i, int i2, String str) throws NumberFormatException {
        boolean z;
        int i3;
        if (i == VEInfo.TE_INFO_MULTIPLE_TRACK_EOF) {
            if (Integer.MIN_VALUE == (i2 & Integer.MIN_VALUE)) {
                z = true;
            } else {
                z = false;
            }
            int i4 = i2 & UserPublishActiveness.INVALID_VALUE;
            try {
                i3 = Integer.parseInt(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.pro15.TEVideoBGProxy", "oi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                i3 = -1;
            }
            synchronized (this) {
                if (i3 >= 0) {
                    if (this.LJFF == i3 && z) {
                        C0RPL c0rpl = this.LJIIJ;
                        if (c0rpl != null) {
                            c0rpl.LIZ();
                        }
                        LJIIL(0L);
                        C1765120vvP.LJI("TEVideoBGProxy", "timeInMS=" + i4 + ", eof=" + z + ", videoIndex=" + i3);
                    }
                }
            }
        }
    }

    public C1761980vqL(TERecorder tERecorder, String str, String str2, String str3) {
        this.LIZ = tERecorder;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        VEConfigCenter.getInstance().updateValue("ve_titan_hw_dec_res_min_side", -1);
    }
}
