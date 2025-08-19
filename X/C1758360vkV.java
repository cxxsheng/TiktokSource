package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vkV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758360vkV implements InterfaceC19675511ri {
    public final Function0<Unit> LIZ;

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageLinkedScrollIntent:%s", this.LIZ);
    }

    public C1758360vkV(Function0<Unit> finalScrollBlock) {
        Intrinsics.checkNotNullParameter(finalScrollBlock, "finalScrollBlock");
        this.LIZ = finalScrollBlock;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1758360vkV)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1758360vkV) obj).LIZ}, new Object[]{this.LIZ});
    }
}
