package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970180bFF {

    @SerializedName("uid")
    public final String LIZ;

    @SerializedName("nick_name")
    public final String LIZIZ;

    @SerializedName("avatar_url")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970180bFF)) {
            return false;
        }
        C970180bFF c970180bFF = (C970180bFF) obj;
        return Intrinsics.areEqual(this.LIZ, c970180bFF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c970180bFF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c970180bFF.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserInfo(uid=");
        sb.append(this.LIZ);
        sb.append(", nickName=");
        sb.append(this.LIZIZ);
        sb.append(", avatarUrl=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C970180bFF() {
        this(null, null, null);
    }

    public C970180bFF(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
