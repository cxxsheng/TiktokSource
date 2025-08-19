package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.0nqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454690nqi {
    public final C1454740nqn LIZ;
    public final List<String> LIZIZ;

    public C1454690nqi(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("global");
        String str2 = C1454590nqY.LIZJ.get(C1454590nqY.LIZIZ());
        if (str2 != null) {
            arrayList.add(str2);
        }
        String strLIZLLL = C1454590nqY.LIZLLL(str);
        if (strLIZLLL != null) {
            arrayList.add(strLIZLLL);
        }
        this.LIZIZ = arrayList;
        this.LIZ = new SSettingKey<C1454740nqn>() { // from class: X.0nqs
            {
                C1454730nqm.LIZ();
                C1454730nqm.LIZ();
            }
        }.getValue();
    }

    public final C1454720nql LIZ(String str, String str2) {
        Map<String, Map<String, C1454780nqr>> mapLIZ;
        Map<String, C1454780nqr> map;
        C1454780nqr c1454780nqr;
        C1454740nqn c1454740nqn = this.LIZ;
        if (c1454740nqn != null && (mapLIZ = c1454740nqn.LIZ()) != null && (map = mapLIZ.get(str)) != null && str2 != null && (c1454780nqr = map.get(str2)) != null) {
            if (C1454590nqY.LJ()) {
                return c1454780nqr.LIZ();
            }
            return c1454780nqr.LIZIZ();
        }
        return null;
    }
}
