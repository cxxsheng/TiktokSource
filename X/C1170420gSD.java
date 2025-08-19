package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gSD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170420gSD implements InterfaceC1170470gSI {
    public final TabFeedManager LIZ;
    public SearchResultParam LIZIZ;

    @Override // X.InterfaceC1170470gSI
    public final int LIZIZ(Object frag) {
        Intrinsics.checkNotNullParameter(frag, "frag");
        return -2;
    }

    @Override // X.InterfaceC1170470gSI
    public final int LIZJ() {
        return 0;
    }

    @Override // X.InterfaceC1170470gSI
    public final int getPageSize() {
        TabFeedManager tabFeedManager = this.LIZ;
        if (tabFeedManager == null) {
            return C1170360gS7.LIZJ().size();
        }
        return tabFeedManager.cl1().LIZJ();
    }

    @Override // X.InterfaceC1170470gSI
    public final void setSearchResultParam(SearchResultParam searchResultParam) {
        this.LIZIZ = searchResultParam;
    }

    @Override // X.InterfaceC1170470gSI
    public final CharSequence LIZ(int i) {
        TabFeedModel tabFeedModelZk1;
        TabFeedManager tabFeedManager = this.LIZ;
        if (tabFeedManager != null && (tabFeedModelZk1 = tabFeedManager.Zk1(i)) != null) {
            return tabFeedModelZk1.tabName;
        }
        return null;
    }

    @Override // X.InterfaceC1170470gSI
    public final long getItemId(int i) {
        TabFeedModel tabFeedModelZk1;
        String str;
        Integer numValueOf;
        TabFeedManager tabFeedManager = this.LIZ;
        if (tabFeedManager != null && (tabFeedModelZk1 = tabFeedManager.Zk1(i)) != null && (str = tabFeedModelZk1.tabType) != null && (numValueOf = Integer.valueOf(str.hashCode())) != null) {
            return numValueOf.intValue();
        }
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0198  */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.ss.android.ugc.aweme.framework.ITabFeed, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    @Override // X.InterfaceC1170470gSI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.fragment.app.Fragment LIZLLL(int r10) {
        /*
            Method dump skipped, instructions count: 545
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1170420gSD.LIZLLL(int):androidx.fragment.app.Fragment");
    }

    public C1170420gSD(TabFeedManager tabFeedManager, SearchResultParam searchResultParam) {
        this.LIZ = tabFeedManager;
        this.LIZIZ = searchResultParam;
    }

    @Override // X.InterfaceC1170470gSI
    public final void LJ(int i, Fragment fragment) {
        TabFeedModel tabFeedModelZk1;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        TabFeedManager tabFeedManager = this.LIZ;
        ITabFeed iTabFeedYk1 = null;
        if (tabFeedManager != null && (tabFeedModelZk1 = tabFeedManager.Zk1(i)) != null) {
            TabFeedManager tabFeedManager2 = this.LIZ;
            if (tabFeedManager2 != null && (iTabFeedYk1 = tabFeedManager2.Yk1(tabFeedModelZk1)) != null) {
                iTabFeedYk1.z5(tabFeedModelZk1);
            }
            if (Intrinsics.areEqual(tabFeedModelZk1.tabType, "general") && iTabFeedYk1 != null) {
                iTabFeedYk1.n();
            }
        }
    }

    @Override // X.InterfaceC1170470gSI
    public final void LJFF(int i, ViewGroup container, Fragment fragment) {
        TabFeedModel tabFeedModelZk1;
        TabFeedManager tabFeedManager;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        TabFeedManager tabFeedManager2 = this.LIZ;
        if (tabFeedManager2 != null && (tabFeedModelZk1 = tabFeedManager2.Zk1(i)) != null && (tabFeedManager = this.LIZ) != null) {
            C1170430gSE c1170430gSE = (C1170430gSE) tabFeedManager.c.getValue();
            c1170430gSE.getClass();
            Integer num = tabFeedModelZk1.feedType;
            if (num != null) {
                int iIntValue = num.intValue();
                Deque linkedList = (Deque) ((ConcurrentHashMap) c1170430gSE.LIZIZ.LIZ).remove(Integer.valueOf(iIntValue));
                if (linkedList == null) {
                    linkedList = new LinkedList();
                    ((ConcurrentHashMap) c1170430gSE.LIZIZ.LIZ).put(Integer.valueOf(iIntValue), linkedList);
                }
                linkedList.add(fragment);
            }
        }
    }
}
