package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0HKB, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HKB implements C0HKC {
    public String LIZ;

    public C0HKB() {
    }

    public C0HKB(String str) {
        this.LIZ = str;
    }

    public final List LIZ(long j, String str) throws NumberFormatException {
        File[] fileArrListFiles;
        boolean z;
        String strReplace;
        long j2;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        try {
            fileArrListFiles = new File(str).listFiles();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.alo.DefaultAlogUploadStrategy", "getUploadAlogFiles", "java/lang/Exception", ProfileManager.VERSION);
            C1263980it7.LIZLLL(e);
        }
        if (fileArrListFiles == null) {
            return arrayList;
        }
        if (this.LIZ == null) {
            this.LIZ = C442860HIb.LIZJ();
        }
        if (!this.LIZ.contains(Constants.COLON_SEPARATOR)) {
            z = true;
        } else {
            z = false;
        }
        if (this.LIZ.contains(Constants.COLON_SEPARATOR)) {
            strReplace = this.LIZ.replace(Constants.COLON_SEPARATOR, Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        } else {
            strReplace = this.LIZ;
        }
        File file = null;
        File file2 = null;
        long j3 = 0;
        long j4 = 0;
        for (File file3 : fileArrListFiles) {
            String name = file3.getName();
            if (name.endsWith(".hot") && ((!z || !file3.getName().contains(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) && ((z || file3.getName().contains(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) && name.contains(strReplace)))) {
                String[] strArrSplit = name.split("_");
                if (strArrSplit.length >= 4) {
                    j2 = Long.parseLong(strArrSplit[3]);
                } else if (strArrSplit.length > 1) {
                    j2 = Long.parseLong(strArrSplit[0]);
                } else {
                    j2 = -1;
                }
                if (j <= 0 || j2 <= j) {
                    if (j3 < j2) {
                        file = file2;
                        j4 = j3;
                        file2 = file3;
                        j3 = j2;
                    } else if (j4 < j2) {
                        j4 = j2;
                        file = file3;
                    }
                }
            }
        }
        if (file != null && file.length() > 0) {
            arrayList.add(file.getAbsolutePath());
        }
        if (file2 != null && file2.length() > 0) {
            arrayList.add(file2.getAbsolutePath());
            return arrayList;
        }
        return arrayList;
    }
}
