package X;

import com.bytedance.ies.ui_for_d.utils.EventHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AbC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186631AbC {
    public final String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public long LJ;

    public C2186631AbC(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ = pageName;
        this.LIZIZ = System.currentTimeMillis();
    }

    public final void LIZ(int i, Integer num, String str) {
        if (this.LIZLLL) {
            int i2 = 0;
            this.LIZLLL = false;
            if (i != 0) {
                if (i != 1) {
                    i2 = 2;
                    if (i != 2) {
                        return;
                    }
                } else {
                    i2 = 3;
                }
            }
            String str2 = this.LIZ;
            Boolean bool = C0KG9.LIZ;
            C0KG9.LIZ = null;
            EventHelper.LJI(str2, i2, bool, null, null, Long.valueOf(System.currentTimeMillis() - this.LIZIZ), num, str, 24);
        }
    }
}
