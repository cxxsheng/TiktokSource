package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.experiment.PipGuideResource;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f36, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116410f36 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZIZ;

    @SerializedName("left_button_text")
    public final String LIZJ;

    @SerializedName("right_button_text")
    public final String LIZLLL;

    @SerializedName("is_new_xiaomi_style_for_shortcut")
    public final boolean LJ;

    @SerializedName("is_use_optimize_xiaomi_install")
    public final boolean LJFF;

    @SerializedName("pip_guide_resource")
    public final PipGuideResource LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1116410f36)) {
            return false;
        }
        C1116410f36 c1116410f36 = (C1116410f36) obj;
        return Intrinsics.areEqual(this.LIZ, c1116410f36.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1116410f36.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1116410f36.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1116410f36.LIZLLL) && this.LJ == c1116410f36.LJ && this.LJFF == c1116410f36.LJFF && Intrinsics.areEqual(this.LJI, c1116410f36.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        PipGuideResource pipGuideResource = this.LJI;
        return iHashCode4 + (pipGuideResource != null ? pipGuideResource.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShortcutPermissionConfig(title=");
        sb.append(this.LIZ);
        sb.append(", description=");
        sb.append(this.LIZIZ);
        sb.append(", leftButtonText=");
        sb.append(this.LIZJ);
        sb.append(", rightButtonText=");
        sb.append(this.LIZLLL);
        sb.append(", isNewXiaomiStyleForShortcut=");
        sb.append(this.LJ);
        sb.append(", isUseOptimizeXiaomiInstall=");
        sb.append(this.LJFF);
        sb.append(", pipGuideResource=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final PipGuideResource LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final boolean LJI() {
        return this.LJFF;
    }

    public C1116410f36(String str, String str2, String str3, String str4, boolean z, boolean z2, PipGuideResource pipGuideResource) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = pipGuideResource;
    }
}
