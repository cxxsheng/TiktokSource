package X;

import android.graphics.Rect;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Txu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768110Txu {
    public final Rect LIZ;
    public final HashMap<String, Object> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C768110Txu) {
            return CheckNpe.checkEqual(((C768110Txu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIEnhanceRequestInput:%s,%s", LIZ());
    }

    public C768110Txu(Rect surfaceRect, HashMap<String, Object> perfInfo) {
        Intrinsics.checkNotNullParameter(surfaceRect, "surfaceRect");
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        this.LIZ = surfaceRect;
        this.LIZIZ = perfInfo;
    }
}
