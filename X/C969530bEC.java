package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969530bEC implements InterfaceC966000b8V {

    @SerializedName("end_ratio")
    public final Float LIZ;

    @SerializedName("hp_top_bar_ui_config")
    public final C969540bED LIZIZ;

    @SerializedName("bottom_config")
    public final C1FK9 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969530bEC)) {
            return false;
        }
        C969530bEC c969530bEC = (C969530bEC) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c969530bEC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c969530bEC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c969530bEC.LIZJ);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        C969540bED c969540bED = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c969540bED == null ? 0 : c969540bED.hashCode())) * 31;
        C1FK9 c1fk9 = this.LIZJ;
        return iHashCode2 + (c1fk9 != null ? c1fk9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomePageUIConfigItem(endRatio=");
        sb.append(this.LIZ);
        sb.append(", hpTopBarUiConfig=");
        sb.append(this.LIZIZ);
        sb.append(", bottomConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1FK9 LIZ() {
        return this.LIZJ;
    }

    public final Float LIZIZ() {
        return this.LIZ;
    }

    public final C969540bED LIZJ() {
        return this.LIZIZ;
    }

    public C969530bEC() {
        this(null, null, null);
    }

    @Override // X.InterfaceC966000b8V
    public final boolean isValid() {
        C969540bED c969540bED = this.LIZIZ;
        if (c969540bED == null) {
            return C965990b8U.LIZ(this.LIZ, this.LIZJ);
        }
        return C965990b8U.LIZ(this.LIZ, c969540bED, this.LIZJ);
    }

    public C969530bEC(Float f, C969540bED c969540bED, C1FK9 c1fk9) {
        this.LIZ = f;
        this.LIZIZ = c969540bED;
        this.LIZJ = c1fk9;
    }
}
