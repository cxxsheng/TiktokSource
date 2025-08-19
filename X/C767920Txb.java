package X;

import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.ItemState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Txb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767920Txb {
    public final AbstractC767830TxS LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final CharSequence LIZLLL;
    public final boolean LJ;
    public final ItemState LJFF;
    public final float LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, Boolean.valueOf(this.LJ), this.LJFF, Float.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C767920Txb) {
            return CheckNpe.checkEqual(((C767920Txb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnifyEditorFunctionalItemSnapshot:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C767920Txb(AbstractC767830TxS id, int i, int i2, CharSequence contentDescription, boolean z, ItemState state, float f) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = id;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = contentDescription;
        this.LJ = z;
        this.LJFF = state;
        this.LJI = f;
    }
}
