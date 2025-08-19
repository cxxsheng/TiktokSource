package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18F3, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18F3 {

    @SerializedName("popup_type")
    public final String LIZ;

    @SerializedName("popup_info")
    public final C1421580mzJ LIZIZ;

    @SerializedName("dialog_frequency_control")
    public final C18F2 LIZJ;

    @SerializedName("is_edited")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18F3)) {
            return false;
        }
        C18F3 c18f3 = (C18F3) obj;
        return Intrinsics.areEqual(this.LIZ, c18f3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18f3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18f3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c18f3.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1421580mzJ c1421580mzJ = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1421580mzJ == null ? 0 : c1421580mzJ.hashCode())) * 31;
        C18F2 c18f2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c18f2 == null ? 0 : c18f2.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyBagPopupData(popupType=");
        sb.append(this.LIZ);
        sb.append(", popupInfo=");
        sb.append(this.LIZIZ);
        sb.append(", popupFrequency=");
        sb.append(this.LIZJ);
        sb.append(", settingIsEdited=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C18F2 LIZ() {
        return this.LIZJ;
    }

    public final C1421580mzJ LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Boolean LIZLLL() {
        return this.LIZLLL;
    }

    public C18F3() {
        this(null, null, null, null);
    }

    public C18F3(String str, C1421580mzJ c1421580mzJ, C18F2 c18f2, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = c1421580mzJ;
        this.LIZJ = c18f2;
        this.LIZLLL = bool;
    }
}
