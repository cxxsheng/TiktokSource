package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hiq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219170hiq {
    public final String LIZ;
    public final float LIZIZ;
    public final String LIZJ;
    public final RecyclerView LIZLLL;
    public final View LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1219170hiq)) {
            return false;
        }
        C1219170hiq c1219170hiq = (C1219170hiq) obj;
        return Intrinsics.areEqual(this.LIZ, c1219170hiq.LIZ) && Float.compare(this.LIZIZ, c1219170hiq.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c1219170hiq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1219170hiq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1219170hiq.LJ) && this.LJFF == c1219170hiq.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        RecyclerView recyclerView = this.LIZLLL;
        return ((((iHashCode2 + (recyclerView != null ? recyclerView.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChangeColorParam(startColorStr=");
        sb.append(this.LIZ);
        sb.append(", startColorFraction=");
        sb.append(this.LIZIZ);
        sb.append(", centerColorStr=");
        sb.append(this.LIZJ);
        sb.append(", recyclerView=");
        sb.append(this.LIZLLL);
        sb.append(", itemView=");
        sb.append(this.LJ);
        sb.append(", needCalculateViewHeight=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1219170hiq(String startColorStr, String str, RecyclerView recyclerView, View itemView, boolean z) {
        Intrinsics.checkNotNullParameter(startColorStr, "startColorStr");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = startColorStr;
        this.LIZIZ = 0.0f;
        this.LIZJ = str;
        this.LIZLLL = recyclerView;
        this.LJ = itemView;
        this.LJFF = z;
    }
}
