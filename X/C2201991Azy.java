package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import java.util.HashMap;

/* renamed from: X.1Azy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201991Azy {
    public static C1221010hlo LIZ() {
        return LIZLLL(C03S7.LIZ);
    }

    public static C1221010hlo LIZIZ() {
        return LIZLLL("guide");
    }

    public static C1221010hlo LIZJ() {
        return LIZLLL("music_sp");
    }

    public static C1221010hlo LJ() {
        return LIZLLL("search");
    }

    public static C1221010hlo LIZLLL(String str) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        HashMap<String, C1221010hlo> map = C1354080lER.LIZ;
        C1221010hlo c1221010hlo = map.get(str);
        if (c1221010hlo == null) {
            C1221010hlo c1221010hlo2 = new C1221010hlo(applicationContext.getApplicationContext(), str);
            map.put(str, c1221010hlo2);
            return c1221010hlo2;
        }
        return c1221010hlo;
    }
}
