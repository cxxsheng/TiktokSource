package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TM5, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TM5 {

    @SerializedName("tab_name")
    public final String LIZ;

    @SerializedName("category_name")
    public final String LIZIZ;

    @SerializedName("category_diy")
    public final boolean LIZJ;

    @SerializedName("name_array")
    public final List<String> LIZLLL;

    @SerializedName("value_array")
    public final List<Integer> LJ;

    @SerializedName("style_id")
    public final String LJFF;

    @SerializedName("style_name")
    public final String LJI;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0TM5) {
            return CheckNpe.checkEqual(((C0TM5) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BeautifyUesTabInfo:%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public final List<Integer> LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LJI;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public C0TM5() {
        this("", "", false, new ArrayList(), new ArrayList(), "", "");
    }

    public C0TM5(String tabName, String categoryName, boolean z, List<String> parentNameList, List<Integer> parentValueList, String styleId, String styleName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(parentNameList, "parentNameList");
        Intrinsics.checkNotNullParameter(parentValueList, "parentValueList");
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(styleName, "styleName");
        this.LIZ = tabName;
        this.LIZIZ = categoryName;
        this.LIZJ = z;
        this.LIZLLL = parentNameList;
        this.LJ = parentValueList;
        this.LJFF = styleId;
        this.LJI = styleName;
    }
}
