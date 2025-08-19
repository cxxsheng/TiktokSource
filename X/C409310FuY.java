package X;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0FuY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409310FuY<T> {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("code")
    public final int LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final T LIZJ;

    public C409310FuY() {
        this(1, null, null);
    }

    public static Map LIZ(C409310FuY c409310FuY) {
        new LinkedHashMap();
        c409310FuY.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("code", Integer.valueOf(c409310FuY.LIZ));
        String str = c409310FuY.LIZIZ;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("msg", str);
        T t2 = c409310FuY.LIZJ;
        if (t2 == false) {
            t2 = (T) new LinkedHashMap();
        }
        linkedHashMap.put("data", t2);
        return linkedHashMap;
    }

    public C409310FuY(int i, String str, T t2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = t2;
    }
}
