package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829330WYm {

    @SerializedName("game_id")
    public final String LIZ;

    @SerializedName("icon")
    public final String LIZIZ;

    @SerializedName("name")
    public final String LIZJ;

    @SerializedName("schema")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C829330WYm)) {
            return false;
        }
        C829330WYm c829330WYm = (C829330WYm) obj;
        return Intrinsics.areEqual(this.LIZ, c829330WYm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c829330WYm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c829330WYm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c829330WYm.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadSideBarGameItem(gameId=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", name=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C829330WYm() {
        this(null, null, null, null);
    }

    public C829330WYm(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
