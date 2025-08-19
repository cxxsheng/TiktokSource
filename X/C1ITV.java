package X;

import android.util.Size;
import com.ss.android.ugc.aweme.aicreation.dynamic.algorithm.CreativeAIFeatureResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ITV, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ITV {
    public List<String> LIZ;
    public C1376540lof LIZIZ;
    public C2301641EwJ LIZJ;
    public String LIZLLL;
    public List<CreativeAIFeatureResult> LJ;
    public List<C768800Tz1> LJFF;
    public C745600T6l LJI;

    public C1ITV() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1ITV) {
            return CheckNpe.checkEqual(((C1ITV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnhanceAlgorithmDagNet$EnhanceAlgorithmShareData:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1ITV(Object obj) {
        List<String> sourcePaths = CollectionsKt__CollectionsKt.emptyList();
        C1376540lof c1376540lof = new C1376540lof((Size) null, 3);
        C2301641EwJ c2301641EwJ = new C2301641EwJ(0);
        List<CreativeAIFeatureResult> tmpSubFeatureInfo = CollectionsKt__CollectionsKt.emptyList();
        List<C768800Tz1> retEnhance = CollectionsKt__CollectionsKt.emptyList();
        C745600T6l c745600T6l = new C745600T6l();
        Intrinsics.checkNotNullParameter(sourcePaths, "sourcePaths");
        Intrinsics.checkNotNullParameter(tmpSubFeatureInfo, "tmpSubFeatureInfo");
        Intrinsics.checkNotNullParameter(retEnhance, "retEnhance");
        this.LIZ = sourcePaths;
        this.LIZIZ = c1376540lof;
        this.LIZJ = c2301641EwJ;
        this.LIZLLL = "";
        this.LJ = tmpSubFeatureInfo;
        this.LJFF = retEnhance;
        this.LJI = c745600T6l;
    }
}
