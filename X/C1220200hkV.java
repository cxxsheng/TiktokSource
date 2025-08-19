package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;

/* renamed from: X.0hkV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220200hkV {
    public int LIZ;
    public final ArrayList<RecyclerView.ViewHolder> LIZIZ;

    public C1220200hkV() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1220200hkV) {
            return CheckNpe.checkEqual(((C1220200hkV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECSearchRecycledViewPool$InnerScrapData:%s,%s", LIZ());
    }

    public C1220200hkV(Object obj) {
        ArrayList<RecyclerView.ViewHolder> arrayList = new ArrayList<>(5);
        this.LIZ = 5;
        this.LIZIZ = arrayList;
    }
}
