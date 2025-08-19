package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19245710Ay implements C10CR {

    @SerializedName("game_id")
    public final String LIZ;

    @SerializedName("icon")
    public final String LIZIZ;

    @SerializedName("name")
    public final String LIZJ;

    @SerializedName("schema")
    public final String LIZLLL;

    @SerializedName("player_count")
    public final long LJ;

    @SerializedName("recommend_reason")
    public final String LJFF;
    public boolean LJI;

    @Override // X.C10CR
    public final void LIZ() {
        this.LJI = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19245710Ay)) {
            return false;
        }
        C19245710Ay c19245710Ay = (C19245710Ay) obj;
        return Intrinsics.areEqual(this.LIZ, c19245710Ay.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19245710Ay.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19245710Ay.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19245710Ay.LIZLLL) && this.LJ == c19245710Ay.LJ && Intrinsics.areEqual(this.LJFF, c19245710Ay.LJFF) && this.LJI == c19245710Ay.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = str4 == null ? 0 : str4.hashCode();
        long j = this.LJ;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str5 = this.LJFF;
        return ((i + (str5 != null ? str5.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkyLightGame(gameId=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", name=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", player_count=");
        sb.append(this.LJ);
        sb.append(", recommendReason=");
        sb.append(this.LJFF);
        sb.append(", isMobbed=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C10CR
    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final long LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LIZLLL;
    }

    public C19245710Ay() {
        this(null, null, null, null, 0L, null, false);
    }

    public C19245710Ay(String str, String str2, String str3, String str4, long j, String str5, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = j;
        this.LJFF = str5;
        this.LJI = z;
    }
}
