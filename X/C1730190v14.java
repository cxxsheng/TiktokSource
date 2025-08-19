package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v14, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730190v14 {

    @SerializedName("message_id")
    public final String LIZ;

    @SerializedName("message_uuid")
    public final String LIZIZ;

    @SerializedName("from_uid")
    public final String LIZJ;

    @SerializedName("to_uid")
    public final String LIZLLL;

    @SerializedName("is_sender")
    public int LJ;

    @SerializedName("message_ext")
    public final Map<String, String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1730190v14)) {
            return false;
        }
        C1730190v14 c1730190v14 = (C1730190v14) obj;
        return Intrinsics.areEqual(this.LIZ, c1730190v14.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1730190v14.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1730190v14.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1730190v14.LIZLLL) && this.LJ == c1730190v14.LJ && Intrinsics.areEqual(this.LJFF, c1730190v14.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJ) * 31;
        Map<String, String> map = this.LJFF;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMHunterMessage(id=");
        sb.append(this.LIZ);
        sb.append(", uuid=");
        sb.append(this.LIZIZ);
        sb.append(", fromUid=");
        sb.append(this.LIZJ);
        sb.append(", toUid=");
        sb.append(this.LIZLLL);
        sb.append(", isSender=");
        sb.append(this.LJ);
        sb.append(", ext=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1730190v14() {
        this(null, null, null, null, 0, null);
    }

    public C1730190v14(String str, String str2, String str3, String str4, int i, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
        this.LJFF = map;
    }
}
