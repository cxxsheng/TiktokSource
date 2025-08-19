package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0HPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444670HPa {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String dirPath) {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        List<String> listSplit = new Regex("/").split(dirPath, 0);
        int size = listSplit.size();
        String strRelease = "";
        for (int i = 1; i < size; i++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append('/');
            sb.append(listSplit.get(i));
            strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(listSplit.get(0));
            sb2.append(strRelease);
            File file = new File(StringBuilderCache.release(sb2));
            if (!file.exists()) {
                file.mkdir();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x001f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0091 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.io.File r20, java.lang.String r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C444670HPa.LIZIZ(java.io.File, java.lang.String):java.lang.String");
    }
}
