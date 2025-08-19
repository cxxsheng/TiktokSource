package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UbR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779660UbR {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("config")
    public final List<String> LIZIZ;

    @SerializedName("count_down")
    public final boolean LIZJ;

    @SerializedName("count_time")
    public final int LIZLLL;

    @SerializedName("strategy_never_clicked")
    public final boolean LJ;

    @SerializedName("strategy_only_once")
    public final boolean LJFF;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C779660UbR) {
            return CheckNpe.checkEqual(((C779660UbR) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LivePreviewEndLiveCardConfig:%s,%s,%s,%s,%s,%s", LJ());
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final boolean LJI() {
        return this.LJFF;
    }

    public C779660UbR() {
        this(false, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot-live_cell", "homepage_tablive-live_cell"}), false, 5, false, false);
    }

    public C779660UbR(boolean z, List<String> config, boolean z2, int i, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = z;
        this.LIZIZ = config;
        this.LIZJ = z2;
        this.LIZLLL = i;
        this.LJ = z3;
        this.LJFF = z4;
    }
}
