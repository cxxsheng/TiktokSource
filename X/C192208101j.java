package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.101j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192208101j {

    @SerializedName("left_sidebar")
    public final C192207101i LIZ;

    @SerializedName("setting_page")
    public final C192207101i LIZIZ;

    @SerializedName("about_douyin")
    public final C192207101i LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C192208101j)) {
            return false;
        }
        C192208101j c192208101j = (C192208101j) obj;
        return Intrinsics.areEqual(this.LIZ, c192208101j.LIZ) && Intrinsics.areEqual(this.LIZIZ, c192208101j.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c192208101j.LIZJ);
    }

    public final int hashCode() {
        C192207101i c192207101i = this.LIZ;
        int iHashCode = (c192207101i == null ? 0 : c192207101i.hashCode()) * 31;
        C192207101i c192207101i2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c192207101i2 == null ? 0 : c192207101i2.hashCode())) * 31;
        C192207101i c192207101i3 = this.LIZJ;
        return iHashCode2 + (c192207101i3 != null ? c192207101i3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateDotFrequencyConfigs(leftSideBarConfig=");
        sb.append(this.LIZ);
        sb.append(", settingPageConfig=");
        sb.append(this.LIZIZ);
        sb.append(", aboutAmeConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C192207101i LIZ() {
        return this.LIZJ;
    }

    public final C192207101i LIZIZ() {
        return this.LIZ;
    }

    public final C192207101i LIZJ() {
        return this.LIZIZ;
    }

    public C192208101j() {
        this(new C192207101i(3, null), new C192207101i(3, new C192206101h(3, 604800)), new C192207101i(3, new C192206101h(3, 604800)));
    }

    public final boolean LIZLLL() {
        C192207101i c192207101i;
        C192207101i c192207101i2;
        C192207101i c192207101i3 = this.LIZ;
        if (c192207101i3 != null && c192207101i3.LIZJ() && (c192207101i = this.LIZIZ) != null && c192207101i.LIZJ() && (c192207101i2 = this.LIZJ) != null && c192207101i2.LIZJ()) {
            return true;
        }
        return false;
    }

    public C192208101j(C192207101i c192207101i, C192207101i c192207101i2, C192207101i c192207101i3) {
        this.LIZ = c192207101i;
        this.LIZIZ = c192207101i2;
        this.LIZJ = c192207101i3;
    }
}
