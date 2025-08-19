package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* renamed from: X.19rd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21713419rd {
    public final Set<String> LIZ;
    public final InterfaceC21714419rn LIZIZ;
    public final InterfaceC21714319rm LIZJ;

    public C21713419rd() {
        C21713719rg c21713719rg = new C21713719rg();
        C21713219rb c21713219rb = new C21713219rb();
        this.LIZ = new HashSet();
        this.LIZIZ = c21713719rg;
        this.LIZJ = c21713219rb;
    }

    public final void LIZIZ(Context context) throws IOException {
        if (context != null) {
            if ("pl_droidsonroids_gif".length() == 0) {
                throw new IllegalArgumentException("Given library is either null or empty");
            }
            LIZLLL("Beginning load of %s...", "pl_droidsonroids_gif");
            LIZJ(context, "pl_droidsonroids_gif", null);
            return;
        }
        throw new IllegalArgumentException("Given context is null");
    }

    public static void LIZLLL(String str, Object... objArr) {
        String.format(Locale.US, str, objArr);
    }

    public final File LIZ(Context context, String str, String str2) {
        boolean z;
        String strLIZ = ((C21713719rg) this.LIZIZ).LIZ(str);
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new File(context.getDir("lib", 0), strLIZ);
        }
        File dir = context.getDir("lib", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(".");
        sb.append(str2);
        return new File(dir, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x014f, code lost:
    
        r0.close();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.content.Context r18, java.lang.String r19, java.lang.String r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21713419rd.LIZJ(android.content.Context, java.lang.String, java.lang.String):void");
    }
}
