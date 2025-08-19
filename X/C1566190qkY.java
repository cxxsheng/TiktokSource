package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qkY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566190qkY {
    public final C1566250qke LIZ;
    public final String LIZIZ;
    public final Map<String, Object> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1566190qkY) {
            return CheckNpe.checkEqual(((C1566190qkY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdLynxCardLogModel:%s,%s,%s", LIZ());
    }

    public C1566190qkY(C1566250qke baseLogModel, String refer, Map<String, Object> adExtraData) {
        Intrinsics.checkNotNullParameter(baseLogModel, "baseLogModel");
        Intrinsics.checkNotNullParameter(refer, "refer");
        Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
        this.LIZ = baseLogModel;
        this.LIZIZ = refer;
        this.LIZJ = adExtraData;
    }
}
