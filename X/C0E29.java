package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E29, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E29 {
    public final C0E28 LIZ;
    public final C0E28 LIZIZ;
    public final C0E28 LIZJ;
    public final C0E2A LIZLLL;
    public final List<C0E26> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0E29) {
            return CheckNpe.checkEqual(((C0E29) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OrderListTabInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C0E29(C0E28 badgeStyle, C0E28 normalButtonStyle, C0E28 selectedButtonStyle, C0E2A indicatorStyle, List<C0E26> tabItemList) {
        Intrinsics.checkNotNullParameter(badgeStyle, "badgeStyle");
        Intrinsics.checkNotNullParameter(normalButtonStyle, "normalButtonStyle");
        Intrinsics.checkNotNullParameter(selectedButtonStyle, "selectedButtonStyle");
        Intrinsics.checkNotNullParameter(indicatorStyle, "indicatorStyle");
        Intrinsics.checkNotNullParameter(tabItemList, "tabItemList");
        this.LIZ = badgeStyle;
        this.LIZIZ = normalButtonStyle;
        this.LIZJ = selectedButtonStyle;
        this.LIZLLL = indicatorStyle;
        this.LJ = tabItemList;
    }
}
