package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.File;

/* renamed from: X.02Qe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C627702Qe {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        File[] fileArrListFiles;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                LIZ(file2.getPath());
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }
}
