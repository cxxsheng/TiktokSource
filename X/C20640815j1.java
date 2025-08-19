package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15j1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20640815j1 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20640815j1) {
            return CheckNpe.checkEqual(((C20640815j1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IBottom2TabReplaceAbility$Params:%s,%s,%s", LIZ());
    }

    public C20640815j1(String enterFrom, String enterMethod, String tabID) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabID, "tabID");
        this.LIZ = enterFrom;
        this.LIZIZ = enterMethod;
        this.LIZJ = tabID;
    }
}
