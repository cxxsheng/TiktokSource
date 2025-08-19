package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yq1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877100yq1 {
    public final List<String> LIZ;
    public final int LIZIZ;
    public final HashMap<String, Object> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1877100yq1) {
            return CheckNpe.checkEqual(((C1877100yq1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CreativeAIScriptManager$Input:%s,%s,%s", LIZ());
    }

    public C1877100yq1(int i, HashMap perfInfo, List filePaths) {
        Intrinsics.checkNotNullParameter(filePaths, "filePaths");
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        this.LIZ = filePaths;
        this.LIZIZ = i;
        this.LIZJ = perfInfo;
    }
}
