package X;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ttve.model.VETrackParams;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.vesdk.TERecorder;
import com.ss.android.vesdk.VEDuetLayout;
import com.ss.android.vesdk.VEDuetSettings;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.filterparam.VEVideoTransformFilterParam;
import java.util.ArrayList;

/* renamed from: X.0vqJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1761960vqJ implements InterfaceC1762730vrY, InterfaceC1763150vsE {
    public Runnable LIZ;
    public TERecorder LIZIZ;
    public final VEDuetSettings LIZJ;
    public VESize LIZLLL;
    public VESize LJ = new VESize(0, 0);
    public int LJFF = -1;
    public int LJI = -1;
    public int LJII = -1;
    public int LJIIIIZZ = -1;
    public int LJIIIZ = -1;
    public int LJIIJ = -1;
    public final HandlerC1234330i7I LJIIJJI;

    @Override // X.InterfaceC1763140vsD
    public final void LIZIZ(boolean z) {
    }

    @Override // X.InterfaceC1763140vsD
    public final void LIZJ(int i, String str) {
    }

    @Override // X.InterfaceC1762730vrY
    public final void LJFF() {
    }

    public void LJIILL(VEDuetLayout vEDuetLayout) {
    }

    @Override // X.InterfaceC1762730vrY
    public final void stopRecord() {
    }

    @Override // X.InterfaceC1762730vrY
    public final void LJ() {
        long endFrameTime = this.LIZIZ.getEndFrameTime();
        this.LIZIZ.alignTo(this.LJI, 1, -1, 0);
        this.LIZIZ.seekTrack(this.LJI, 1, endFrameTime);
        this.LIZIZ.alignTo(this.LJI, 1, 1, 0);
    }

    public int[] LJIIIZ() {
        return new int[]{0, 1, 2};
    }

    public void LJIIJJI() {
        VEVideoTransformFilterParam vEVideoTransformFilterParam = new VEVideoTransformFilterParam();
        vEVideoTransformFilterParam.filterName = "canvas blend";
        vEVideoTransformFilterParam.scaleFactor = 1.0f;
        vEVideoTransformFilterParam.transX = -0.25f;
        vEVideoTransformFilterParam.alpha = 1.0f;
        this.LJIIIZ = addTrackFilter(0, 0, vEVideoTransformFilterParam, -1, -1);
    }

    public final void LJIILJJIL() {
        C1759790vmo c1759790vmo = new C1759790vmo();
        c1759790vmo.LIZ("camera_path");
        c1759790vmo.LIZLLL();
        c1759790vmo.LJ();
        c1759790vmo.LJFF(UserPublishActiveness.INVALID_VALUE);
        c1759790vmo.LIZIZ();
        c1759790vmo.LIZJ(UserPublishActiveness.INVALID_VALUE);
        int i = LJIIIZ()[2];
        VETrackParams vETrackParams = c1759790vmo.LIZ;
        vETrackParams.g = i;
        vETrackParams.h = VETrackParams.TrackPriority.External;
        this.LIZIZ.LJIJJ(0, 0, vETrackParams, true);
        C1765120vvP.LJI("TEDuetProxy", "update camera Track");
        LJIIJJI();
    }

    public C1761960vqJ() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0i7I
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    super.handleMessage(message);
                    this.r.LJIIIIZZ(message);
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "TEDuetProxy_<init>_mHandler");
        this.LJIIJJI = (HandlerC1234330i7I) transmitHandler;
    }

    public final void LJIILIIL() {
        int iAlignTo = this.LIZIZ.alignTo(this.LJI, 1, 1, 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aTrack(");
        sb.append(this.LJI);
        sb.append(") alignTo camera track ret=");
        sb.append(iAlignTo);
        C1765120vvP.LJI("TEDuetProxy", StringBuilderCache.release(sb));
        if (iAlignTo < 0) {
            int iAlignTo2 = this.LIZIZ.alignTo(this.LJII, 0, 1, 0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("vTrack(");
            sb2.append(this.LJII);
            sb2.append(") alignTo camera track ret=");
            sb2.append(iAlignTo2);
            C1765120vvP.LJI("TEDuetProxy", StringBuilderCache.release(sb2));
            return;
        }
        int iAlignTo3 = this.LIZIZ.alignTo(this.LJII, 0, this.LJI, 1);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("vTrack(");
        sb3.append(this.LJII);
        sb3.append(") alignTo aTrack(");
        sb3.append(this.LJI);
        sb3.append(") ret=");
        sb3.append(iAlignTo3);
        C1765120vvP.LJI("TEDuetProxy", StringBuilderCache.release(sb3));
    }

    @Override // X.InterfaceC1762730vrY
    public void onDestroy() {
        int i = this.LJIIIZ;
        if (i >= 0) {
            removeTrackFilter(i);
            this.LJIIIZ = -1;
        }
        int i2 = this.LJIIIIZZ;
        if (i2 >= 0) {
            removeTrackFilter(i2);
            this.LJIIIIZZ = -1;
        }
        this.LIZIZ.LJIIZILJ(1, this.LJI, true);
        this.LIZIZ.LJIIZILJ(0, this.LJII, true);
        int i3 = this.LJFF;
        if (i3 >= 0) {
            this.LIZIZ.LJIIZILJ(0, i3, true);
            this.LJFF = -1;
        }
        this.LIZIZ.removeRecorderStateListener(this);
        TERecorder tERecorder = this.LIZIZ;
        VESize vESize = this.LIZLLL;
        tERecorder.changeVideoOutputSize(vESize.width, vESize.height);
        this.LIZIZ = null;
        synchronized (this) {
            this.LIZ = null;
        }
        C1765120vvP.LJI("TEDuetProxy", "onDestroy");
    }

    @Override // X.InterfaceC1762730vrY
    public void onCreate() {
        this.LIZIZ.addRecorderStateListener(this);
        VESize vESize = this.LIZLLL;
        int i = vESize.width;
        int i2 = vESize.height / 2;
        VESize vESize2 = this.LJ;
        int iSqrt = (((int) (Math.sqrt((r0 * i) / ((i * i2) * 1.0d)) * i)) >> 4) << 4;
        int i3 = (i2 * iSqrt) / i;
        int i4 = ((i3 >> 4) + ((i3 & 15) >> 3)) << 4;
        vESize2.width = iSqrt;
        vESize2.height = i4;
        if (i4 > 1088) {
            vESize2.width = (((iSqrt * 1088) / i4) >> 4) << 4;
            vESize2.height = 1088;
        }
        TERecorder tERecorder = this.LIZIZ;
        VESize vESize3 = this.LJ;
        tERecorder.changeVideoOutputSize(vESize3.width, vESize3.height);
        LIZ(this.LIZJ.getDuetAudioPath());
        LJI(this.LIZJ.getDuetVideoPath());
        LJIILIIL();
        this.LIZIZ.LIZIZ.LJJIJIIJI("AudioLoop", this.LIZJ.getIsLoop());
        long endFrameTime = this.LIZIZ.getEndFrameTime();
        this.LIZIZ.seekTrack(this.LJI, 1, endFrameTime);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add aTrack: ");
        sb.append(this.LJI);
        sb.append(", seek time=");
        sb.append(endFrameTime);
        C1765120vvP.LJI("TEDuetProxy", StringBuilderCache.release(sb));
        LJIILJJIL();
        LJIILL(this.LIZJ.getDuetLayout());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Track bg=");
        sb2.append(this.LJFF);
        sb2.append(", left=");
        sb2.append(0);
        sb2.append(", right=");
        sb2.append(this.LJII);
        sb2.append(", src size=");
        sb2.append(this.LIZLLL.width);
        sb2.append("x");
        sb2.append(this.LIZLLL.height);
        sb2.append(", dst size=");
        sb2.append(this.LJ.width);
        sb2.append("x");
        sb2.append(this.LJ.height);
        C1765120vvP.LJI("TEDuetProxy", StringBuilderCache.release(sb2));
    }

    public final void LJIIJ(Runnable runnable) {
        synchronized (this) {
            this.LIZ = runnable;
        }
    }

    @Override // X.InterfaceC1762730vrY
    public final void LIZLLL(float f) {
        float f2 = 1.0f / f;
        this.LIZIZ.setTrackSpeed(this.LJI, 1, f2);
        this.LIZIZ.setTrackSpeed(this.LJII, 0, f2);
    }

    public final void LIZ(String str) {
        C1759790vmo c1759790vmo = new C1759790vmo();
        c1759790vmo.LIZ(str);
        c1759790vmo.LIZLLL();
        c1759790vmo.LJ();
        c1759790vmo.LJFF(-1);
        VETrackParams.TrackPriority trackPriority = VETrackParams.TrackPriority.External;
        VETrackParams vETrackParams = c1759790vmo.LIZ;
        vETrackParams.h = trackPriority;
        this.LJI = this.LIZIZ.LIZLLL(1, vETrackParams, true);
    }

    public void LJIIL(int i) {
        VEVideoTransformFilterParam vEVideoTransformFilterParam = new VEVideoTransformFilterParam();
        vEVideoTransformFilterParam.filterName = "canvas blend";
        vEVideoTransformFilterParam.scaleFactor = 1.0f;
        vEVideoTransformFilterParam.transX = 0.25f;
        vEVideoTransformFilterParam.alpha = 1.0f;
        int i2 = this.LJIIJ;
        if (i2 >= 0) {
            updateTrackFilterParam(i2, vEVideoTransformFilterParam);
        } else {
            this.LJIIJ = addTrackFilter(0, i, vEVideoTransformFilterParam, -1, -1);
        }
    }

    public void LJIIIIZZ(Message message) {
        int i = message.what;
        int i2 = message.arg2;
        if (i == VEInfo.TE_INFO_MULTIPLE_TRACK_EOF && Integer.MIN_VALUE == (i2 & Integer.MIN_VALUE)) {
            int i3 = i2 & UserPublishActiveness.INVALID_VALUE;
            if (1 != 0) {
                synchronized (this) {
                    Runnable runnable = this.LIZ;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("timeInMS=");
                sb.append(i3);
                sb.append(", eof=");
                sb.append(true);
                C1765120vvP.LJI("TEDuetProxy", StringBuilderCache.release(sb));
            }
        }
    }

    public final void LJI(String str) {
        C1759790vmo c1759790vmo = new C1759790vmo();
        c1759790vmo.LIZ(str);
        c1759790vmo.LIZLLL();
        c1759790vmo.LJ();
        c1759790vmo.LJFF(-1);
        int i = LJIIIZ()[1];
        VETrackParams vETrackParams = c1759790vmo.LIZ;
        vETrackParams.g = i;
        vETrackParams.h = VETrackParams.TrackPriority.External;
        if (this.LIZJ.getImageDuration() > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(0);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(this.LIZJ.getImageDuration()));
            vETrackParams.d = arrayList;
            vETrackParams.e = arrayList2;
        }
        this.LJII = this.LIZIZ.LIZLLL(0, vETrackParams, true);
        long endFrameTime = this.LIZIZ.getEndFrameTime();
        this.LIZIZ.seekTrack(this.LJII, 0, endFrameTime);
        LJIIL(this.LJII);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add vTrack: ");
        sb.append(this.LJII);
        sb.append(", seek time=");
        sb.append(endFrameTime);
        C1765120vvP.LJI("TEDuetProxy", StringBuilderCache.release(sb));
    }

    public void LJII(String str, String str2) {
        this.LIZIZ.LJIIZILJ(1, this.LJI, true);
        this.LIZIZ.LJIIZILJ(0, this.LJII, true);
        LIZ(str2);
        LJI(str);
        LJIILIIL();
    }

    @Override // X.InterfaceC1763150vsE
    public final void onInfo(int i, int i2, String str) {
        HandlerC1234330i7I handlerC1234330i7I = this.LJIIJJI;
        AsyncStackHandler.sendMessageAtFrontOfQueue(handlerC1234330i7I, handlerC1234330i7I.obtainMessage(i, i, i2, str));
    }

    public C1761960vqJ(TERecorder tERecorder, VEDuetSettings vEDuetSettings, VESize vESize) {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0i7I
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    super.handleMessage(message);
                    this.r.LJIIIIZZ(message);
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "TEDuetProxy_<init>_mHandler");
        this.LJIIJJI = (HandlerC1234330i7I) transmitHandler;
        this.LIZIZ = tERecorder;
        this.LIZJ = vEDuetSettings;
        this.LIZLLL = new VESize(vESize.width, vESize.height);
    }
}
