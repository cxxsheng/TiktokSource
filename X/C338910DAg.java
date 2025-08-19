package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DAg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338910DAg {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Integer num, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (num != null) {
            num.intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_i");
            sb.append(num);
            return StringBuilderCache.release(sb);
        }
        return str;
    }
}
