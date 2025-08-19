package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sp1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737120Sp1 {
    public final C733290Siq LIZ;
    public final C737130Sp2 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C737120Sp1) {
            return CheckNpe.checkEqual(((C737120Sp1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReplyStickerModel:%s,%s", LIZ());
    }

    public C737120Sp1(C733290Siq uiConfig, C737130Sp2 bizModel) {
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(bizModel, "bizModel");
        this.LIZ = uiConfig;
        this.LIZIZ = bizModel;
    }
}
