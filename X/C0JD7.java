package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JD7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JD7 {
    public static String LIZ(String str, String str2) throws NoSuchAlgorithmException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        sb.append("-subscribe_feed-last_refuse");
        String strLIZIZ = C0HV1.LIZIZ(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "md5Hex(\"${userId}_${mpId…scribe_feed-last_refuse\")");
        return strLIZIZ;
    }

    public static String LIZIZ(int i, String str, String str2) throws NoSuchAlgorithmException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        sb.append("-subscribe_feed-refuse_history-");
        sb.append(i);
        String strLIZIZ = C0HV1.LIZIZ(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "md5Hex(\"${userId}_${mpId…refuse_history-${scene}\")");
        return strLIZIZ;
    }
}
