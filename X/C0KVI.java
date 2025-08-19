package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KVI, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KVI {

    @SerializedName("avatar_img")
    public final String LIZ;

    @SerializedName("nick_name")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0KVI)) {
            return false;
        }
        C0KVI c0kvi = (C0KVI) obj;
        return Intrinsics.areEqual(this.LIZ, c0kvi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0kvi.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserInfo(avatarUrl=");
        sb.append(this.LIZ);
        sb.append(", nickname=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0KVI() {
        this(null, null);
    }

    public C0KVI(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
