package X;

import android.view.ViewGroup;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xXx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827460xXx<VH> {
    public final Function1<ViewGroup, VH> LIZ;
    public final Function2<Integer, List<InterfaceC1829040xaV>, Boolean> LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1827460xXx) {
            return CheckNpe.checkEqual(((C1827460xXx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RedPacketAdapterManager$HolderCreator:%s,%s,%s", LIZ());
    }

    public C1827460xXx(int i, Function2 matcher, Function1 factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        this.LIZ = factory;
        this.LIZIZ = matcher;
        this.LIZJ = i;
    }
}
