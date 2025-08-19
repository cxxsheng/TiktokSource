package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023170cci {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public /* synthetic */ C1023170cci() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1023170cci) {
            return CheckNpe.checkEqual(((C1023170cci) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BgData:%s,%s,%s,%s", LIZ());
    }

    public C1023170cci(String bgColor, String textColor, String bgImageId, boolean z) {
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        Intrinsics.checkNotNullParameter(bgImageId, "bgImageId");
        this.LIZ = bgColor;
        this.LIZIZ = textColor;
        this.LIZJ = bgImageId;
        this.LIZLLL = z;
    }
}
