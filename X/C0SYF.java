package X;

import androidx.core.math.MathUtils;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.filter.repository.api.util.DataFunctionsKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SYF, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SYF {
    public static final List<FilterBean> LJI(C0R7Z c0r7z) {
        Intrinsics.checkNotNullParameter(c0r7z, "<this>");
        List<FilterBean> list = (List) c0r7z.LIZLLL().getValue();
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public static final int LJIIIIZZ(C0R74 c0r74, FilterBean filterBean) {
        Intrinsics.checkNotNullParameter(c0r74, "<this>");
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        return C0S6L.LJ(filterBean, c0r74.LIZ(filterBean), c0r74.LIZIZ());
    }

    public static final int LJIIIZ(C0R74 c0r74, FilterBean filterBean) {
        Intrinsics.checkNotNullParameter(c0r74, "<this>");
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        return C0S6L.LJ(filterBean, c0r74.LIZJ(filterBean), c0r74.LIZIZ());
    }

    public static final boolean LJIIJJI(FilterBean filterBean, InterfaceC1368210lbE interfaceC1368210lbE) {
        FilterState filterStateLIZLLL;
        Intrinsics.checkNotNullParameter(interfaceC1368210lbE, "<this>");
        if (filterBean != null) {
            filterStateLIZLLL = interfaceC1368210lbE.LIZLLL(filterBean.getId());
        } else {
            filterStateLIZLLL = null;
        }
        if (filterStateLIZLLL == FilterState.FILTER_STATE_DOWNLOAD_SUCCESS) {
            return true;
        }
        return false;
    }

    public static final Effect LIZIZ(FilterBean filterBean, C0R7Z c0r7z) {
        Map map;
        Intrinsics.checkNotNullParameter(c0r7z, "<this>");
        if (filterBean != null && (map = (Map) c0r7z.LIZ().getValue()) != null) {
            Effect effect = (Effect) map.get(filterBean.getName());
            if (effect == null) {
                return (Effect) map.get(filterBean.getEnName());
            }
            return effect;
        }
        return null;
    }

    public static final FilterBean LIZJ(C0R7Z c0r7z, int i) {
        Intrinsics.checkNotNullParameter(c0r7z, "<this>");
        List list = (List) c0r7z.LIZLLL().getValue();
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((FilterBean) next).getId() == i) {
                obj = next;
                break;
            }
        }
        return (FilterBean) obj;
    }

    public static final FilterBean LIZLLL(C0R7Z c0r7z, int i) {
        int size;
        FilterBean filterBean;
        Intrinsics.checkNotNullParameter(c0r7z, "<this>");
        List list = (List) c0r7z.LIZLLL().getValue();
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        int iClamp = MathUtils.clamp(i, 0, Math.max(size - 1, 0));
        if (list == null || (filterBean = (FilterBean) CollectionsKt___CollectionsKt.getOrNull(list, iClamp)) == null) {
            return (FilterBean) DataFunctionsKt.LIZIZ.getValue();
        }
        return filterBean;
    }

    public static final FilterBean LJ(C0R7Z c0r7z, String resId) {
        Intrinsics.checkNotNullParameter(c0r7z, "<this>");
        Intrinsics.checkNotNullParameter(resId, "resId");
        List list = (List) c0r7z.LIZLLL().getValue();
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((FilterBean) next).getResId(), resId)) {
                obj = next;
                break;
            }
        }
        return (FilterBean) obj;
    }

    public static final FilterBean LJFF(C0R7Z c0r7z, String id) {
        Intrinsics.checkNotNullParameter(c0r7z, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        List list = (List) c0r7z.LIZLLL().getValue();
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(String.valueOf(((FilterBean) next).getId()), id)) {
                obj = next;
                break;
            }
        }
        return (FilterBean) obj;
    }

    public static final int LJII(FilterBean filterBean, C0R7Z c0r7z) {
        List list;
        Intrinsics.checkNotNullParameter(c0r7z, "<this>");
        if (filterBean == null || (list = (List) c0r7z.LIZLLL().getValue()) == null) {
            return 0;
        }
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), filterBean)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }

    public static final float LJIIJ(C0R74 c0r74, FilterBean filterBean) {
        int iLJ;
        Intrinsics.checkNotNullParameter(c0r74, "<this>");
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        if (c0r74 instanceof InterfaceC718980S2b) {
            iLJ = ((InterfaceC718980S2b) c0r74).LIZIZ(filterBean, c0r74.LIZIZ());
        } else {
            iLJ = C0S6L.LJ(filterBean, c0r74.LIZJ(filterBean), c0r74.LIZIZ());
        }
        return iLJ / 100.0f;
    }

    public static final EffectCategoryResponse LIZ(FilterBean filterBean, C0R7Z c0r7z) {
        Object next;
        Object first;
        Intrinsics.checkNotNullParameter(c0r7z, "<this>");
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        List list = (List) c0r7z.LIZIZ().getValue();
        if (list != null) {
            ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(filterBean, 72);
            C1368260lbJ c1368260lbJ = DataFunctionsKt.LIZ;
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Iterator it2 = ((Iterable) ((Pair) next).getSecond()).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object next2 = it2.next();
                            if (((Boolean) aLambdaS901S0100000_17.invoke(next2)).booleanValue()) {
                                if (next2 != null) {
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Pair pair = (Pair) next;
            if (pair != null) {
                first = pair.getFirst();
            } else {
                first = null;
            }
            EffectCategoryResponse effectCategoryResponse = (EffectCategoryResponse) first;
            if (effectCategoryResponse == null) {
                Pair pair2 = (Pair) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                if (pair2 != null) {
                    return (EffectCategoryResponse) pair2.getFirst();
                }
            } else {
                return effectCategoryResponse;
            }
        }
        return null;
    }
}
