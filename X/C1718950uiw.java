package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uiw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718950uiw {

    @SerializedName("stranger_bar_enable")
    public Boolean LIZ;

    @SerializedName("refuse_btn_enable")
    public Boolean LIZIZ;

    @SerializedName("garbage_bar_enable")
    public Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1718950uiw)) {
            return false;
        }
        C1718950uiw c1718950uiw = (C1718950uiw) obj;
        return Intrinsics.areEqual(this.LIZ, c1718950uiw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1718950uiw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1718950uiw.LIZJ);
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
        sb.append("StrangerBarConfig(strangerBarEnable=");
        sb.append(this.LIZ);
        sb.append(", isRefuseBtn=");
        sb.append(this.LIZIZ);
        sb.append(", garbageBarEnable=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZIZ;
    }

    public C1718950uiw() {
        this(Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
    }

    public C1718950uiw(Boolean bool, Boolean bool2, Boolean bool3) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
    }
}
