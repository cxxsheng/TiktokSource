package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.clientreport.data.Config;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05eq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1447705eq {
    public static String LIZ(long j) {
        if (j < 1024) {
            return "<1KB";
        }
        if (j < Config.DEFAULT_MAX_FILE_LENGTH) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((int) Math.rint(j / 1024.0d));
            sb.append("KB");
            return StringBuilderCache.release(sb);
        }
        if (j < 1073741824) {
            String str = String.format("%.1fMB", Arrays.copyOf(new Object[]{Double.valueOf(j / 1048576.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String str2 = String.format("%.1fG", Arrays.copyOf(new Object[]{Double.valueOf(j / 1.073741824E9d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }
}
