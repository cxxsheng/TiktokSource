package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cn7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328260Cn7 {

    @SerializedName("popup_url")
    public final String LIZ;

    @SerializedName("jump_url")
    public final String LIZIZ;

    @SerializedName("popup_key")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C328260Cn7)) {
            return false;
        }
        C328260Cn7 c328260Cn7 = (C328260Cn7) obj;
        return Intrinsics.areEqual(this.LIZ, c328260Cn7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c328260Cn7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c328260Cn7.LIZJ);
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
        sb.append("PopUpControl(popupUrl=");
        sb.append(this.LIZ);
        sb.append(", jumpUrl=");
        sb.append(this.LIZIZ);
        sb.append(", popupKey=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C328260Cn7() {
        this(null, null, null);
    }

    public C328260Cn7(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
