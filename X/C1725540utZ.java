package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0utZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725540utZ {

    @SerializedName("ug_key_router_android")
    public final String LIZ;

    @SerializedName("close")
    public final boolean LIZIZ;

    @SerializedName("ignore_ug")
    public final boolean LIZJ;

    @SerializedName("schema")
    public final String LIZLLL;

    @SerializedName("track_enable")
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1725540utZ)) {
            return false;
        }
        C1725540utZ c1725540utZ = (C1725540utZ) obj;
        return Intrinsics.areEqual(this.LIZ, c1725540utZ.LIZ) && this.LIZIZ == c1725540utZ.LIZIZ && this.LIZJ == c1725540utZ.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1725540utZ.LIZLLL) && this.LJ == c1725540utZ.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str2 = this.LIZLLL;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMMangoPlusSettingsConfig(keyPath=");
        sb.append(this.LIZ);
        sb.append(", close=");
        sb.append(this.LIZIZ);
        sb.append(", ignoreUg=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", trackEnable=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public C1725540utZ() {
        this("data.activity_info.mango25_luckycards.activity_common.canshow", false, false, "sslocal://polaris/proxy?scene_key=detail&ug_activity_id=mango25_luckycards", true);
    }

    public C1725540utZ(String str, boolean z, boolean z2, String str2, boolean z3) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = str2;
        this.LJ = z3;
    }
}
