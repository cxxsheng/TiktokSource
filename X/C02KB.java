package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.02KB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02KB extends C02KG {
    public final C02KA LIZJ;

    @Override // X.C02KG
    public final String LIZ() {
        return (String) this.LIZJ.execute();
    }

    public static ArrayList<String> LIZLLL(Context context, String str) {
        String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParent(), "shared_prefs").getAbsolutePath();
        List<File> listLIZIZ = C627302Qa.LIZIZ(absolutePath, true);
        ArrayList<String> arrayList = new ArrayList<>();
        if (listLIZIZ != null) {
            try {
                Iterator it = ((ArrayList) listLIZIZ).iterator();
                while (it.hasNext()) {
                    File file = (File) it.next();
                    if (file != null && file.exists() && file.isFile()) {
                        String strSubstring = file.getAbsolutePath().substring(file.getAbsolutePath().indexOf(absolutePath) + absolutePath.length() + 1);
                        if (strSubstring.matches(C02KG.LIZIZ(str))) {
                            arrayList.add(strSubstring.replaceAll("\\.xml", ""));
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sa.cm.spo", "gmat4sps", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0136  */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.lang.Float] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C02KG LIZJ(final android.content.Context r12, final com.google.gson.JsonObject r13) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02KB.LIZJ(android.content.Context, com.google.gson.JsonObject):X.02KG");
    }

    public C02KB(Context context, JsonElement jsonElement, C02KG c02kg) {
        super(context, jsonElement);
        this.LIZJ = c02kg;
    }
}
