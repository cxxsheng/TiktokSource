package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Di, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21290318Di {
    public final C855190XZy LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21290318Di) {
            return CheckNpe.checkEqual(((C21290318Di) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileCoverPreviewStates:%s,%s", LIZ());
    }

    public C21290318Di(C855190XZy coverInfo, float f) {
        Intrinsics.checkNotNullParameter(coverInfo, "coverInfo");
        this.LIZ = coverInfo;
        this.LIZIZ = f;
    }
}
