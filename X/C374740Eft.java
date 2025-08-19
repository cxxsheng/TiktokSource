package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374740Eft {
    public final C374750Efu LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HangoutWidget22Action$Content:%s", this.LIZ);
    }

    public C374740Eft(C374750Efu item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.LIZ = item;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C374740Eft)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C374740Eft) obj).LIZ}, new Object[]{this.LIZ});
    }
}
