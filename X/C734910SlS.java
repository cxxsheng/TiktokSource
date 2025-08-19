package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SlS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734910SlS {
    public final C733290Siq LIZ;
    public final C735500SmP LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C734910SlS) {
            return CheckNpe.checkEqual(((C734910SlS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiStickerModel:%s,%s", LIZ());
    }

    public C734910SlS(C733290Siq uiConfig, C735500SmP bizModel) {
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(bizModel, "bizModel");
        this.LIZ = uiConfig;
        this.LIZIZ = bizModel;
    }
}
