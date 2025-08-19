package X;

import com.google.gson.annotations.Expose;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ztV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917700ztV extends C1917660ztR<Map<String, Object>> {

    @Expose
    public transient int LJFF;

    @Expose
    public transient C2383511ICc LJI;

    @Expose
    public transient String LJII;

    public C1917700ztV(final int i, final String str) {
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        new C1917650ztQ<T>(i, str, linkedHashMap) { // from class: X.0ztR
            @Override // X.C1917650ztQ
            public final Map<String, Object> LIZ(Map<String, Object> defaultValue) {
                Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("code", Integer.valueOf(LIZIZ()));
                String strLIZLLL = LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                linkedHashMap2.put("msg", strLIZLLL);
                T tLIZJ = LIZJ();
                if (tLIZJ == false) {
                    tLIZJ = (T) new LinkedHashMap();
                }
                linkedHashMap2.put("data", tLIZJ);
                return linkedHashMap2;
            }
        };
        this.LJFF = -1;
    }
}
