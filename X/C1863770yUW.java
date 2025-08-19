package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import kotlin.io.FilesKt__UtilsKt;

/* renamed from: X.0yUW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863770yUW implements InterfaceC2221041Bpb {
    public static final C1863770yUW LIZ = new C1863770yUW();
    public static volatile boolean LIZIZ;

    @Override // X.InterfaceC2221041Bpb
    public final String getModule() {
        return "CACHE";
    }

    @Override // X.InterfaceC2221041Bpb
    public final long LIZ() {
        return FileHelper.LJFF(LIZIZ().getAbsolutePath());
    }

    @Override // X.InterfaceC2221041Bpb
    public final File LIZIZ() {
        return C1754270vdu.LIZIZ().LJJIJIIJI();
    }

    @Override // X.InterfaceC2221041Bpb
    public final boolean LIZJ() {
        try {
            return FilesKt__UtilsKt.deleteRecursively(LIZIZ());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.imv5", "cle1saf1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("clean im/story", e);
            return false;
        }
    }
}
