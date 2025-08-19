package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A8T, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A8T {

    @SerializedName("group_name")
    public final String LIZ;

    @SerializedName("avatar_url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0A8T)) {
            return false;
        }
        C0A8T c0a8t = (C0A8T) obj;
        return Intrinsics.areEqual(this.LIZ, c0a8t.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0a8t.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupInfo(groupName=");
        sb.append(this.LIZ);
        sb.append(", avatarUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C0A8T() {
        this(null, null);
    }

    public C0A8T(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
