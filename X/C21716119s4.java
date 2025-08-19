package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.morpheus.mira.download.PreDownloadManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.19s4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21716119s4 {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public C21716119s4(String str) {
        String strReplaceAll;
        if (str != null && str.length() != 0) {
            strReplaceAll = str.replaceAll("pre_", "");
        } else {
            strReplaceAll = str;
        }
        if (strReplaceAll != null && strReplaceAll.length() != 0) {
            strReplaceAll = strReplaceAll.replaceAll("\\.tp", "").replaceAll("\\.temp", "").replaceAll("\\.jar", "");
        }
        String[] strArrSplit = strReplaceAll.split("_");
        if (strArrSplit.length < 3) {
            MiraLogger.LIZ(PreDownloadManager.LOG_TAG, "PrePlugin : info length < 3 >>> " + str);
            return;
        }
        this.LIZJ = strArrSplit[strArrSplit.length - 1];
        try {
            this.LIZIZ = Integer.parseInt(strArrSplit[strArrSplit.length - 2]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.morpheus.mir.do.PreDownloadManager$PrePlugin", "<i", "java/lang/Exception", ProfileManager.VERSION);
            this.LIZIZ = -1;
        }
        this.LIZ = strReplaceAll.replaceAll("_" + this.LIZIZ + "_" + this.LIZJ, "");
    }
}
