package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import android.view.Surface;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.avframework.capture.video.ExternalVideoCapturer;
import com.ss.avframework.engine.IShortVideoPushManager;
import com.ss.avframework.livestreamv2.capture.AudioCapturerExternal;
import com.ss.avframework.livestreamv2.recorder.IRecorderManager;
import com.ss.ttvideoengine.TTVideoEngine;
import java.io.FileDescriptor;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0oXN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481140oXN {
    public FileDescriptor LIZIZ;
    public long LIZJ;
    public InterfaceC1481330oXg LJIIIIZZ;
    public TTVideoEngine LJIIIZ;
    public IRecorderManager LJIIJ;
    public AudioCapturerExternal LJIIJJI;
    public ExternalVideoCapturer LJIIL;
    public IShortVideoPushManager LJIILIIL;
    public final Context LJIILJJIL;
    public Surface LJIILL;
    public long LJIIZILJ;
    public boolean LJIJJ;
    public String LIZ = "";
    public String LIZLLL = "";
    public int LJ = OpenOptimizeTakePhotoMaxW.OPTION_W;
    public int LJFF = OpenOptimizeTakePhotoMaxH.OPTION_H;
    public int LJI = 540;
    public int LJII = 960;
    public boolean LJIILLIIL = true;
    public int LJIJ = 1600000;
    public int LJIJI = 15;

    static {
        new ReentrantLock();
    }

    public final void LIZ() {
        try {
            AudioCapturerExternal audioCapturerExternal = this.LJIIJJI;
            if (audioCapturerExternal != null) {
                audioCapturerExternal.stop();
                this.LJIIJJI.release();
                this.LJIIJJI = null;
            }
            ExternalVideoCapturer externalVideoCapturer = this.LJIIL;
            if (externalVideoCapturer != null) {
                externalVideoCapturer.stop();
                this.LJIIL.release();
                this.LJIIL = null;
            }
            IRecorderManager iRecorderManager = this.LJIIJ;
            if (iRecorderManager != null) {
                iRecorderManager.setupVideoSource(null);
                this.LJIIJ.setupVideoSource(null);
                this.LJIIJ.stop();
                this.LJIIJ.release();
                this.LJIIJ = null;
            }
            TTVideoEngine tTVideoEngine = this.LJIIIZ;
            if (tTVideoEngine != null) {
                tTVideoEngine.setAudioProcessor(null);
                this.LJIIIZ.setExtraSurface(this.LJIILL, 2);
                this.LJIIIZ.stop();
                this.LJIIIZ.release();
                this.LJIIIZ = null;
            }
            IShortVideoPushManager iShortVideoPushManager = this.LJIILIIL;
            if (iShortVideoPushManager != null) {
                iShortVideoPushManager.release();
                this.LJIILIIL = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.ut.vid231", "relint1", "java/lang/Exception", ProfileManager.VERSION);
            if (!TextUtils.isEmpty(e.getMessage())) {
                ALogger.i("VideoCompressManager", O.C("release error", e.getMessage()));
            } else {
                ALogger.i("VideoCompressManager", "release error");
            }
        }
    }

    public C1481140oXN(Context context) {
        this.LJIILJJIL = context;
        this.LJIIIZ = new TTVideoEngine(context, 0);
    }
}
