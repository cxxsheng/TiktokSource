package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701010RUy {
    public final List<C700880RUl> LIZ;
    public final List<AbstractC1373880lkN<C700880RUl>> LIZIZ;

    public C701010RUy() {
        this(0);
    }

    public static C701010RUy LIZ(List effectStates, List changedDataList) {
        Intrinsics.checkNotNullParameter(effectStates, "effectStates");
        Intrinsics.checkNotNullParameter(changedDataList, "changedDataList");
        return new C701010RUy(effectStates, changedDataList);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C701010RUy) {
            return CheckNpe.checkEqual(((C701010RUy) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CXBeautyEffectState:%s,%s", LIZIZ());
    }

    public /* synthetic */ C701010RUy(int i) {
        this(new ArrayList(), new ArrayList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C701010RUy(List<C700880RUl> effectStates, List<? extends AbstractC1373880lkN<C700880RUl>> changedDataList) {
        Intrinsics.checkNotNullParameter(effectStates, "effectStates");
        Intrinsics.checkNotNullParameter(changedDataList, "changedDataList");
        this.LIZ = effectStates;
        this.LIZIZ = changedDataList;
    }
}
