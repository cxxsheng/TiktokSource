package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cOt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014600cOt {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1014600cOt) {
            return CheckNpe.checkEqual(((C1014600cOt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeelGoodMobParams:%s,%s", LIZ());
    }

    public C1014600cOt(String enterFrom, String searchType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        this.LIZ = enterFrom;
        this.LIZIZ = searchType;
    }
}
