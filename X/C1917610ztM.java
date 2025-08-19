package X;

import com.google.gson.annotations.Expose;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ztM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917610ztM extends C1917590ztK<Map<String, Object>> {

    @Expose
    public transient int LJFF;

    @Expose
    public transient C2383521ICd LJI;

    @Expose
    public transient String LJII;

    public C1917610ztM(final int i, final String str) {
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        new C1917600ztL<T>(i, str, linkedHashMap) { // from class: X.0ztK
            @Override // X.C1917600ztL
            public final Map<String, Object> LIZ(Map<String, Object> defaultValue) {
                Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("code", Integer.valueOf(LIZJ()));
                String strLJ = LJ();
                if (strLJ == null) {
                    strLJ = "";
                }
                linkedHashMap2.put("msg", strLJ);
                T tLIZLLL = LIZLLL();
                if (tLIZLLL == false) {
                    tLIZLLL = (T) new LinkedHashMap();
                }
                linkedHashMap2.put("data", tLIZLLL);
                return linkedHashMap2;
            }
        };
        this.LJFF = -1;
    }
}
