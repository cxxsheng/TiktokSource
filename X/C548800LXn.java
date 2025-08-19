package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LXn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548800LXn {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C548800LXn) {
            return CheckNpe.checkEqual(((C548800LXn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ThemeMeta:%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('~');
        sb.append(this.LIZIZ);
        sb.append('~');
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C548800LXn(String storeKey, String themeId, int i) {
        Intrinsics.checkNotNullParameter(storeKey, "storeKey");
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        this.LIZ = storeKey;
        this.LIZIZ = themeId;
        this.LIZJ = i;
    }
}
