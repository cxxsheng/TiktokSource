package X;

import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i7P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234400i7P implements C13F5 {
    public static final C1234400i7P LIZ = new C1234400i7P();
    public static WeakReference<BaseListFragmentPanel> LIZIZ;

    @Override // X.C13F5
    public final Aweme LIZIZ(int i) {
        return null;
    }

    @Override // X.C13F5
    public final List<Aweme> LIZ() {
        BaseListFragmentPanel baseListFragmentPanel;
        IFeedDataContext iFeedDataContextFeedDataContext;
        WeakReference<BaseListFragmentPanel> weakReference = LIZIZ;
        if (weakReference != null && (baseListFragmentPanel = weakReference.get()) != null && (iFeedDataContextFeedDataContext = baseListFragmentPanel.feedDataContext()) != null) {
            return iFeedDataContextFeedDataContext.v3();
        }
        return null;
    }

    @Override // X.C13F5
    public final int LIZJ() {
        BaseListFragmentPanel baseListFragmentPanel;
        IFeedDataContext iFeedDataContextFeedDataContext;
        WeakReference<BaseListFragmentPanel> weakReference = LIZIZ;
        if (weakReference != null && (baseListFragmentPanel = weakReference.get()) != null && (iFeedDataContextFeedDataContext = baseListFragmentPanel.feedDataContext()) != null) {
            return iFeedDataContextFeedDataContext.LIZLLL();
        }
        return -1;
    }

    @Override // X.C13F5
    public final Integer getCurIndex() {
        BaseListFragmentPanel baseListFragmentPanel;
        IFeedDataContext iFeedDataContextFeedDataContext;
        WeakReference<BaseListFragmentPanel> weakReference = LIZIZ;
        if (weakReference != null && (baseListFragmentPanel = weakReference.get()) != null && (iFeedDataContextFeedDataContext = baseListFragmentPanel.feedDataContext()) != null) {
            return Integer.valueOf(iFeedDataContextFeedDataContext.getCurrentPosition());
        }
        return null;
    }

    @Override // X.C13F5
    public final Integer getItemCount() {
        BaseListFragmentPanel baseListFragmentPanel;
        IFeedDataContext iFeedDataContextFeedDataContext;
        WeakReference<BaseListFragmentPanel> weakReference = LIZIZ;
        if (weakReference != null && (baseListFragmentPanel = weakReference.get()) != null && (iFeedDataContextFeedDataContext = baseListFragmentPanel.feedDataContext()) != null) {
            return Integer.valueOf(iFeedDataContextFeedDataContext.getItemCount());
        }
        return null;
    }

    @Override // X.C13F5
    public final Boolean isScrollDragging() {
        BaseListFragmentPanel baseListFragmentPanel;
        WeakReference<BaseListFragmentPanel> weakReference = LIZIZ;
        if (weakReference != null && (baseListFragmentPanel = weakReference.get()) != null) {
            return Boolean.valueOf(baseListFragmentPanel.isScrollDragging());
        }
        return null;
    }

    @Override // X.C13F5
    public final boolean LIZLLL(int i, List<Aweme> awemeList) {
        BaseListFragmentPanel baseListFragmentPanel;
        IFeedDataContext iFeedDataContextFeedDataContext;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        WeakReference<BaseListFragmentPanel> weakReference = LIZIZ;
        if (weakReference != null && (baseListFragmentPanel = weakReference.get()) != null && (iFeedDataContextFeedDataContext = baseListFragmentPanel.feedDataContext()) != null && iFeedDataContextFeedDataContext.LJ(i, "ad_rank", awemeList) != null) {
            return true;
        }
        return false;
    }

    @Override // X.C13F5
    public final boolean LJ(int i, Aweme aweme) {
        BaseListFragmentPanel baseListFragmentPanel;
        IFeedDataContext iFeedDataContextFeedDataContext;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        WeakReference<BaseListFragmentPanel> weakReference = LIZIZ;
        if (weakReference != null && (baseListFragmentPanel = weakReference.get()) != null && (iFeedDataContextFeedDataContext = baseListFragmentPanel.feedDataContext()) != null && iFeedDataContextFeedDataContext.LJIILL("ad_rank", aweme, i) != null) {
            return true;
        }
        return false;
    }

    @Override // X.C13F5
    public final void LJFF(String eventName, List<? extends Aweme> newItemList, int i, int i2, InterfaceC1234380i7N interfaceC1234380i7N) {
        BaseListFragmentPanel baseListFragmentPanel;
        IFeedDataContext iFeedDataContextFeedDataContext;
        ReplaceResult replaceResultLJIIIZ;
        int currentPosition;
        BaseListFragmentPanel baseListFragmentPanel2;
        IFeedDataContext iFeedDataContextFeedDataContext2;
        ReplaceResult replaceResultLJIIIZ2;
        BaseListFragmentPanel baseListFragmentPanel3;
        IFeedDataContext iFeedDataContextFeedDataContext3;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(newItemList, "newItemList");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) newItemList);
        WeakReference<BaseListFragmentPanel> weakReference = LIZIZ;
        if (weakReference != null && (baseListFragmentPanel = weakReference.get()) != null && (iFeedDataContextFeedDataContext = baseListFragmentPanel.feedDataContext()) != null && (replaceResultLJIIIZ = iFeedDataContextFeedDataContext.LJIIIZ(i, i2, "ad_rank", mutableList)) != null) {
            if (replaceResultLJIIIZ.LIZ == 0) {
                List<Aweme> list = replaceResultLJIIIZ.LIZLLL;
                WeakReference<BaseListFragmentPanel> weakReference2 = LIZIZ;
                if (weakReference2 != null && (baseListFragmentPanel3 = weakReference2.get()) != null && (iFeedDataContextFeedDataContext3 = baseListFragmentPanel3.feedDataContext()) != null) {
                    currentPosition = iFeedDataContextFeedDataContext3.getCurrentPosition() + 1;
                } else {
                    currentPosition = i - 1;
                }
                ArrayList arrayList = new ArrayList();
                List listLIZ = C0X6O.LIZ(list.subList(currentPosition, list.size()), arrayList);
                if (arrayList.size() != 0 && listLIZ != null) {
                    int size = list.size() - 1;
                    WeakReference<BaseListFragmentPanel> weakReference3 = LIZIZ;
                    if (weakReference3 != null && (baseListFragmentPanel2 = weakReference3.get()) != null && (iFeedDataContextFeedDataContext2 = baseListFragmentPanel2.feedDataContext()) != null && (replaceResultLJIIIZ2 = iFeedDataContextFeedDataContext2.LJIIIZ(currentPosition, size, "ad_rank", listLIZ)) != null && replaceResultLJIIIZ2.LIZ == 0) {
                        C0X6O.LIZIZ(eventName, arrayList);
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            C938320aPr.LIZIZ.LIZJ(42, (Aweme) it.next());
                        }
                        List<Aweme> list2 = replaceResultLJIIIZ2.LIZLLL;
                        Intrinsics.checkNotNullExpressionValue(list2, "getItems(...)");
                        interfaceC1234380i7N.onSuccess(list2);
                        return;
                    }
                    interfaceC1234380i7N.LIZ(replaceResultLJIIIZ.LIZJ, replaceResultLJIIIZ.LIZIZ);
                    return;
                }
                Intrinsics.checkNotNull(list);
                interfaceC1234380i7N.onSuccess(list);
                return;
            }
            interfaceC1234380i7N.LIZ(replaceResultLJIIIZ.LIZJ, replaceResultLJIIIZ.LIZIZ);
            return;
        }
        interfaceC1234380i7N.LIZ(null, "ReplaceResult is null");
    }
}
