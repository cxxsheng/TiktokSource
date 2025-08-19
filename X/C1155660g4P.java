package X;

import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0g4P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155660g4P {
    public static final String[] LIZ = {"not_luckycat_schema"};
    public static final String[] LIZIZ = {"no_settings", "no_valid_rule", "over_stack", "fall_back"};
    public static final List<String> LIZJ;
    public static final List<String> LIZLLL;
    public static boolean LJ;
    public static String LJFF;

    static {
        ArrayList arrayList = new ArrayList();
        LIZJ = arrayList;
        ArrayList arrayList2 = new ArrayList();
        LIZLLL = arrayList2;
        LJ = true;
        arrayList.add("enter_from");
        arrayList2.add("enter_from");
        arrayList2.add("scene_key");
        arrayList2.add("ug_activity_id");
    }

    public static synchronized void LIZ() {
        if (LJ) {
            int i = 0;
            LJ = false;
            LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
            List<String> listLJIILL = luckyCatSettingsManger.LJIILL();
            List<String> listLJIILIIL = luckyCatSettingsManger.LJIILIIL();
            int i2 = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) listLJIILL;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((ArrayList) LIZJ).add(arrayList.get(i2));
                i2++;
            }
            while (true) {
                ArrayList arrayList2 = (ArrayList) listLJIILIIL;
                if (i >= arrayList2.size()) {
                    break;
                }
                ((ArrayList) LIZLLL).add(arrayList2.get(i));
                i++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x011d, code lost:
    
        r3.put("type", r16);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(long r12, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, boolean r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1155660g4P.LIZIZ(long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):boolean");
    }
}
