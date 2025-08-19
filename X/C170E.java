package X;

import android.graphics.RectF;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.170E, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C170E {
    public final JSONArray LIZ;
    public final int LIZIZ;
    public final RectF LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C170E) {
            return CheckNpe.checkEqual(((C170E) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MixSeiInfo:%s,%s,%s", LIZ());
    }

    public C170E(JSONArray mixGrids, int i, RectF contentRectF) {
        Intrinsics.checkNotNullParameter(mixGrids, "mixGrids");
        Intrinsics.checkNotNullParameter(contentRectF, "contentRectF");
        this.LIZ = mixGrids;
        this.LIZIZ = i;
        this.LIZJ = contentRectF;
    }
}
