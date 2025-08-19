package X;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.1BOD, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BOD {

    @SerializedName("right_entrances")
    public C2208271BOc LIZ;

    @SerializedName("container_type")
    public int LIZIZ;

    @SerializedName("tab_list")
    public List<C2208231BNy> LIZJ;

    @SerializedName("land_tab")
    public String LIZLLL;

    @SerializedName("main_tab")
    public String LJ;

    @SerializedName("common")
    public JsonElement LJFF;

    public final JsonElement LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final C2208271BOc LJ() {
        return this.LIZ;
    }

    public final List<C2208231BNy> LJFF() {
        return this.LIZJ;
    }

    public C1BOD() {
        this(null, 1, new ArrayList(), null, null, null);
    }

    public final C1BOD LIZ() {
        List mutableList;
        C2208271BOc c2208271BOc = this.LIZ;
        int i = this.LIZIZ;
        List<C2208231BNy> list = this.LIZJ;
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        return new C1BOD(c2208271BOc, i, mutableList, this.LIZLLL, this.LJ, this.LJFF);
    }

    public C1BOD(C2208271BOc c2208271BOc, int i, List<C2208231BNy> list, String str, String str2, JsonElement jsonElement) {
        this.LIZ = c2208271BOc;
        this.LIZIZ = i;
        this.LIZJ = list;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = jsonElement;
    }
}
