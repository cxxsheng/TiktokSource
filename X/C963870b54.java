package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b54, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963870b54 {

    @SerializedName("enable_filter_panel")
    public final Boolean LIZ;

    @SerializedName("official_cell_management_use_text")
    public final boolean LIZIZ;

    @SerializedName("official_cell_management_use_icon")
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963870b54)) {
            return false;
        }
        C963870b54 c963870b54 = (C963870b54) obj;
        return Intrinsics.areEqual(this.LIZ, c963870b54.LIZ) && this.LIZIZ == c963870b54.LIZIZ && this.LIZJ == c963870b54.LIZJ;
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        return ((((bool == null ? 0 : bool.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralNoticeFilterOptimizeSettingsObject(enable=");
        sb.append(this.LIZ);
        sb.append(", officialCellManagementUseText=");
        sb.append(this.LIZIZ);
        sb.append(", officialCellManagementUseIcon=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C963870b54() {
        this(Boolean.FALSE, false, false);
    }

    public C963870b54(Boolean bool, boolean z, boolean z2) {
        this.LIZ = bool;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
