package X;

import android.location.GnssStatus;
import android.os.CountDownTimer;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.19z8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21759919z8 extends GnssStatus.Callback {
    public CountDownTimerC21760319zC LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final boolean LIZLLL;
    public final /* synthetic */ C21760619zF LJ;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.19zC, android.os.CountDownTimer, java.lang.Object] */
    @Override // android.location.GnssStatus.Callback
    public final void onStarted() {
        final long j;
        if (this.LIZLLL) {
            if (this.LJ.LJ != null) {
                j = this.LJ.LJ.LJFF;
            } else {
                j = 30000;
            }
            Logger.i("ByteLocationManagerImpl: LocationGpsStatusListener startCountDownTimer() is executed.");
            ?? r0 = new CountDownTimer(j) { // from class: X.19zC
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ();
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.os.CountDownTimer
                public final void onTick(long j2) {
                }

                public final void LIZ() {
                    Logger.i("ByteLocationManagerImpl: LocationGpsStatusListener countdown times finish.");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("locate timeout because of receive valid satellite count is ");
                    sb.append(this.LIZ.LIZJ);
                    String strRelease = StringBuilderCache.release(sb);
                    C21759919z8 c21759919z8 = this.LIZ;
                    if (c21759919z8.LIZ != null) {
                        Logger.i("ByteLocationManagerImpl: LocationGpsStatusListener stopCountDownTimer() is executed.");
                        c21759919z8.LIZ.cancel();
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ByteLocationManagerImpl: LocationGpsStatusListener notifyLocationFailed() and the message is ");
                    sb2.append(strRelease);
                    Logger.i(StringBuilderCache.release(sb2));
                    c21759919z8.LJ.getClass();
                    c21759919z8.LJ.LIZIZ.LIZLLL(new BDLocationException(strRelease, "ByteLocation", "0"));
                    if (c21759919z8.LIZLLL) {
                        c21759919z8.LJ.LIZLLL();
                    }
                }
            };
            this.LIZ = r0;
            CallbackContextCarrier.captureAndSet(r0);
            r0.start();
        }
    }

    @Override // android.location.GnssStatus.Callback
    public final void onSatelliteStatusChanged(GnssStatus gnssStatus) {
        this.LIZIZ = gnssStatus.getSatelliteCount();
        int i = 0;
        for (int i2 = 0; i2 < this.LIZIZ; i2++) {
            if (gnssStatus.getCn0DbHz(i2) > 25.0f) {
                i++;
            }
        }
        this.LIZJ = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ByteLocationManagerImpl: LocationGnssStatusCallback onSatelliteStatusChanged()");
        sb.append(i);
        Logger.i(StringBuilderCache.release(sb));
    }

    public C21759919z8(C21760619zF c21760619zF, boolean z) {
        this.LJ = c21760619zF;
        this.LIZLLL = z;
    }
}
