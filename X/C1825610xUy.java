package X;

import android.view.ViewGroup;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825610xUy<VH> {
    public final Function1<ViewGroup, VH> LIZ;
    public final Function1<Integer, Boolean> LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1825610xUy) {
            return CheckNpe.checkEqual(((C1825610xUy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerAdapterManager$HolderCreator:%s,%s,%s", LIZ());
    }

    public C1825610xUy(int i, Function1 factory, Function1 typeMatcher) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(typeMatcher, "typeMatcher");
        this.LIZ = factory;
        this.LIZIZ = typeMatcher;
        this.LIZJ = i;
    }
}
