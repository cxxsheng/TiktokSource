package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FpH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406040FpH {

    @SerializedName("first_screen_read_user_behavior")
    public Boolean LIZ;

    @SerializedName("switch_tab_read_user_behavior")
    public Boolean LIZIZ;

    @SerializedName("read_user_behavior")
    public Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C406040FpH)) {
            return false;
        }
        C406040FpH c406040FpH = (C406040FpH) obj;
        return Intrinsics.areEqual(this.LIZ, c406040FpH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c406040FpH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c406040FpH.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZJ;
        return iHashCode2 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallPitayaConfig(firstScreenReadUserBehavior=");
        sb.append(this.LIZ);
        sb.append(", switchTabReadUserBehavior=");
        sb.append(this.LIZIZ);
        sb.append(", readUserBehavior=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public C406040FpH() {
        this(Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);
    }

    public C406040FpH(Boolean bool, Boolean bool2, Boolean bool3) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
    }
}
