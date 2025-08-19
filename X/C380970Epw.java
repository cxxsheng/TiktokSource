package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Epw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380970Epw {
    public final String LIZ;
    public final String LIZIZ;

    public final String LIZ() {
        if (this.LIZIZ.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append(' ');
            sb.append(this.LIZIZ);
            return StringBuilderCache.release(sb);
        }
        return this.LIZ;
    }

    public C380970Epw(String tableName, String alias) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(alias, "alias");
        this.LIZ = tableName;
        this.LIZIZ = alias;
    }
}
