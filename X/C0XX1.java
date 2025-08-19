package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XX1, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XX1 {

    @SerializedName("panel_type")
    public final int LIZ;

    @SerializedName("panel_title")
    public final String LIZIZ;

    @SerializedName("panel_icon_url")
    public final C0XX0 LIZJ;

    @SerializedName("modules")
    public final List<C854340XWr> LIZLLL;

    @SerializedName("guide_tips")
    public final C854550XXm LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XX1)) {
            return false;
        }
        C0XX1 c0xx1 = (C0XX1) obj;
        return this.LIZ == c0xx1.LIZ && Intrinsics.areEqual(this.LIZIZ, c0xx1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0xx1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0xx1.LIZLLL) && Intrinsics.areEqual(this.LJ, c0xx1.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        C0XX0 c0xx0 = this.LIZJ;
        int iHashCode2 = (iHashCode + (c0xx0 == null ? 0 : c0xx0.hashCode())) * 31;
        List<C854340XWr> list = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        C854550XXm c854550XXm = this.LJ;
        return iHashCode3 + (c854550XXm != null ? c854550XXm.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomePageControllerBean(panelType=");
        sb.append(this.LIZ);
        sb.append(", panelTitle=");
        sb.append(this.LIZIZ);
        sb.append(", panelIcon=");
        sb.append(this.LIZJ);
        sb.append(", modules=");
        sb.append(this.LIZLLL);
        sb.append(", guideTips=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C854550XXm LIZ() {
        return this.LJ;
    }

    public final List<C854340XWr> LIZIZ() {
        return this.LIZLLL;
    }

    public final C0XX0 LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public C0XX1() {
        this(0, "模式选择", null, null, null);
    }

    public C0XX1(int i, String panelTitle, C0XX0 c0xx0, List<C854340XWr> list, C854550XXm c854550XXm) {
        Intrinsics.checkNotNullParameter(panelTitle, "panelTitle");
        this.LIZ = i;
        this.LIZIZ = panelTitle;
        this.LIZJ = c0xx0;
        this.LIZLLL = list;
        this.LJ = c854550XXm;
    }
}
