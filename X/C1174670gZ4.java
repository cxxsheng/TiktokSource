package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gZ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174670gZ4 {

    @SerializedName("action_type")
    public String LIZ;

    @SerializedName("schema")
    public String LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZJ;

    @SerializedName("icon_struct")
    public C964810b6a LIZLLL;

    @SerializedName("text_struct")
    public C1174680gZ5 LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1174670gZ4)) {
            return false;
        }
        C1174670gZ4 c1174670gZ4 = (C1174670gZ4) obj;
        return Intrinsics.areEqual(this.LIZ, c1174670gZ4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1174670gZ4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1174670gZ4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1174670gZ4.LIZLLL) && Intrinsics.areEqual(this.LJ, c1174670gZ4.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C964810b6a c964810b6a = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c964810b6a == null ? 0 : c964810b6a.hashCode())) * 31;
        C1174680gZ5 c1174680gZ5 = this.LJ;
        return iHashCode4 + (c1174680gZ5 != null ? c1174680gZ5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionExtra(actionType=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(", iconStruct=");
        sb.append(this.LIZLLL);
        sb.append(", textStruct=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final C964810b6a LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final C1174680gZ5 LIZLLL() {
        return this.LJ;
    }

    public C1174670gZ4() {
        this(null, null, null, null, null);
    }

    public C1174670gZ4(String str, String str2, String str3, C964810b6a c964810b6a, C1174680gZ5 c1174680gZ5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = c964810b6a;
        this.LJ = c1174680gZ5;
    }
}
