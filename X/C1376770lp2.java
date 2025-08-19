package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* renamed from: X.0lp2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376770lp2 {

    @SerializedName("f2f_type")
    public String LIZ = "num";

    @SerializedName("f2f_panel")
    public C1376780lp3 LIZIZ = new C1376780lp3();

    @SerializedName("f2f_panel_keyboard")
    public ArrayList<String> LIZJ;

    public final C1376780lp3 LIZ() {
        return this.LIZIZ;
    }

    public final ArrayList<String> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1376770lp2() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("幸福一家");
        arrayList.add("相亲相爱");
        arrayList.add("我爱我家");
        arrayList.add("早日退休");
        arrayList.add("友情岁月");
        arrayList.add("一起八卦");
        arrayList.add("花开富贵");
        arrayList.add("新春吉利");
        this.LIZJ = arrayList;
    }
}
