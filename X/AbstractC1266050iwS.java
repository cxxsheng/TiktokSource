package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* renamed from: X.0iwS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1266050iwS {
    public File LIZ;
    public String LIZIZ;
    public String LIZJ;
    public File LIZLLL;
    public C1266060iwT LJ;
    public boolean LJFF;
    public boolean LJI;

    public void LIZ() {
    }

    public boolean LIZIZ() {
        return true;
    }

    public final void LIZLLL(C1266070iwU c1266070iwU) {
        String str;
        try {
            String str2 = this.LIZJ;
            if (c1266070iwU.LJ == null) {
                int i = c1266070iwU.LJFF;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i == 5) {
                                        str = "ref_monitor.config";
                                    } else {
                                        str = "unknown";
                                    }
                                } else {
                                    str = "tls_monitor.config";
                                }
                            } else {
                                str = "vmm.config";
                            }
                        } else {
                            str = "fd_track.config";
                        }
                    } else {
                        str = "heap_track.config";
                    }
                } else {
                    str = "xasan.config";
                }
                c1266070iwU.LJ = str;
            }
            File file = new File(str2, c1266070iwU.LJ);
            this.LIZLLL = file;
            if (!file.exists()) {
                this.LIZLLL.createNewFile();
            }
            FileUtils.LJI(this.LIZLLL, c1266070iwU.toString(), false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.res2.ResourceMonitorAdapter", "writeConfig", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00d4 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C1266070iwU r13) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1266050iwS.LIZJ(X.0iwU):void");
    }
}
