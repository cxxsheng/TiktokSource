package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.editor.components.album.data.model.MediaItem;
import com.ss.ugc.android.editor.components.album.selector.viewmodel.MaterialSelectedState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ASy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184051ASy {
    public final C1AT5 LIZ;
    public final C568730MCe LIZIZ;
    public final C568730MCe LIZJ;
    public final int LIZLLL;
    public final Function2<List<MediaItem>, Integer, Unit> LJ;
    public final Function2<List<MediaItem>, Integer, Unit> LJFF;
    public final Function4<ViewGroup, Integer, Function1<? super Integer, Unit>, Function1<? super Integer, Unit>, RecyclerView.ViewHolder> LJI;
    public final Function4<RecyclerView.ViewHolder, Integer, MediaItem, MaterialSelectedState, Unit> LJII;

    public C2184051ASy() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2184051ASy)) {
            return false;
        }
        C2184051ASy c2184051ASy = (C2184051ASy) obj;
        return Intrinsics.areEqual(this.LIZ, c2184051ASy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2184051ASy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2184051ASy.LIZJ) && this.LIZLLL == c2184051ASy.LIZLLL && Intrinsics.areEqual(this.LJ, c2184051ASy.LJ) && Intrinsics.areEqual(this.LJFF, c2184051ASy.LJFF) && Intrinsics.areEqual(this.LJI, c2184051ASy.LJI) && Intrinsics.areEqual(this.LJII, c2184051ASy.LJII);
    }

    public final int hashCode() {
        C1AT5 c1at5 = this.LIZ;
        int iHashCode = (c1at5 == null ? 0 : c1at5.hashCode()) * 31;
        C568730MCe c568730MCe = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c568730MCe == null ? 0 : c568730MCe.hashCode())) * 31;
        C568730MCe c568730MCe2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (c568730MCe2 == null ? 0 : c568730MCe2.hashCode())) * 31) + this.LIZLLL) * 31;
        Function2<List<MediaItem>, Integer, Unit> function2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function2<List<MediaItem>, Integer, Unit> function22 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (function22 == null ? 0 : function22.hashCode())) * 31;
        Function4<ViewGroup, Integer, Function1<? super Integer, Unit>, Function1<? super Integer, Unit>, RecyclerView.ViewHolder> function4 = this.LJI;
        int iHashCode6 = (iHashCode5 + (function4 == null ? 0 : function4.hashCode())) * 31;
        Function4<RecyclerView.ViewHolder, Integer, MediaItem, MaterialSelectedState, Unit> function42 = this.LJII;
        return iHashCode6 + (function42 != null ? function42.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialListViewConfig(materialViewHolderConfig=");
        sb.append(this.LIZ);
        sb.append(", imageQueryParams=");
        sb.append(this.LIZIZ);
        sb.append(", videoQueryParams=");
        sb.append(this.LIZJ);
        sb.append(", listSpanCount=");
        sb.append(this.LIZLLL);
        sb.append(", itemClickListener=");
        sb.append(this.LJ);
        sb.append(", selectorClickListener=");
        sb.append(this.LJFF);
        sb.append(", createViewHolder=");
        sb.append(this.LJI);
        sb.append(", bindViewHolder=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2184051ASy(C1AT5 c1at5, Function2 function2, Function2 function22) {
        this.LIZ = c1at5;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = 4;
        this.LJ = function2;
        this.LJFF = function22;
        this.LJI = null;
        this.LJII = null;
    }
}
