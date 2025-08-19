package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "server支持官方群浮条新框架后删除")
/* renamed from: X.0vcC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753210vcC extends C1708580uSD {
    public final boolean b;
    public final C1753150vc6 c;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.b), this.c};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1753210vcC) {
            return CheckNpe.checkEqual(((C1753210vcC) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AggregationBarState:%s,%s", LIZLLL());
    }

    @Override // X.C1708580uSD
    public final boolean LIZ() {
        return this.b;
    }

    public C1753210vcC() {
        this(false, new C1753150vc6(0, -1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1753210vcC(boolean z, C1753150vc6 foldStatus) {
        super(z);
        Intrinsics.checkNotNullParameter(foldStatus, "foldStatus");
        this.b = z;
        this.c = foldStatus;
    }

    public static C1753210vcC LIZIZ(C1753210vcC c1753210vcC, boolean z, C1753150vc6 foldStatus, int i) {
        if ((i & 1) != 0) {
            z = c1753210vcC.b;
        }
        if ((i & 2) != 0) {
            foldStatus = c1753210vcC.c;
        }
        c1753210vcC.getClass();
        Intrinsics.checkNotNullParameter(foldStatus, "foldStatus");
        return new C1753210vcC(z, foldStatus);
    }
}
