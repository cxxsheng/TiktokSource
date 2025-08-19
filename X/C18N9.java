package X;

import com.bytedance.ies.hunter.ability.ApiType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18N9, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18N9 {
    public final ApiType LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18N9)) {
            return false;
        }
        C18N9 c18n9 = (C18N9) obj;
        return this.LIZ == c18n9.LIZ && Intrinsics.areEqual(this.LIZIZ, c18n9.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApiInfo(type=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C18N9(ApiType type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = str;
    }
}
