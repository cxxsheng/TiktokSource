package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.closefriends.recorder.extractor.MomentExtractFramesModel;
import com.ss.android.ugc.closefriends.recorder.extractor.MomentFrameExtractor$buildExtractTask$1;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w3I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770010w3I {
    public final String LIZ;
    public final InterfaceC1769620w2f LIZIZ;
    public final boolean LIZJ;
    public final C1769910w38 LIZLLL;
    public volatile boolean LJ;
    public MomentExtractFramesModel LJFF;
    public ScheduledExecutorService LJI;
    public long LJII;
    public String LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public final AtomicBoolean LJIIJJI;
    public final boolean LJIIL;

    public final void LIZ(int i, MomentFrameExtractor$buildExtractTask$1 momentFrameExtractor$buildExtractTask$1) {
        ScheduledExecutorService scheduledExecutorService = this.LJI;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            this.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
        }
        ScheduledExecutorService scheduledExecutorService2 = this.LJI;
        if (scheduledExecutorService2 != null) {
            scheduledExecutorService2.schedule(momentFrameExtractor$buildExtractTask$1, i, TimeUnit.MILLISECONDS);
        }
    }

    public C1770010w3I(InterfaceC1769620w2f mediaController, C1764720vul liteCam, C1769910w38 pathGenerator) {
        Intrinsics.checkNotNullParameter(mediaController, "mediaController");
        Intrinsics.checkNotNullParameter(liteCam, "liteCam");
        Intrinsics.checkNotNullParameter(pathGenerator, "pathGenerator");
        this.LIZ = "extract_moment_video";
        this.LIZIZ = mediaController;
        this.LIZJ = true;
        this.LIZLLL = pathGenerator;
        MomentExtractFramesModel momentExtractFramesModel = new MomentExtractFramesModel();
        momentExtractFramesModel.setExtractType("extract_moment_video");
        this.LJFF = momentExtractFramesModel;
        this.LJIIJJI = new AtomicBoolean(false);
        this.LJIIL = true;
    }
}
