package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Hg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19516911Hg extends AbstractC19517011Hh {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19516911Hg) && Intrinsics.areEqual(this.LIZ, ((C19516911Hg) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Prepare(key=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19516911Hg(String str) {
        this.LIZ = str;
    }
}
