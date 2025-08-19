package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yq2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877110yq2 {
    public final Function0<String> LIZ;
    public final Function0<List<String>> LIZIZ;
    public final Function0<Integer> LIZJ;
    public final Function0<HashMap<String, Object>> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1877110yq2) {
            return CheckNpe.checkEqual(((C1877110yq2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PerformDynamicScriptInput:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1877110yq2(Function0<String> scriptContent, Function0<? extends List<String>> sourcePaths, Function0<Integer> minSide, Function0<? extends HashMap<String, Object>> perfInfo) {
        Intrinsics.checkNotNullParameter(scriptContent, "scriptContent");
        Intrinsics.checkNotNullParameter(sourcePaths, "sourcePaths");
        Intrinsics.checkNotNullParameter(minSide, "minSide");
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        this.LIZ = scriptContent;
        this.LIZIZ = sourcePaths;
        this.LIZJ = minSide;
        this.LIZLLL = perfInfo;
    }
}
