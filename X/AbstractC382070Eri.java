package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC382070Eri {
    public final String LIZ;

    public abstract String LIZIZ();

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key:");
        sb2.append(this.LIZ);
        sb.append(StringBuilderCache.release(sb2));
        String strLIZIZ = LIZIZ();
        if (strLIZIZ.length() > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(", ");
            sb3.append(strLIZIZ);
            sb.append(StringBuilderCache.release(sb3));
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public AbstractC382070Eri(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
    }
}
