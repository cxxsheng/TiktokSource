package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266150AOk {

    @SerializedName("uid")
    public final String LIZ;

    @SerializedName("nickname")
    public final String LIZIZ;

    @SerializedName("avatar_thumb")
    public final C0AD0 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C266150AOk)) {
            return false;
        }
        C266150AOk c266150AOk = (C266150AOk) obj;
        return Intrinsics.areEqual(this.LIZ, c266150AOk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c266150AOk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c266150AOk.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C0AD0 c0ad0 = this.LIZJ;
        return iHashCode2 + (c0ad0 != null ? c0ad0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewMomentTutorialAuthor(uid=");
        sb.append(this.LIZ);
        sb.append(", nickName=");
        sb.append(this.LIZIZ);
        sb.append(", avatarThumb=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0AD0 LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C266150AOk() {
        this(null, null, null);
    }

    public C266150AOk(String str, String str2, C0AD0 c0ad0) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c0ad0;
    }
}
