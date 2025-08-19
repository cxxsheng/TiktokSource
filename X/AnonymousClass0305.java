package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0305, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0305 {
    public final String LIZ;
    public final List<C799702xc> LIZIZ;

    public AnonymousClass0305() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0305) {
            return CheckNpe.checkEqual(((AnonymousClass0305) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AbilityFragmentConfig:%s,%s", LIZ());
    }

    public AnonymousClass0305(String identifier) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.LIZ = identifier;
        this.LIZIZ = arrayList;
    }

    public final void LIZIZ(Object obj, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZIZ.add(new C799702xc(id, obj));
    }
}
