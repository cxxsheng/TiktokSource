package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* renamed from: X.0HM3, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HM3 {
    public final String LIZ;

    public final String LIZ() {
        if (this.LIZ != null) {
            try {
                return new File(this.LIZ).getCanonicalPath();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.dis4.fileprotect.BDEncryptPath", "getNormalPath", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return this.LIZ;
    }

    public C0HM3(String str) {
        String strLIZ = C443880HLz.LIZ(str);
        this.LIZ = strLIZ != null ? strLIZ : str;
    }

    public C0HM3(String str, String str2) {
        String strLIZ = C443880HLz.LIZ(str);
        if (strLIZ != null) {
            this.LIZ = new File(strLIZ, str2).getPath();
        } else {
            this.LIZ = new File(str, str2).getPath();
        }
    }
}
