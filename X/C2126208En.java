package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08En, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2126208En {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("black_list")
    public final List<String> LIZIZ;

    @SerializedName("sampling_list")
    public final List<Pair<String, Integer>> LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2126208En) {
            return CheckNpe.checkEqual(((C2126208En) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadPageLoadMobDelegateSamplingConfig:%s,%s,%s", LIZJ());
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final List<Pair<String, Integer>> LIZLLL() {
        return this.LIZJ;
    }

    public C2126208En() {
        this(0, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C2126208En(int i, List<String> blackList, List<Pair<String, Integer>> samplingList) {
        Intrinsics.checkNotNullParameter(blackList, "blackList");
        Intrinsics.checkNotNullParameter(samplingList, "samplingList");
        this.LIZ = i;
        this.LIZIZ = blackList;
        this.LIZJ = samplingList;
    }
}
