package X;

import com.bytedance.ies.ui_for_d.utils.EventHelper;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ab9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186601Ab9 {
    public final /* synthetic */ C2186631AbC LIZ;
    public final /* synthetic */ C2186671AbG LIZIZ;
    public final /* synthetic */ C2186681AbH LIZJ;

    public final void LIZJ(int i, Integer num, String str) {
        this.LIZ.LIZ(i, num, str);
    }

    public final void LIZIZ() {
        C2186631AbC c2186631AbC = this.LIZ;
        if (c2186631AbC.LIZLLL) {
            c2186631AbC.LJ = System.currentTimeMillis();
        }
    }

    public final void LJ() {
        C2186631AbC c2186631AbC = this.LIZ;
        if (c2186631AbC.LIZLLL && c2186631AbC.LJ != 0) {
            c2186631AbC.LIZLLL = false;
            c2186631AbC.LJ = 0L;
        }
    }

    public final void LIZ() {
        C2186671AbG c2186671AbG = this.LIZIZ;
        c2186671AbG.getClass();
        String pageName = c2186671AbG.LIZ;
        Long lValueOf = Long.valueOf(System.currentTimeMillis() - c2186671AbG.LIZIZ);
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (lValueOf != null) {
            lValueOf.longValue();
            linkedHashMap.put("capture_image_cost", lValueOf.toString());
        }
        EventHelper.LJII(pageName, linkedHashMap);
    }

    public final void LIZLLL() {
        C2186631AbC c2186631AbC = this.LIZ;
        if (c2186631AbC.LIZLLL) {
            c2186631AbC.LIZLLL = false;
            String str = c2186631AbC.LIZ;
            Boolean bool = C0KG9.LIZ;
            C0KG9.LIZ = null;
            EventHelper.LJI(str, 1, bool, Long.valueOf(c2186631AbC.LIZJ), Long.valueOf(System.currentTimeMillis() - c2186631AbC.LIZIZ), null, null, null, 224);
        }
    }

    public C2186601Ab9(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ = new C2186631AbC(pageName);
        this.LIZIZ = new C2186671AbG(pageName);
        this.LIZJ = new C2186681AbH(pageName);
    }
}
