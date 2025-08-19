package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C725640SRr {
    public final Function0<C0SIQ> LIZ;
    public final Function1<C0SIQ, InterfaceC725630SRq> LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final List<InterfaceC725670SRu> LIZLLL;
    public final List<C0SJQ> LJ;

    public C725640SRr() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C725640SRr) {
            return CheckNpe.checkEqual(((C725640SRr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AudioPlayApi$Config:%s,%s,%s,%s,%s", LIZ());
    }

    public C725640SRr(Function0 currentPlayStrategyType, Function1 generatePlayStrategy, Function0 autoSwitch2First) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Intrinsics.checkNotNullParameter(currentPlayStrategyType, "currentPlayStrategyType");
        Intrinsics.checkNotNullParameter(generatePlayStrategy, "generatePlayStrategy");
        Intrinsics.checkNotNullParameter(autoSwitch2First, "autoSwitch2First");
        this.LIZ = currentPlayStrategyType;
        this.LIZIZ = generatePlayStrategy;
        this.LIZJ = autoSwitch2First;
        this.LIZLLL = arrayList;
        this.LJ = arrayList2;
    }
}
