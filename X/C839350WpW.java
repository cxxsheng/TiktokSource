package X;

import android.graphics.drawable.Drawable;
import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WpW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C839350WpW extends DuxSelectionPanelView.SelectionItemData {
    public final Drawable LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Boolean LJII;
    public final Integer LJIIIIZZ;

    public C839350WpW() {
        this(null, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C839350WpW)) {
            return false;
        }
        C839350WpW c839350WpW = (C839350WpW) obj;
        return Intrinsics.areEqual(this.LIZLLL, c839350WpW.LIZLLL) && Intrinsics.areEqual(this.LJ, c839350WpW.LJ) && Intrinsics.areEqual(this.LJFF, c839350WpW.LJFF) && Intrinsics.areEqual(this.LJI, c839350WpW.LJI) && Intrinsics.areEqual(this.LJII, c839350WpW.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c839350WpW.LJIIIIZZ);
    }

    public final int hashCode() {
        Drawable drawable = this.LIZLLL;
        int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LJII;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LJIIIIZZ;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectionData(iconDrawable=");
        sb.append(this.LIZLLL);
        sb.append(", title=");
        sb.append(this.LJ);
        sb.append(", iconUrl=");
        sb.append(this.LJFF);
        sb.append(", desc=");
        sb.append(this.LJI);
        sb.append(", requestVipFree=");
        sb.append(this.LJII);
        sb.append(", type=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.dux.selection.DuxSelectionPanelView.SelectionItemData
    public final Drawable LIZ() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.dux.selection.DuxSelectionPanelView.SelectionItemData
    public final String LIZIZ() {
        return this.LJFF;
    }

    @Override // com.bytedance.dux.selection.DuxSelectionPanelView.SelectionItemData
    public final String LIZJ() {
        return this.LJ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C839350WpW(String str, String str2, Boolean bool, Integer num, int i) {
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 8) != 0 ? null : str2;
        bool = (i & 16) != 0 ? null : bool;
        num = (i & 32) != 0 ? null : num;
        super(null, str, null);
        this.LIZLLL = null;
        this.LJ = str;
        this.LJFF = null;
        this.LJI = str2;
        this.LJII = bool;
        this.LJIIIIZZ = num;
    }
}
