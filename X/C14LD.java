package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.14LD, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14LD {

    @SerializedName("follow_tab_info")
    public C1D7I LIZ;

    @SerializedName("friend_tab_info")
    public C205105157k LIZIZ;

    @SerializedName("follow_tab_new_item_Info_struct")
    public C2200651Axo LIZJ;

    @SerializedName("follow_tab_new_room_Info_struct")
    public C1919780zwr LIZLLL;

    @SerializedName("follow_tab_new_item_info_list")
    public List<C2200651Axo> LJ;

    @SerializedName("duoshan_discovery_tab_info")
    public C968820bD3 LJFF;

    public final C968820bD3 LIZ() {
        return this.LJFF;
    }

    public final C205105157k LIZIZ() {
        return this.LIZIZ;
    }

    public final C1D7I LIZJ() {
        return this.LIZ;
    }

    public final C2200651Axo LIZLLL() {
        return this.LIZJ;
    }

    public final List<C2200651Axo> LJ() {
        return this.LJ;
    }

    public final C1919780zwr LJFF() {
        return this.LIZLLL;
    }

    public C14LD(C1D7I c1d7i) {
        this(c1d7i, null, null, null, null, null);
    }

    public C14LD(C1D7I c1d7i, C205105157k c205105157k) {
        this(c1d7i, c205105157k, null, null, null, null);
    }

    public C14LD(C1D7I c1d7i, C205105157k c205105157k, C2200651Axo c2200651Axo) {
        this(c1d7i, c205105157k, c2200651Axo, null, null, null);
    }

    public C14LD(C1D7I c1d7i, C205105157k c205105157k, C2200651Axo c2200651Axo, C1919780zwr c1919780zwr) {
        this(c1d7i, c205105157k, c2200651Axo, c1919780zwr, null, null);
    }

    public C14LD(C1D7I c1d7i, C205105157k c205105157k, C2200651Axo c2200651Axo, C1919780zwr c1919780zwr, List<C2200651Axo> list) {
        this(c1d7i, c205105157k, c2200651Axo, c1919780zwr, list, null);
    }

    public C14LD(C1D7I c1d7i, C205105157k c205105157k, C2200651Axo c2200651Axo, C1919780zwr c1919780zwr, List<C2200651Axo> list, C968820bD3 c968820bD3) {
        this.LIZ = c1d7i;
        this.LIZIZ = c205105157k;
        this.LIZJ = c2200651Axo;
        this.LIZLLL = c1919780zwr;
        this.LJ = list;
        this.LJFF = c968820bD3;
    }
}
