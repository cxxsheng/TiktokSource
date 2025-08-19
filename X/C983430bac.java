package X;

import androidx.lifecycle.MutableLiveData;
import bytekn.foundation.logger.Log;
import com.bytedance.locallife.aweme.groupon.basic.ui.CustomTabLayout;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983430bac {
    public final NearbyPageType LIZ;
    public int LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public final CopyOnWriteArrayList<FeedTabInfo> LJ;
    public final Map<Integer, C983450bae> LJFF;
    public final MutableLiveData<Pair<Integer, Boolean>> LJI;
    public final MutableLiveData<Pair<Integer, Boolean>> LJII;

    public final List<FeedTabInfo> LIZJ() {
        if (!LIZ(this.LJ)) {
            this.LJ.clear();
            this.LJ.addAll(LIZIZ());
        }
        return this.LJ;
    }

    public static List LIZIZ() {
        FeedTab feedTab = FeedTab.RECOMMEND;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new FeedTabInfo(feedTab.getTabId(), feedTab.getTabName(), null, null, false, false, false, null, null));
        if (NearbyC2MultiTabOptExperiment.LIZJ().LJIIIZ() && !NearbyC2MultiTabOptExperiment.LIZJ().LIZLLL()) {
            FeedTab feedTab2 = FeedTab.FOOD;
            listMutableListOf.add(new FeedTabInfo(feedTab2.getTabId(), feedTab2.getTabName(), null, null, false, false, false, null, null));
        }
        return listMutableListOf;
    }

    public final C983450bae LIZLLL(int i) {
        return (C983450bae) ((LinkedHashMap) this.LJFF).get(Integer.valueOf(i));
    }

    public C983430bac(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZLLL = true;
        this.LJ = new CopyOnWriteArrayList<>(LIZIZ());
        this.LJFF = new LinkedHashMap();
        this.LJI = new MutableLiveData<>();
        this.LJII = new MutableLiveData<>();
    }

    public static boolean LIZ(List list) {
        if (list.isEmpty()) {
            return false;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String tabName = ((FeedTabInfo) it.next()).getTabName();
                if (tabName == null || tabName.length() == 0) {
                    return false;
                }
            }
        }
        int size = list.size();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(Integer.valueOf(((FeedTabInfo) obj).getTabId()))) {
                arrayList.add(obj);
            }
        }
        if (size != arrayList.size()) {
            return false;
        }
        return true;
    }

    public final void LJFF(int i, int i2, boolean z) {
        MutableLiveData<Integer> mutableLiveData;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCurrentTabId:");
        sb.append(i);
        log.d("GrouponTabViewModel", StringBuilderCache.release(sb));
        int i3 = this.LIZIZ;
        C983450bae c983450bae = (C983450bae) ((LinkedHashMap) this.LJFF).get(Integer.valueOf(i3));
        if (c983450bae != null && (mutableLiveData = c983450bae.LJFF) != null) {
            mutableLiveData.setValue(Integer.valueOf(i));
        }
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LJI.setValue(TuplesKt.to(Integer.valueOf(i), Boolean.valueOf(z)));
        if (i != i3) {
            this.LJII.setValue(TuplesKt.to(Integer.valueOf(i3), Boolean.valueOf(z)));
        }
        Iterator it = ((LinkedHashMap) this.LJFF).entrySet().iterator();
        while (it.hasNext()) {
            ((C983450bae) ((Map.Entry) it.next()).getValue()).LJFF.setValue(Integer.valueOf(i));
        }
    }

    public final void LJ(List<FeedTabInfo> list, int i, AppBarLayout appBarLayout, CustomTabLayout customTabLayout, InterfaceC983120ba7 multiTabParentContainer) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(multiTabParentContainer, "multiTabParentContainer");
        if (!LIZ(list)) {
            this.LJ.clear();
            this.LJ.addAll(LIZIZ());
            return;
        }
        this.LJ.clear();
        this.LJ.addAll(list);
        Iterator<FeedTabInfo> it = this.LJ.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            FeedTabInfo next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            FeedTabInfo feedTabInfo = next;
            boolean z4 = true;
            if (LIZLLL(feedTabInfo.getTabId()) == null) {
                Map<Integer, C983450bae> map = this.LJFF;
                Integer numValueOf = Integer.valueOf(feedTabInfo.getTabId());
                int tabId = feedTabInfo.getTabId();
                String tabName = feedTabInfo.getTabName();
                if (tabName == null) {
                    tabName = String.valueOf(feedTabInfo.getTabId());
                }
                if (feedTabInfo.getTabId() == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean clickItemTop = feedTabInfo.getClickItemTop();
                if (i != feedTabInfo.getTabId()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                map.put(numValueOf, new C983450bae(tabId, tabName, z2, z3, this.LIZ, clickItemTop, appBarLayout, multiTabParentContainer, customTabLayout, 112760));
            } else {
                C983450bae c983450bae = (C983450bae) ((LinkedHashMap) this.LJFF).get(Integer.valueOf(feedTabInfo.getTabId()));
                if (c983450bae != null) {
                    String tabName2 = feedTabInfo.getTabName();
                    if (tabName2 == null) {
                        tabName2 = String.valueOf(feedTabInfo.getTabId());
                    }
                    Intrinsics.checkNotNullParameter(tabName2, "<set-?>");
                    c983450bae.LIZIZ = tabName2;
                    if (feedTabInfo.getTabId() == i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c983450bae.LIZJ = z;
                    c983450bae.LJIIIZ = feedTabInfo.getClickItemTop();
                    if (i == feedTabInfo.getTabId()) {
                        z4 = false;
                    }
                    c983450bae.LJII = z4;
                }
            }
            C983450bae c983450bae2 = (C983450bae) ((LinkedHashMap) this.LJFF).get(Integer.valueOf(feedTabInfo.getTabId()));
            if (c983450bae2 != null) {
                c983450bae2.LJIILL = feedTabInfo;
            }
            C983450bae c983450bae3 = (C983450bae) ((LinkedHashMap) this.LJFF).get(Integer.valueOf(feedTabInfo.getTabId()));
            if (c983450bae3 != null) {
                c983450bae3.LJIILLIIL = i2;
            }
            i2 = i3;
        }
    }
}
