package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iy6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C487950Iy6 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C487950Iy6) {
            return CheckNpe.checkEqual(((C487950Iy6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PayCheckRequester$PayParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C487950Iy6(String appId, String roomId, String orderId, String diamonds, String tags) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(diamonds, "diamonds");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.LIZ = appId;
        this.LIZIZ = roomId;
        this.LIZJ = orderId;
        this.LIZLLL = diamonds;
        this.LJ = tags;
    }
}
