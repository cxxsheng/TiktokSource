package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1788930wXo {
    public final String LIZ;
    public List<C1760210vnU> LIZIZ;
    public int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1788930wXo) {
            return CheckNpe.checkEqual(((C1788930wXo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ColorRingUser:%s,%s,%s", LIZ());
    }

    public C1788930wXo(String uid, List<C1760210vnU> itemList, int i) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.LIZ = uid;
        this.LIZIZ = itemList;
        this.LIZJ = i;
    }
}
