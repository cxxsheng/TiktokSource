package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.tab.TabItem")
/* renamed from: X.1EMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2284351EMs {

    @SerializedName("id")
    public int LIZ;

    @SerializedName("type")
    public int LIZIZ;

    @SerializedName("name")
    public String LIZJ;

    @SerializedName("style")
    public int LIZLLL;

    @SerializedName("enable_dislike")
    public int LJ;

    @SerializedName("event")
    public String LJFF;

    @SerializedName("enter_source")
    public List<String> LJI;

    @SerializedName("shield_enter_source")
    public List<String> LJII;

    @SerializedName("custom_layout")
    public boolean LJIIIIZZ;

    public final C2284211EMe LIZ() {
        C2284211EMe c2284211EMe = new C2284211EMe();
        c2284211EMe.LJJI(this.LIZ);
        c2284211EMe.LJJII(this.LIZJ);
        c2284211EMe.LJJIIZ(this.LIZLLL);
        c2284211EMe.LJIJJLI(this.LJ);
        c2284211EMe.LJJIII(this.LJFF);
        c2284211EMe.LJIL(this.LJI);
        c2284211EMe.LJIJJ(this.LJII);
        c2284211EMe.LJJIIZI(this.LIZIZ);
        c2284211EMe.LJIJI(this.LJIIIIZZ);
        return c2284211EMe;
    }
}
