package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207850hQa {
    public final IMarkdownTextView LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final RecyclerView LJFF;
    public final Map<String, Object> LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1207850hQa)) {
            return false;
        }
        C1207850hQa c1207850hQa = (C1207850hQa) obj;
        return Intrinsics.areEqual(this.LIZ, c1207850hQa.LIZ) && Float.compare(this.LIZIZ, c1207850hQa.LIZIZ) == 0 && Float.compare(this.LIZJ, c1207850hQa.LIZJ) == 0 && Float.compare(this.LIZLLL, c1207850hQa.LIZLLL) == 0 && Float.compare(this.LJ, c1207850hQa.LJ) == 0 && Intrinsics.areEqual(this.LJFF, c1207850hQa.LJFF) && Intrinsics.areEqual(this.LJI, c1207850hQa.LJI) && Intrinsics.areEqual(this.LJII, c1207850hQa.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31;
        RecyclerView recyclerView = this.LJFF;
        int iHashCode2 = (iHashCode + (recyclerView == null ? 0 : recyclerView.hashCode())) * 31;
        Map<String, Object> map = this.LJI;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.LJII;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextSelectionOperationHandleExtra(view=");
        sb.append(this.LIZ);
        sb.append(", x=");
        sb.append(this.LIZIZ);
        sb.append(", y=");
        sb.append(this.LIZJ);
        sb.append(", rawX=");
        sb.append(this.LIZLLL);
        sb.append(", rawY=");
        sb.append(this.LJ);
        sb.append(", recyclerView=");
        sb.append(this.LJFF);
        sb.append(", logData=");
        sb.append(this.LJI);
        sb.append(", selectWordsSchema=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1207850hQa(IMarkdownTextView view, float f, float f2, float f3, float f4, RecyclerView recyclerView, Map<String, ? extends Object> map, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
        this.LJFF = recyclerView;
        this.LJI = map;
        this.LJII = str;
    }
}
