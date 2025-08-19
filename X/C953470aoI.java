package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aoI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953470aoI<TYPE, BEAN> {
    public final List<C953460aoH<TYPE, BEAN>> LIZ;
    public final List<TYPE> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C953470aoI) {
            return CheckNpe.checkEqual(((C953470aoI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CompareResult:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C953470aoI(List<C953460aoH<TYPE, BEAN>> willLoadItem, List<? extends TYPE> remove) {
        Intrinsics.checkNotNullParameter(willLoadItem, "willLoadItem");
        Intrinsics.checkNotNullParameter(remove, "remove");
        this.LIZ = willLoadItem;
        this.LIZIZ = remove;
    }
}
