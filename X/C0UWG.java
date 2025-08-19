package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0UWG, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UWG {
    public final int LIZ;
    public boolean LIZIZ;
    public final List<Integer> LIZJ;

    public C0UWG() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UWG) {
            return CheckNpe.checkEqual(((C0UWG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EmojiReader$InnerNode:%s,%s,%s", LIZ());
    }

    public C0UWG(int i) {
        ArrayList arrayList = new ArrayList();
        this.LIZ = i;
        this.LIZIZ = false;
        this.LIZJ = arrayList;
    }
}
