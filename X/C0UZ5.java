package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* renamed from: X.0UZ5, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UZ5 {

    @SerializedName("allow_prefix")
    public ArrayList<String> LIZ;

    @SerializedName("allow_list")
    public ArrayList<String> LIZIZ;

    @SerializedName("refuse_prefix")
    public ArrayList<String> LIZJ;

    @SerializedName("refuse_list")
    public ArrayList<String> LIZLLL;

    public final ArrayList<String> LIZ() {
        return this.LIZIZ;
    }

    public final ArrayList<String> LIZIZ() {
        return this.LIZ;
    }

    public final ArrayList<String> LIZJ() {
        return this.LIZLLL;
    }

    public final ArrayList<String> LIZLLL() {
        return this.LIZJ;
    }

    public C0UZ5() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("search_order_center");
        arrayList.add("search_product_detail");
        arrayList.add("ecom_");
        this.LIZ = arrayList;
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.add("large_value_coupon");
        arrayList2.add("search_order_success");
        this.LIZIZ = arrayList2;
        ArrayList<String> arrayList3 = new ArrayList<>();
        arrayList3.add("general_search");
        this.LIZJ = arrayList3;
        ArrayList<String> arrayList4 = new ArrayList<>();
        arrayList4.add("general_search");
        this.LIZLLL = arrayList4;
    }
}
