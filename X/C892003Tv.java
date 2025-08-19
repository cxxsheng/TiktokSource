package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Tv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C892003Tv {

    @SerializedName("avatar")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C892003Tv)) {
            return false;
        }
        C892003Tv c892003Tv = (C892003Tv) obj;
        return Intrinsics.areEqual(this.LIZ, c892003Tv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c892003Tv.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageInfo(avatar=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C892003Tv() {
        this(null, null);
    }

    public C892003Tv(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
