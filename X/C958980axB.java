package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0axB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958980axB {

    @SerializedName("confirm_disrecommend_beyond_window")
    public final String LIZ;

    @SerializedName("confirm_disrecommend_only_window")
    public final String LIZIZ;

    @SerializedName("setting_button")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C958980axB)) {
            return false;
        }
        C958980axB c958980axB = (C958980axB) obj;
        return Intrinsics.areEqual(this.LIZ, c958980axB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c958980axB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c958980axB.LIZJ);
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
        sb.append("ABImReduceRecommendSettingData(confirmDisrecommendBeyondWindow=");
        sb.append(this.LIZ);
        sb.append(", confirmDisrecommendOnlyWindow=");
        sb.append(this.LIZIZ);
        sb.append(", settingButton=");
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

    public C958980axB() {
        this("", "", "");
    }

    public C958980axB(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
