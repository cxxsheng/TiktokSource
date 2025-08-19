package X;

import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xQu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823090xQu {
    public static final C1823090xQu LIZ = new C1823090xQu();
    public static final Map<String, List<Effect>> LIZIZ = new LinkedHashMap();
    public static final Map<String, C1823080xQt> LIZJ;
    public static volatile Map<Long, String> LIZLLL;
    public static volatile Map<Long, String> LJ;
    public static final Map<Long, Pair<String, Integer>> LJFF;
    public static String LJI;
    public static final Map<Long, Long> LJII;

    static {
        new ArrayList();
        LIZJ = new LinkedHashMap();
        LIZLLL = new LinkedHashMap();
        LJ = new LinkedHashMap();
        LJFF = new LinkedHashMap();
        LJII = new LinkedHashMap();
    }

    public static C1823080xQt LIZJ(String str) {
        if (str == null) {
            return null;
        }
        return (C1823080xQt) ((LinkedHashMap) LIZJ).get(str);
    }

    public static boolean LIZIZ(InterfaceC700130RRo interfaceC700130RRo, Effect effect) {
        boolean z;
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0RWK c0rwkLJIIJ;
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (interfaceC700130RRo != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRo.LJJIJIIJIL()) != null && (c0rwkLJIIJ = iStickerRepositoryLJJIJIIJIL.LJIIJ()) != null && c0rwkLJIIJ.LIZ(effect)) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public static void LIZLLL(String categoryKey, List effectList) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Map<String, List<Effect>> map = LIZIZ;
        if (map.containsKey(categoryKey)) {
            return;
        }
        map.put(categoryKey, effectList);
        Iterator it = effectList.iterator();
        int i = 0;
        while (it.hasNext()) {
            LIZ(categoryKey, i, (Effect) it.next());
            i++;
        }
    }

    public static void LIZ(String categoryKey, int i, Effect effect) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        Intrinsics.checkNotNullParameter(effect, "effect");
        LIZJ.put(effect.getEffectId(), new C1823080xQt(i, effect, effect.getEffectId(), effect.getResourceId(), categoryKey));
    }
}
