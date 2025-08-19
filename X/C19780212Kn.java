package X;

import bytedance.io.BdFile;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.12Kn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19780212Kn implements InterfaceC2221041Bpb {
    @Override // X.InterfaceC2221041Bpb
    public final String getModule() {
        return "CACHE";
    }

    @Override // X.InterfaceC2221041Bpb
    public final File LIZIZ() {
        return new BdFile("y+6T0e/qfIqkZDbYHfFiN/8XI5fyqrwX5d+bZ2FLxi1E6LD99U2nJ/bJeiPYfy87Fdxb");
    }

    @Override // X.InterfaceC2221041Bpb
    public final long LIZ() {
        try {
            return FileHelper.LJFF(new BdFile("y+6T0e/qfIqkZDbYHfFiN/8XI5fyqrwX5d+bZ2FLxi1E6LD99U2nJ/bJeiPYfy87Fdxb").getAbsolutePath());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.ad3.uti.ada6", "gcandelsi", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }

    @Override // X.InterfaceC2221041Bpb
    public final boolean LIZJ() {
        try {
            FileHelper.LJIJI(new BdFile("y+6T0e/qfIqkZDbYHfFiN/8XI5fyqrwX5d+bZ2FLxi1E6LD99U2nJ/bJeiPYfy87Fdxb").getAbsolutePath());
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.ad3.uti.ada6", "cle1saf1", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    public final void LIZLLL(File file, String str) {
        File[] fileArrListFiles;
        try {
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (!StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) str, false, 2, (Object) null)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.ad3.uti.ada6", "cle1exc6fi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
