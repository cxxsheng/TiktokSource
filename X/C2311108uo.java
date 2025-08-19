package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08uo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2311108uo {
    public final String LIZ;
    public final Function1<View, Unit> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2311108uo) {
            return CheckNpe.checkEqual(((C2311108uo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LandscapeFragmentVM$ActionInfo:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2311108uo(String name, Function1<? super View, Unit> action) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = name;
        this.LIZIZ = action;
    }
}
