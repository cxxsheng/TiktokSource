package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FuM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325911FuM {
    public final C2325811FuC LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2325911FuM) {
            return CheckNpe.checkEqual(((C2325911FuM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetNativeTextInfoWrapper:%s,%s,%s", LIZ());
    }

    public C2325911FuM(C2325811FuC textInfo, String cardId, int i) {
        Intrinsics.checkNotNullParameter(textInfo, "textInfo");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        this.LIZ = textInfo;
        this.LIZIZ = cardId;
        this.LIZJ = i;
    }
}
