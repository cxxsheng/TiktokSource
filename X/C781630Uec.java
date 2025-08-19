package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781630Uec {

    @SerializedName("help_desk_enable")
    public final boolean LIZ;

    @SerializedName("help_desk_schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781630Uec)) {
            return false;
        }
        C781630Uec c781630Uec = (C781630Uec) obj;
        return this.LIZ == c781630Uec.LIZ && Intrinsics.areEqual(this.LIZIZ, c781630Uec.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HelpDeskConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C781630Uec() {
        this(false, null);
    }

    public C781630Uec(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
