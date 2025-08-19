package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VgD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808100VgD {

    @SerializedName("title_import_fans_jump")
    public final String LIZ;

    @SerializedName("text_import_fans_jump")
    public final String LIZIZ;

    @SerializedName("app_icon_big")
    public final C01YJ LIZJ;

    @SerializedName("vcd_auth_finish_loading_time")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C808100VgD)) {
            return false;
        }
        C808100VgD c808100VgD = (C808100VgD) obj;
        return Intrinsics.areEqual(this.LIZ, c808100VgD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c808100VgD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c808100VgD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c808100VgD.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C01YJ c01yj = this.LIZJ;
        int iHashCode2 = (iHashCode + (c01yj == null ? 0 : c01yj.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VcdV2ConfigStruct(importFansJumpTitle=");
        sb.append(this.LIZ);
        sb.append(", importFansJumpText=");
        sb.append(this.LIZIZ);
        sb.append(", appIcon=");
        sb.append(this.LIZJ);
        sb.append(", vcdAuthLoadingTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C01YJ LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public C808100VgD() {
        this("", "", null, 3000);
    }

    public C808100VgD(String importFansJumpTitle, String importFansJumpText, C01YJ c01yj, Integer num) {
        Intrinsics.checkNotNullParameter(importFansJumpTitle, "importFansJumpTitle");
        Intrinsics.checkNotNullParameter(importFansJumpText, "importFansJumpText");
        this.LIZ = importFansJumpTitle;
        this.LIZIZ = importFansJumpText;
        this.LIZJ = c01yj;
        this.LIZLLL = num;
    }
}
