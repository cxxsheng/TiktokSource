package X;

import android.media.MediaCodec;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.AJMediaCodec;

/* renamed from: X.0wRA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class RunnableC1784810wRA implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AJMediaCodec a;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AJMediaCodec aJMediaCodec = this.a;
            if (aJMediaCodec.mMediaCodec != null) {
                aJMediaCodec.onFlushCompleted(new Runnable() { // from class: X.0wRF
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
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJMediaCodec$5", "ru", "java/lang/Exception", ProfileManager.VERSION);
            C0IQJ.LIZ(this, "JAJMediaCodec", e.toString());
        }
    }

    public RunnableC1784810wRA(AJMediaCodec aJMediaCodec) {
        this.a = aJMediaCodec;
    }
}
