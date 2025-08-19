package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12oL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19909412oL {

    @SerializedName("toast")
    public final String LIZ;

    @SerializedName("message")
    public final String LIZIZ;

    @SerializedName("prompts")
    public final String LIZJ;

    @SerializedName("popup")
    public final C19899912mo LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19909412oL)) {
            return false;
        }
        C19909412oL c19909412oL = (C19909412oL) obj;
        return Intrinsics.areEqual(this.LIZ, c19909412oL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19909412oL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19909412oL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19909412oL.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C19899912mo c19899912mo = this.LIZLLL;
        return iHashCode3 + (c19899912mo != null ? c19899912mo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrantAdRewardData(toast=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(", prompts=");
        sb.append(this.LIZJ);
        sb.append(", popup=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C19899912mo LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C19909412oL() {
        this(null, null, null, null);
    }

    public C19909412oL(String str, String str2, String str3, C19899912mo c19899912mo) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = c19899912mo;
    }
}
