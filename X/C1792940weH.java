package X;

import android.media.MediaCodec;
import android.media.MediaMuxer;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;

/* renamed from: X.0weH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792940weH extends TransmitThread {
    public CallbackRunnable _d_p;
    public MediaCodec u;
    public final MediaCodec.BufferInfo v;
    public MediaMuxer w;
    public volatile boolean x;
    public final InterfaceC1792930weG y;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1792940weH.LIZLLL():void");
    }

    public C1792940weH(MediaCodec mediaCodec, MediaCodec.BufferInfo bufferInfo, MediaMuxer mediaMuxer, C1792920weF c1792920weF) {
        this.u = mediaCodec;
        this.v = bufferInfo;
        this.w = mediaMuxer;
        this.y = c1792920weF;
        C1792960weJ.LIZIZ.LIZLLL(-1);
    }
}
