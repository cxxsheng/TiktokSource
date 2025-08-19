package X;

import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0xcY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830310xcY {
    public String LIZ;
    public final C0E62 LIZIZ;

    public C1830310xcY(C0E62 c0e62) {
        this.LIZIZ = c0e62;
    }

    public static void LIZ(String str, C01XP c01xp) {
        Map<String, Object> map;
        List<Map<String, String>> list;
        C1830300xcX c1830300xcXLIZ = C1829820xbl.LIZ();
        if (c1830300xcXLIZ != null) {
            c1830300xcXLIZ.LJFF("adjust_MultiComponentAdjustPipe", str);
            List<Pair<List<String>, List<String>>> list2 = null;
            if (c01xp != null) {
                map = c01xp.LIZIZ;
            } else {
                map = null;
            }
            c1830300xcXLIZ.LIZJ("dataSource", map);
            if (c01xp != null) {
                list = c01xp.LIZJ;
            } else {
                list = null;
            }
            c1830300xcXLIZ.LIZIZ("dataMergeParams", list);
            if (c01xp != null) {
                list2 = c01xp.LIZ;
            }
            c1830300xcXLIZ.LIZIZ("dataMergeSegments", list2);
            c1830300xcXLIZ.LJ();
        }
    }
}
