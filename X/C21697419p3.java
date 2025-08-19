package X;

import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.HashMap;

/* renamed from: X.19p3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21697419p3 {
    public static HashMap<String, C21697419p3> LJ;
    public volatile C21697519p4 LIZJ;
    public final Object LIZLLL = new Object();
    public final String LIZ = "AdblockEngine";
    public final C21697319p2 LIZIZ = new C21697319p2();

    public static synchronized C21697419p3 LIZLLL() {
        C21697419p3 c21697419p3;
        if (LJ == null) {
            LJ = new HashMap<>();
        }
        c21697419p3 = LJ.get("AdblockEngine");
        if (c21697419p3 == null) {
            c21697419p3 = new C21697419p3();
            LJ.put("AdblockEngine", c21697419p3);
        }
        return c21697419p3;
    }

    public final C21697519p4 LIZJ() {
        if (this.LIZJ != null) {
            return this.LIZJ;
        }
        synchronized (this.LIZLLL) {
            String string = this.LIZIZ.LIZ.getString("use_decompress_path", "");
            String string2 = this.LIZIZ.LIZ.getString("use_md5", "");
            String string3 = this.LIZIZ.LIZ.getString("use_version", "");
            String string4 = this.LIZIZ.LIZ.getString("use_abi", "");
            if (!string.isEmpty() && !string2.isEmpty() && string4.equals(TTWebContext.LJII())) {
                this.LIZJ = new C21697519p4(string, string2, string3);
                return this.LIZJ;
            }
            return new C21697519p4("", "", "");
        }
    }

    public final void LIZ() {
        String strLJII = C21702719pu.LJII(this.LIZ);
        File file = new File(strLJII);
        if (file.exists() && file.isDirectory()) {
            String string = this.LIZIZ.LIZ.getString("use_md5", "");
            String string2 = this.LIZIZ.LIZ.getString("md5", "");
            String str = LIZJ().LIZIZ;
            String[] list = file.list();
            for (int i = 0; i < list.length; i++) {
                if ((string == null || !string.startsWith(list[i])) && ((string2 == null || !string2.startsWith(list[i])) && (str == null || !str.startsWith(list[i])))) {
                    String str2 = list[i];
                    if (str2.length() >= 7 && str2.matches("^[A-Za-z0-9]{7,}$")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strLJII);
                        sb.append(list[i]);
                        LJ(StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("clean dir: ");
                        sb2.append(strLJII);
                        sb2.append(list[i]);
                        C21704119q8.LIZLLL("DownloadManager", StringBuilderCache.release(sb2));
                    }
                }
            }
        }
    }

    public static void LJ(String str) {
        if (str.isEmpty()) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            C21699319pM.LIZIZ(file, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0104, code lost:
    
        if (r8 == false) goto L114;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, X.C21697619p5 r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21697419p3.LIZIZ(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, X.19p5):boolean");
    }
}
