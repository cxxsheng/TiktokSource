package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0hg6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1217470hg6 {

    @SerializedName("cacheSizeCustom")
    public int LIZ;

    @SerializedName("pathFilter")
    public List<String> LIZIZ;

    @SerializedName("pathSizeNum")
    public int LIZJ;

    @SerializedName("logidSizeNum")
    public int LIZLLL;

    public C1217470hg6() {
        this.LIZ = 10;
        this.LIZIZ = new ArrayList();
        this.LIZJ = 20;
        this.LIZLLL = 3;
    }

    public C1217470hg6(String str, String str2) {
        this.LIZ = 10;
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        this.LIZJ = 20;
        this.LIZLLL = 3;
        arrayList.add(str);
        this.LIZIZ.add(str2);
    }
}
