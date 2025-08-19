package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C386501Vk {
    public static final String LIZ(String str) {
        if (str != null && !Intrinsics.areEqual(str, "")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(',');
            return StringBuilderCache.release(sb);
        }
        return str;
    }
}
