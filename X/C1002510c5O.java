package X;

import com.ss.android.ugc.aweme.basic.utils.NLynxShotScene;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c5O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002510c5O {
    public final NLynxShotScene LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1002510c5O) {
            return CheckNpe.checkEqual(((C1002510c5O) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NLynxShotHelper$DiamondPrintTaskData:%s,%s,%s", LIZ());
    }

    public C1002510c5O(NLynxShotScene scene, String dataKey, String fileName) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(dataKey, "dataKey");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.LIZ = scene;
        this.LIZIZ = dataKey;
        this.LIZJ = fileName;
    }
}
