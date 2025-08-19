package X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: X.19rb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21713219rb implements InterfaceC21714319rm {
    public static void LIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static String[] LIZLLL(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr != null && strArr.length != 0) {
            String[] strArr2 = new String[strArr.length + 1];
            strArr2[0] = applicationInfo.sourceDir;
            System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
            return strArr2;
        }
        return new String[]{applicationInfo.sourceDir};
    }

    public static String[] LIZJ(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lib");
        sb.append(File.separatorChar);
        sb.append("([^\\");
        sb.append(File.separatorChar);
        sb.append("]*)");
        sb.append(File.separatorChar);
        sb.append(str);
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(StringBuilderCache.release(sb));
        HashSet hashSet = new HashSet();
        for (String str2 : LIZLLL(context)) {
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(new File(str2), 1).entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C21713319rc LIZIZ(android.content.Context r13, java.lang.String[] r14, java.lang.String r15, X.C21713419rd r16) throws java.io.IOException {
        /*
            java.lang.String[] r11 = LIZLLL(r13)
            int r10 = r11.length
            r13 = 0
            r9 = 0
        L7:
            r0 = 0
            if (r9 >= r10) goto L6e
            r8 = r11[r9]
            r0 = 0
        Ld:
            int r1 = r0 + 1
            r7 = 1
            r6 = 5
            if (r0 >= r6) goto L6b
            java.util.zip.ZipFile r5 = new java.util.zip.ZipFile     // Catch: java.io.IOException -> L69
            java.io.File r0 = new java.io.File     // Catch: java.io.IOException -> L69
            r0.<init>(r8)     // Catch: java.io.IOException -> L69
            r5.<init>(r0, r7)     // Catch: java.io.IOException -> L69
            r0 = 0
        L1e:
            int r12 = r0 + 1
            if (r0 >= r6) goto L65
            int r4 = r14.length
            r3 = 0
        L24:
            if (r3 >= r4) goto L63
            r2 = r14[r3]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "lib"
            r1.append(r0)
            char r0 = java.io.File.separatorChar
            r1.append(r0)
            r1.append(r2)
            char r0 = java.io.File.separatorChar
            r1.append(r0)
            r1.append(r15)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r1[r13] = r2
            r1[r7] = r8
            r16.getClass()
            java.lang.String r0 = "Looking for %s in APK %s..."
            X.C21713419rd.LIZLLL(r0, r1)
            java.util.zip.ZipEntry r1 = r5.getEntry(r2)
            if (r1 == 0) goto L60
            X.19rc r0 = new X.19rc
            r0.<init>(r5, r1)
            return r0
        L60:
            int r3 = r3 + 1
            goto L24
        L63:
            r0 = r12
            goto L1e
        L65:
            r5.close()     // Catch: java.io.IOException -> L6b
            goto L6b
        L69:
            r0 = r1
            goto Ld
        L6b:
            int r9 = r9 + 1
            goto L7
        L6e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21713219rb.LIZIZ(android.content.Context, java.lang.String[], java.lang.String, X.19rd):X.19rc");
    }
}
