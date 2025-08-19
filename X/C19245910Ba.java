package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19245910Ba {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("icon")
    public final String LIZIZ;

    @SerializedName("name")
    public final String LIZJ;

    @SerializedName("schema")
    public final String LIZLLL;

    @SerializedName("sublabel")
    public final String LJ;

    @SerializedName("badge")
    public final String LJFF;

    @SerializedName("badge_color")
    public final String LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniGameData(id=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", name=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", subLabel=");
        sb.append(this.LJ);
        sb.append(", badge=");
        sb.append(this.LJFF);
        sb.append(", badgeColor=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LJ;
    }

    public C19245910Ba() {
        this(null, null, null, null, null, null, null);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        String str = this.LIZ;
        int iHashCode6 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.LIZJ;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str4 = this.LJ;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        String str5 = this.LJFF;
        if (str5 != null) {
            iHashCode5 = str5.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        String str6 = this.LJI;
        if (str6 != null) {
            iHashCode6 = str6.hashCode();
        }
        return i5 + iHashCode6;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C19245910Ba.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.bean.mini_game.MiniGameData");
        C19245910Ba c19245910Ba = (C19245910Ba) obj;
        if (Intrinsics.areEqual(this.LIZ, c19245910Ba.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19245910Ba.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19245910Ba.LIZJ) && Intrinsics.areEqual(this.LJ, c19245910Ba.LJ) && Intrinsics.areEqual(this.LJFF, c19245910Ba.LJFF) && Intrinsics.areEqual(this.LJI, c19245910Ba.LJI)) {
            return true;
        }
        return false;
    }

    public C19245910Ba(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
    }
}
