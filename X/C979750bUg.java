package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0bUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979750bUg {
    public static final Map<String, NearbyPageType> LIZ;
    public static final Map<NearbyPageType, String> LIZIZ;

    static {
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        NearbyPageType nearbyPageType2 = NearbyPageType.PAGE_GROUP_BUY;
        NearbyPageType nearbyPageType3 = NearbyPageType.TAB_GROUP_BUY;
        LIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("homepage_fresh", nearbyPageType), TuplesKt.to("life_dual_idpt", nearbyPageType2), TuplesKt.to("homepage_life", nearbyPageType3));
        LIZIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to(nearbyPageType, "homepage_fresh"), TuplesKt.to(nearbyPageType3, "homepage_life"), TuplesKt.to(nearbyPageType2, "life_dual_idpt"));
    }

    public static final String LIZLLL(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        return String.valueOf(nearbyPageType.getServerCode());
    }

    public static final int LJI(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        return nearbyPageType.getServerCode();
    }

    public static final boolean LJIIIIZZ(int i) {
        if (LJ(i, 0) != NearbyPageType.TAB_NEARBY) {
            return false;
        }
        return true;
    }

    public static final String LIZIZ(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        if (TextUtils.isEmpty(C1006140cBF.LJIIL(nearbyPageType))) {
            return C1006140cBF.LIZLLL(nearbyPageType);
        }
        return C1006140cBF.LJIIL(nearbyPageType);
    }

    public static final NearbyPageType LIZJ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                return NearbyPageType.TAB_GROUP_BUY;
            }
            if (num.intValue() == 2) {
                return NearbyPageType.PAGE_GROUP_BUY;
            }
        }
        return NearbyPageType.TAB_NEARBY;
    }

    public static final NearbyPageType LJFF(NearbyPageType page) {
        Intrinsics.checkNotNullParameter(page, "page");
        NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
        if (page == nearbyPageType) {
            if (!C2401111IsM.LIZIZ.z7()) {
                return NearbyPageType.TAB_NEARBY;
            }
            return nearbyPageType;
        }
        NearbyPageType nearbyPageType2 = NearbyPageType.PAGE_GROUP_BUY;
        if (page == nearbyPageType2) {
            return nearbyPageType2;
        }
        return NearbyPageType.TAB_NEARBY;
    }

    public static final String LJIIJ(NearbyPageType nearbyPageType) {
        String str;
        if (nearbyPageType == null || (str = LIZIZ.get(nearbyPageType)) == null) {
            return "nearby_error";
        }
        return str;
    }

    public static final NearbyPageType LIZ(String str) {
        Object next;
        if (str != null && str.length() != 0) {
            Iterator<T> it = LIZ.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (StringsKt__StringsJVMKt.equals((String) ((Map.Entry) next).getKey(), str, true)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) next;
            if (entry != null) {
                return (NearbyPageType) entry.getValue();
            }
            return NearbyPageType.TAB_NEARBY;
        }
        return NearbyPageType.TAB_NEARBY;
    }

    public static final boolean LJII(String str) {
        if (str == null) {
            return false;
        }
        Set<String> setKeySet = LIZ.keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsJVMKt.equals(str, (String) it.next(), true)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final NearbyPageType LJ(int i, int i2) {
        if (i == i2) {
            return LIZJ(Integer.valueOf(i));
        }
        if (i != 1) {
            if (i != 2) {
                return NearbyPageType.TAB_NEARBY;
            }
            return NearbyPageType.PAGE_GROUP_BUY;
        }
        if (C2401111IsM.LIZIZ.z7()) {
            return NearbyPageType.TAB_GROUP_BUY;
        }
        return NearbyPageType.TAB_NEARBY;
    }

    public static final void LJIIIZ(String str, Function1<? super NearbyPageType, Unit> action) {
        Object next;
        Object value;
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator<T> it = LIZ.entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.equals((String) ((Map.Entry) next).getKey(), str, true)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null && (value = entry.getValue()) != 0) {
            action.invoke(value);
        }
    }
}
