package X;

import android.media.MediaCodec;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.AJMediaCodec;

/* renamed from: X.0wRC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class RunnableC1784830wRC implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AJMediaCodec a;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AJMediaCodec aJMediaCodec = this.a;
            if (aJMediaCodec.mMediaCodec != null) {
                aJMediaCodec.onFlushCompleted(new Runnable() { // from class: X.0wRE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaCodec mediaCodec = this.a.a.mMediaCodec;
                        if (mediaCodec != null) {
                            mediaCodec.start();
                        }
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public RunnableC1784830wRC(AJMediaCodec aJMediaCodec) {
        this.a = aJMediaCodec;
    }
}
