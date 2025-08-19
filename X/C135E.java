package X;

import com.bytedance.keva.Keva;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import org.json.JSONArray;

/* renamed from: X.135E, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C135E {
    public static JSONArray LIZJ;
    public static JSONArray LIZLLL;
    public static JSONArray LJ;
    public static boolean LJI;
    public static final ArrayList<InterfaceC20018113Ea> LIZ = new ArrayList<>();
    public static List<Pair<Long, String>> LIZIZ = new ArrayList();
    public static String LJFF = "";
    public static final List<String> LJII = CollectionsKt__CollectionsKt.mutableListOf("3", "4", "6");

    public static boolean LIZ() {
        Keva kevaLIZJ = C199926134f.LIZJ();
        if (kevaLIZJ == null) {
            return false;
        }
        return kevaLIZJ.getBoolean("xiaoyi_card_data_track_enable", false);
    }

    public static boolean LIZIZ() {
        boolean z;
        if (LJI) {
            z = true;
        } else {
            Keva kevaLIZJ = C199926134f.LIZJ();
            if (kevaLIZJ != null) {
                z = kevaLIZJ.getBoolean("xiaoyi_card_already_shown", false);
            } else {
                z = false;
            }
        }
        LJI = z;
        return z;
    }
}
