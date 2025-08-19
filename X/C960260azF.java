package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0azF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960260azF {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("isFriend")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C960260azF)) {
            return false;
        }
        C960260azF c960260azF = (C960260azF) obj;
        return this.LIZ == c960260azF.LIZ && Intrinsics.areEqual(this.LIZIZ, c960260azF.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelationReasonFakeRefreshStruct(enable=");
        sb.append(this.LIZ);
        sb.append(", isFriend=");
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

    public C960260azF() {
        this(true, "Ta 是你的朋友");
    }

    public C960260azF(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
