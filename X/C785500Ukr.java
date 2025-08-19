package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ukr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785500Ukr {
    public static final /* synthetic */ int LJII = 0;

    @SerializedName("type")
    public String LIZ;

    @SerializedName("coordinates")
    public List<? extends List<? extends List<? extends List<Double>>>> LIZIZ;
    public final List<Pair<Double, Double>> LIZJ;
    public double LIZLLL;
    public double LJ;
    public double LJFF;
    public double LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C785500Ukr)) {
            return false;
        }
        C785500Ukr c785500Ukr = (C785500Ukr) obj;
        return Intrinsics.areEqual(this.LIZ, c785500Ukr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c785500Ukr.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<? extends List<? extends List<? extends List<Double>>>> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AoiData(type=");
        sb.append(this.LIZ);
        sb.append(", coordinates=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<List<List<List<Double>>>> LIZ() {
        return this.LIZIZ;
    }

    public C785500Ukr() {
        this("", null);
    }

    public final boolean LIZIZ() {
        if (Intrinsics.areEqual(this.LIZ, "MultiPolygon") && (!this.LIZJ.isEmpty())) {
            return true;
        }
        return false;
    }

    public C785500Ukr(String str, List<? extends List<? extends List<? extends List<Double>>>> list) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = new ArrayList();
        this.LIZLLL = Double.MAX_VALUE;
        this.LJ = Double.MAX_VALUE;
        this.LJFF = Double.MIN_VALUE;
        this.LJI = Double.MIN_VALUE;
    }
}
