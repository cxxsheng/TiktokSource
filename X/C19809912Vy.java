package X;

import androidx.collection.RenamedLruCache;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.12Vy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19809912Vy {
    public static final Regex LIZ = new Regex("\"rit\":(\\d+)");
    public static final RenamedLruCache<String, Boolean> LIZIZ = new RenamedLruCache<>(5);
    public static Set<Integer> LIZJ;

    public static Set LIZ() {
        Set<Integer> set;
        List<Integer> listLIZ;
        if (LIZJ == null) {
            C3211016g c3211016g = C19585411dB.LIZ.get();
            if (c3211016g != null && (listLIZ = c3211016g.LIZ()) != null) {
                set = CollectionsKt___CollectionsKt.toSet(listLIZ);
            } else {
                set = null;
            }
            LIZJ = set;
        }
        return LIZJ;
    }

    public static boolean LIZIZ(String str) {
        Set setLIZ;
        MatchResult matchResultFind$default;
        MatchGroupCollection groups;
        MatchGroup matchGroup;
        String value;
        Integer intOrNull;
        Set setLIZ2;
        C3211016g c3211016g = C19585411dB.LIZ.get();
        boolean z = true;
        if (c3211016g != null && c3211016g.LIZIZ()) {
            return true;
        }
        if (str == null || str.length() == 0 || (setLIZ = LIZ()) == null || setLIZ.isEmpty()) {
            return false;
        }
        RenamedLruCache<String, Boolean> renamedLruCache = LIZIZ;
        Boolean bool = renamedLruCache.get(str);
        if (bool == null) {
            if (str == null || str.length() == 0 || 0 != 0 || (matchResultFind$default = Regex.find$default(LIZ, str, 0, 2, null)) == null || (groups = matchResultFind$default.getGroups()) == null || (matchGroup = groups.get(1)) == null || (value = matchGroup.getValue()) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(value)) == null || (setLIZ2 = LIZ()) == null || !setLIZ2.contains(intOrNull)) {
                z = false;
            }
            renamedLruCache.put(str, Boolean.valueOf(z));
            return z;
        }
        return bool.booleanValue();
    }
}
