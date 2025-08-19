package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VSQ, reason: invalid class name */
/* loaded from: classes13.dex */
public abstract class C0VSQ extends RecyclerViewWithFooterAdapter {
    public boolean a = true;
    public final Map<String, Triple<Long, Boolean, Integer>> b = new LinkedHashMap();
    public final List<C0VR0> c = new ArrayList();

    public final void LLLLJI(boolean z) {
        int size = ((ArrayList) this.c).size();
        List<C0VR0> list = this.c;
        int i = 0;
        if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (((C0VR0) it.next()).LIZIZ && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        int i2 = size - i;
        if (!z) {
            this.mShowFooter = true;
        }
        CrashlyticsWrapper.log("SwitchAccountAdapter-onUserDataChange", "localUserSize: " + AccountProxyService.userService().allUidList().size() + ", AdapterRealDataSize: " + ((ArrayList) this.c).size() + ", ExceptVcdUserSize: " + i2);
        notifyDataSetChanged();
    }

    public final void LLLLIL(C0VR0 currentUser, List users, Map noticeCacheMap) {
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(noticeCacheMap, "noticeCacheMap");
        this.a = false;
        ((LinkedHashMap) this.b).clear();
        this.b.putAll(noticeCacheMap);
        ((ArrayList) this.c).clear();
        List<C0VR0> list = this.c;
        List list2 = users;
        if (C0VVM.LIZ()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : users) {
                Triple triple = (Triple) ((LinkedHashMap) this.b).get(((C0VR0) obj).LIZ.LJIILIIL());
                if (triple == null) {
                    triple = new Triple(0L, Boolean.FALSE, 0);
                }
                boolean zBooleanValue = ((Boolean) triple.getSecond()).booleanValue();
                int iIntValue = ((Number) triple.getThird()).intValue();
                if (zBooleanValue && iIntValue > 0) {
                    arrayList.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            Pair pair = new Pair(arrayList, arrayList2);
            List list3 = (List) pair.getFirst();
            List list4 = (List) pair.getSecond();
            final ALambdaS903S0100000_19 aLambdaS903S0100000_19 = new ALambdaS903S0100000_19(this, 569);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(CollectionsKt___CollectionsKt.sortedWith(list3, new Comparator() { // from class: X.02Cj
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    Function1 function1 = aLambdaS903S0100000_19;
                    return ComparisonsKt__ComparisonsKt.compareValues((Comparable) function1.invoke(t3), (Comparable) function1.invoke(t2));
                }
            }));
            arrayList3.addAll(CollectionsKt___CollectionsKt.sortedWith(list4, new Comparator() { // from class: X.02Ci
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    Function1 function1 = aLambdaS903S0100000_19;
                    return ComparisonsKt__ComparisonsKt.compareValues((Comparable) function1.invoke(t3), (Comparable) function1.invoke(t2));
                }
            }));
            list2 = arrayList3;
        }
        ((ArrayList) list).addAll(list2);
        ((ArrayList) this.c).add(0, currentUser);
        LLLLJI(false);
    }
}
