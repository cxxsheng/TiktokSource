package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Hf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19516811Hf extends AbstractC19517011Hh {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19516811Hf) && Intrinsics.areEqual(this.LIZ, ((C19516811Hf) obj).LIZ);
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
        sb.append("Resume(key=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19516811Hf(String str) {
        this.LIZ = str;
    }
}
