package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* renamed from: X.0afC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947830afC {

    @SerializedName("product_list")
    public final ArrayList<C947870afG> LIZ;

    @SerializedName("has_more")
    public final Boolean LIZIZ;

    @SerializedName("detail_schema")
    public final String LIZJ;

    public final ArrayList<C947870afG> LIZ() {
        return this.LIZ;
    }

    public C947830afC() {
        this(null, null, null);
    }

    public C947830afC(ArrayList<C947870afG> arrayList, Boolean bool, String str) {
        this.LIZ = arrayList;
        this.LIZIZ = bool;
        this.LIZJ = str;
    }
}
