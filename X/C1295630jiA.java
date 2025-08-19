package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0jiA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295630jiA implements InterfaceC2221041Bpb {
    public static final C1295630jiA LIZIZ = new C1295630jiA(C13J7.LIZ());
    public final IVideoPreloadManager LIZ;

    @Override // X.InterfaceC2221041Bpb
    public final String getModule() {
        return "CACHE";
    }

    @Override // X.InterfaceC2221041Bpb
    public final File LIZIZ() {
        return this.LIZ.getCacheDir();
    }

    @Override // X.InterfaceC2221041Bpb
    public final boolean LIZJ() {
        this.LIZ.clearCache();
        return true;
    }

    public static void LIZLLL() {
        try {
            List<InterfaceC2221041Bpb> list = C1289480jYF.LIZ;
            C1295630jiA c1295630jiA = LIZIZ;
            if (!((ArrayList) list).contains(c1295630jiA)) {
                C1289480jYF.LJ(c1295630jiA);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.sim21.VideoCacheStorage", "reg", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC2221041Bpb
    public final long LIZ() {
        File fileLIZIZ = LIZIZ();
        if (fileLIZIZ == null || !fileLIZIZ.exists()) {
            return 0L;
        }
        return Math.max(FileHelper.LJFF(fileLIZIZ.getAbsolutePath()) - 31457280, 0L);
    }

    public C1295630jiA(IVideoPreloadManager iVideoPreloadManager) {
        this.LIZ = iVideoPreloadManager;
    }
}
