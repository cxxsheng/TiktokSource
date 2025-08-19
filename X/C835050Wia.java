package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835050Wia {

    @SerializedName("playable_url")
    public final String LIZ;

    @SerializedName("data")
    public final String LIZIZ;

    @SerializedName("aweme_id")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C835050Wia)) {
            return false;
        }
        C835050Wia c835050Wia = (C835050Wia) obj;
        return Intrinsics.areEqual(this.LIZ, c835050Wia.LIZ) && Intrinsics.areEqual(this.LIZIZ, c835050Wia.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c835050Wia.LIZJ);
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
        sb.append("PlayableOpenTestRequestBody(playable_url=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", aweme_id=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C835050Wia() {
        this(null, null, null);
    }

    public C835050Wia(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
