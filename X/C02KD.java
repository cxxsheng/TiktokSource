package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.02KD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02KD {
    public static ArrayList<File> LIZ(Context context, String str, boolean z) {
        String parent;
        List<File> listLIZIZ;
        if (z) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context) != null) {
                parent = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context).getParent();
            } else {
                parent = null;
            }
        } else {
            parent = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParent();
        }
        ArrayList<File> arrayList = new ArrayList<>();
        if (parent != null && (listLIZIZ = C627302Qa.LIZIZ(parent, true)) != null) {
            try {
                Iterator it = ((ArrayList) listLIZIZ).iterator();
                while (it.hasNext()) {
                    File file = (File) it.next();
                    if (file != null && file.exists() && file.isFile()) {
                        String strSubstring = file.getAbsolutePath().substring(file.getAbsolutePath().indexOf(parent) + parent.length() + 1);
                        if (strSubstring.matches(C02KG.LIZIZ(str))) {
                            arrayList.add(new File(parent, strSubstring));
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sa.cm.exe1", "gmat2fil3", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return arrayList;
    }
}
