package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0csE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032790csE {
    public final Object LIZ;
    public final Function3<Object, RecyclerView.ViewHolder, Integer, Unit> LIZIZ;

    public C1032790csE() {
        this(null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1032790csE)) {
            return false;
        }
        C1032790csE c1032790csE = (C1032790csE) obj;
        return Intrinsics.areEqual(this.LIZ, c1032790csE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1032790csE.LIZIZ);
    }

    public final int hashCode() {
        Object obj = this.LIZ;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Function3<Object, RecyclerView.ViewHolder, Integer, Unit> function3 = this.LIZIZ;
        return iHashCode + (function3 != null ? function3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PayLoadParam(payLoad=");
        sb.append(this.LIZ);
        sb.append(", updateAction=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1032790csE(Function3 function3, int i) {
        function3 = (i & 2) != 0 ? null : function3;
        this.LIZ = null;
        this.LIZIZ = function3;
    }
}
