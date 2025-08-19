package X;

import android.os.Handler;
import com.bytedance.live.pipenode.VeLiveVideoFrame;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import com.ss.avframework.utils.VideoFrameStatics;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ocp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC627640Ocp implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C627660Ocr a;

    public RunnableC627640Ocp(C627660Ocr c627660Ocr) {
        this.a = c627660Ocr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        RunnableC627640Ocp runnableC627640Ocp;
        if (this.a.mReleased) {
            return;
        }
        C627660Ocr c627660Ocr = this.a;
        if (c627660Ocr.I == 2 && c627660Ocr.D[0] == 0) {
            AVLog.ioe("ScreenCaptureNode", "need call setBackGroundPhotoPath before startPushBitmap.");
        }
        if (!this.a.F) {
            AVLog.iow("ScreenCaptureNode", "last bitmap texture frame not return!");
        }
        int[] iArr = new int[3];
        C627660Ocr c627660Ocr2 = this.a;
        if (c627660Ocr2.I == 2) {
            i = c627660Ocr2.D[0];
        } else {
            i = c627660Ocr2.E[0];
        }
        iArr[0] = i;
        iArr[1] = 0;
        iArr[2] = 0;
        VeLiveVideoFrame veLiveVideoFrameLIZ = VeLiveVideoFrame.LIZ(iArr, false, c627660Ocr2.q, c627660Ocr2.c, c627660Ocr2.d, TimeUtils.currentTimeUs(), new InterfaceC627340OcL() { // from class: X.0Ocq
            @Override // X.InterfaceC627340OcL
            public final void onRelease() {
                this.LIZ.a.F = true;
            }
        });
        C627660Ocr c627660Ocr3 = this.a;
        c627660Ocr3.F = false;
        if (!c627660Ocr3.mReleased) {
            this.a.chainVeLiveFrame(veLiveVideoFrameLIZ, 0);
        }
        veLiveVideoFrameLIZ.release();
        VideoFrameStatics videoFrameStatics = this.a.z;
        if (videoFrameStatics != null) {
            videoFrameStatics.add();
        }
        C627660Ocr c627660Ocr4 = this.a;
        Handler handler = c627660Ocr4.C;
        if (handler != null && (runnableC627640Ocp = c627660Ocr4.G) != null) {
            Intrinsics.checkNotNull(handler);
            handler.postDelayed(runnableC627640Ocp, 1000 / this.a.l);
        }
    }
}
