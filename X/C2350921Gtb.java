package X;

import android.content.Context;
import android.media.MediaPlayer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gtb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350921Gtb {
    public final IPlayerManager LIZ;
    public final MediaPlayer LIZIZ;
    public RunnableC2350931Gtc LIZJ;

    public final void LIZ() {
        RunnableC2350931Gtc runnableC2350931Gtc = this.LIZJ;
        if (runnableC2350931Gtc != null) {
            runnableC2350931Gtc.run();
        }
        this.LIZJ = null;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(this.LIZIZ);
            this.LIZIZ.release();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.uns.h.rel10", "sto", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public C2350921Gtb(String audioPath, Context context, IPlayerManager iPlayerManager) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = iPlayerManager;
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            mediaPlayer.setDataSource(audioPath);
            mediaPlayer.prepare();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.uns.h.rel10", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.LIZIZ = mediaPlayer;
    }
}
