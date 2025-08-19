package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ThQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757890ThQ {
    public static final void LIZ(String str, File file, StringBuilder sb) {
        List listSorted;
        String str2;
        String str3;
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && (listSorted = ArraysKt___ArraysKt.sorted(fileArrListFiles)) != null) {
            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(listSorted);
            int i = 0;
            for (Object obj : listSorted) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                File file2 = (File) obj;
                if (i == lastIndex) {
                    str2 = "└── ";
                    str3 = "    ";
                } else {
                    str2 = "├── ";
                    str3 = "│   ";
                }
                sb.append(str);
                sb.append(str2);
                sb.append(file2.getName());
                sb.append("\n");
                if (file2.isDirectory()) {
                    Intrinsics.checkNotNull(file2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(str3);
                    LIZ(StringBuilderCache.release(sb2), file2, sb);
                }
                i = i2;
            }
        }
    }
}
