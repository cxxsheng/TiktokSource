package X;

import com.GlobalProxyLancet;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06zT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1830406zT {
    public InterfaceC1830906zY LIZ;

    public C1830406zT(C12IP c12ip) {
        this.LIZ = c12ip;
    }

    public static boolean LIZ(C20081113aw c20081113aw) {
        if (c20081113aw != null && c20081113aw.LIZIZ() > 0.0d) {
            return true;
        }
        return false;
    }

    public static String LIZJ(String str) {
        String strMd5Hex = DigestUtils.md5Hex(str);
        if (StringUtils.isEmpty(strMd5Hex)) {
            strMd5Hex = "thumbs";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strMd5Hex);
        sb.append(".jpeg");
        return StringBuilderCache.release(sb);
    }

    public static int LIZLLL(C20081113aw c20081113aw) {
        if (c20081113aw == null) {
            return -1;
        }
        ArrayList<String> arrayList = c20081113aw.LJII;
        if (arrayList == null) {
            String mImgUrl = c20081113aw.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(mImgUrl, "mImgUrl");
            if (mImgUrl.length() != 0) {
                return 1;
            }
        } else if (arrayList.size() <= 1) {
            if (c20081113aw.LJII.size() == 1) {
                if (c20081113aw.LJ * c20081113aw.LJFF > 30) {
                    return 1;
                }
                return 2;
            }
        } else {
            return 2;
        }
        return -1;
    }

    public static void LJ(File fileOrDirectory) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(fileOrDirectory, "fileOrDirectory");
        if (fileOrDirectory.isDirectory() && (fileArrListFiles = fileOrDirectory.listFiles()) != null && fileArrListFiles.length != 0) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file = (File) it.next();
                if (file.isDirectory()) {
                    Intrinsics.checkNotNull(file);
                    LJ(file);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileOrDirectory);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(int r2, X.C20081113aw r3) {
        /*
            if (r2 < 0) goto L43
            int r1 = LIZLLL(r3)
            r0 = 1
            if (r1 == r0) goto L26
            r0 = 2
            if (r1 != r0) goto L43
            java.util.ArrayList<java.lang.String> r0 = r3.LJII
            int r0 = r0.size()
            if (r0 <= r2) goto L43
            java.util.ArrayList<java.lang.String> r0 = r3.LJII
            java.lang.Object r1 = r0.get(r2)
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = (java.lang.String) r1
        L21:
            java.lang.String r0 = LIZJ(r1)
            return r0
        L26:
            java.lang.String r1 = r3.LIZIZ
            java.lang.String r0 = "mImgUrl"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.length()
            r1 = 0
            if (r0 != 0) goto L40
            java.util.ArrayList<java.lang.String> r0 = r3.LJII
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r1 = (java.lang.String) r1
        L3c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            goto L21
        L40:
            java.lang.String r1 = r3.LIZIZ
            goto L3c
        L43:
            java.lang.String r1 = ""
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1830406zT.LIZIZ(int, X.13aw):java.lang.String");
    }
}
