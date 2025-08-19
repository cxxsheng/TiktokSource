package X;

import com.ss.android.ugc.aweme.aicreation.dynamic.algorithm.CreativeAIFeatureResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yq7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877160yq7 {
    public final Function1<List<CreativeAIFeatureResult>, Unit> LIZ;
    public final Function1<List<C768800Tz1>, Unit> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1877160yq7) {
            return CheckNpe.checkEqual(((C1877160yq7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PerformDynamicScriptOutput:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1877160yq7(Function1<? super List<CreativeAIFeatureResult>, Unit> onFeatureInfo, Function1<? super List<C768800Tz1>, Unit> result) {
        Intrinsics.checkNotNullParameter(onFeatureInfo, "onFeatureInfo");
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = onFeatureInfo;
        this.LIZIZ = result;
    }
}
