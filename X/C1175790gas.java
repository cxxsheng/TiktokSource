package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gas, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175790gas {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchTabChangeEvent:%s", this.LIZ);
    }

    public C1175790gas(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.LIZ = tabType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1175790gas)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1175790gas) obj).LIZ}, new Object[]{this.LIZ});
    }
}
