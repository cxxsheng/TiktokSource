package X;

import com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B7U, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B7U {
    public static final C1B7U LIZ = new C1B7U();
    public static final Map<String, Integer> LIZIZ = new LinkedHashMap();
    public static int LIZJ;
    public static Field LIZLLL;

    public static int LIZIZ(String clazzKey) {
        Intrinsics.checkNotNullParameter(clazzKey, "clazzKey");
        Map<String, Integer> map = LIZIZ;
        if (map.containsKey(clazzKey)) {
            Integer num = (Integer) ((LinkedHashMap) map).get(clazzKey);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
        int i = LIZJ + 1;
        LIZJ = i;
        map.put(clazzKey, Integer.valueOf(i));
        return LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int LIZ(AbsCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        if (card instanceof C1B7W) {
            return ((C1B7W) card).getCardType();
        }
        Class<?> clazz = card.getClass();
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Map<String, Integer> map = LIZIZ;
        if (map.containsKey(clazz.getName())) {
            Integer num = (Integer) ((LinkedHashMap) map).get(clazz.getName());
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
        LIZJ++;
        map.put(clazz.getName(), Integer.valueOf(LIZJ));
        return LIZJ;
    }

    public static List LIZJ(int i, Function1 strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        ArrayList arrayList = new ArrayList();
        if (JXNewUserFirstLaunchOptAB.LIZIZ()) {
            IPadUIService.Companion companion = IPadUIService.LIZ;
            if (!companion.getInstance().isPad() && !companion.getInstance().isFold()) {
                return arrayList;
            }
        }
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new C1B7R(((Number) strategy.invoke(Integer.valueOf(i2))).floatValue()));
        }
        return arrayList;
    }
}
