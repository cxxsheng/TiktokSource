package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967760bBL {

    @SerializedName("micro_app_id")
    public final String LIZ;

    @SerializedName("channel")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967760bBL)) {
            return false;
        }
        C967760bBL c967760bBL = (C967760bBL) obj;
        return Intrinsics.areEqual(this.LIZ, c967760bBL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967760bBL.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPermissionCheckRequest(microAppId=");
        sb.append(this.LIZ);
        sb.append(", channel=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C967760bBL() {
        this(null, null);
    }

    public C967760bBL(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
