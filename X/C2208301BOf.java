package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.1BOf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208301BOf {

    @SerializedName("timestamp")
    public final Long LIZ;

    @SerializedName("isEditedTabs")
    public Boolean LIZIZ;

    @SerializedName("isEditedBottomTabs")
    public Boolean LIZJ;

    @SerializedName("replaceTabs")
    public final String LIZLLL;

    @SerializedName("list")
    public final List<C1BOY> LJ;
    public transient List<C1BOY> LJFF;
    public transient List<C1BOY> LJI;

    @SerializedName("edit_pre_tabs")
    public final List<C1BOY> LJII;

    @SerializedName("edit_record_list")
    public final List<String> LJIIIIZZ;

    public final List<String> LIZ() {
        return this.LJIIIIZZ;
    }

    public final List<C1BOY> LIZIZ() {
        return this.LJ;
    }

    public final List<C1BOY> LIZJ() {
        return this.LJII;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final Long LJ() {
        return this.LIZ;
    }

    public final Boolean LJFF() {
        return this.LIZJ;
    }

    public final Boolean LJI() {
        return this.LIZIZ;
    }

    public C2208301BOf() {
        this(0L, Boolean.FALSE, Boolean.FALSE, null, null, null, null, null, null);
    }

    public final void LJII(Boolean bool) {
        this.LIZIZ = bool;
    }

    public C2208301BOf(Long l, Boolean bool, Boolean bool2, String str, List<C1BOY> list, List<C1BOY> list2, List<C1BOY> list3, List<C1BOY> list4, List<String> list5) {
        this.LIZ = l;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = str;
        this.LJ = list;
        this.LJFF = list2;
        this.LJI = list3;
        this.LJII = list4;
        this.LJIIIIZZ = list5;
    }
}
