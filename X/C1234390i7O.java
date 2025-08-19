package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i7O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234390i7O implements C13F5 {
    public static final C1234390i7O LIZ = new C1234390i7O();
    public static WeakReference<BaseListFragmentPanel> LIZIZ;

    @Override // X.C13F5
    public final Aweme LIZIZ(int i) {
        return null;
    }

    @Override // X.C13F5
    public final List<Aweme> LIZ() {
        BaseListFragmentPanel baseListFragmentPanel;
        InterfaceC202373140i adapter;
        WeakReference<BaseListFragmentPanel> weakReference = LIZIZ;
        if (weakReference != null && (baseListFragmentPanel = weakReference.get()) != null && (adapter = baseListFragmentPanel.getAdapter()) != null) {
            return adapter.getItems();
        }
        return null;
    }

    @Override // X.C13F5
    public final int LIZJ() {
        C1968307gc c1968307gc;
        WeakReference<BaseListFragmentPanel> weakReference = LIZIZ;
        BaseListFragmentPanel baseListFragmentPanel = null;
        if (weakReference != null) {
            baseListFragmentPanel = weakReference.get();
        }
        if ((baseListFragmentPanel instanceof C1231970i3U) && baseListFragmentPanel != null && (c1968307gc = baseListFragmentPanel.maxVisitIndexWithShrinkProvider) != null) {
            return c1968307gc.LIZ;
        }
        return -1;
    }

    @Override // X.C13F5
    public final Integer getCurIndex() {
        BaseListFragmentPanel baseListFragmentPanel;
        WeakReference<BaseListFragmentPanel> weakReference = LIZIZ;
        if (weakReference != null && (baseListFragmentPanel = weakReference.get()) != null) {
            return Integer.valueOf(baseListFragmentPanel.getCurIndex());
        }
        return null;
    }

    @Override // X.C13F5
    public final Integer getItemCount() {
        BaseListFragmentPanel baseListFragmentPanel;
        WeakReference<BaseListFragmentPanel> weakReference = LIZIZ;
        if (weakReference != null && (baseListFragmentPanel = weakReference.get()) != null) {
            return Integer.valueOf(baseListFragmentPanel.getItemCount());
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
    public final void LJFF(final String eventName, List<? extends Aweme> newItemList, final int i, int i2, final InterfaceC1234380i7N interfaceC1234380i7N) {
        final InterfaceC1972907hM interfaceC1972907hM;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(newItemList, "newItemList");
        WeakReference<BaseListFragmentPanel> weakReference = LIZIZ;
        InterfaceC928600aAB interfaceC928600aAB = null;
        if (weakReference != null) {
            interfaceC928600aAB = (BaseListFragmentPanel) weakReference.get();
        }
        if ((interfaceC928600aAB instanceof InterfaceC1972907hM) && (interfaceC1972907hM = (InterfaceC1972907hM) interfaceC928600aAB) != null) {
            interfaceC1972907hM.replaceItems(newItemList, i, i2, new InterfaceC999670c0o() { // from class: X.0i7L
                @Override // X.InterfaceC999670c0o
                public final void onSuccess(List<? extends Aweme> currentItemList) {
                    int curIndex;
                    BaseListFragmentPanel baseListFragmentPanel;
                    Intrinsics.checkNotNullParameter(currentItemList, "currentItemList");
                    final ArrayList arrayList = new ArrayList();
                    WeakReference<BaseListFragmentPanel> weakReference2 = C1234390i7O.LIZIZ;
                    if (weakReference2 != null && (baseListFragmentPanel = weakReference2.get()) != null) {
                        curIndex = baseListFragmentPanel.getCurIndex() + 1;
                    } else {
                        curIndex = i - 1;
                    }
                    List<? extends Aweme> listLIZ = C0X6O.LIZ(currentItemList.subList(curIndex, currentItemList.size()), arrayList);
                    int size = currentItemList.size() - 1;
                    if (arrayList.size() != 0 && listLIZ != null) {
                        InterfaceC1972907hM interfaceC1972907hM2 = interfaceC1972907hM;
                        final String str = eventName;
                        final InterfaceC1234380i7N interfaceC1234380i7N2 = interfaceC1234380i7N;
                        interfaceC1972907hM2.replaceItems(listLIZ, curIndex, size, new InterfaceC999670c0o() { // from class: X.0i7M
                            @Override // X.InterfaceC999670c0o
                            public final void onSuccess(List<? extends Aweme> currentItemList2) {
                                Intrinsics.checkNotNullParameter(currentItemList2, "currentItemList");
                                C0X6O.LIZIZ(str, arrayList);
                                Iterator<T> it = arrayList.iterator();
                                while (it.hasNext()) {
                                    C938320aPr.LIZIZ.LIZJ(42, (Aweme) it.next());
                                }
                                InterfaceC1234380i7N interfaceC1234380i7N3 = interfaceC1234380i7N2;
                                if (interfaceC1234380i7N3 != null) {
                                    interfaceC1234380i7N3.onSuccess(currentItemList2);
                                }
                            }

                            @Override // X.InterfaceC999670c0o
                            public final void LIZ(Exception exc, String str2) {
                                InterfaceC1234380i7N interfaceC1234380i7N3 = interfaceC1234380i7N2;
                                if (interfaceC1234380i7N3 != null) {
                                    interfaceC1234380i7N3.LIZ(exc, str2);
                                }
                            }
                        });
                        return;
                    }
                    InterfaceC1234380i7N interfaceC1234380i7N3 = interfaceC1234380i7N;
                    if (interfaceC1234380i7N3 == null) {
                        return;
                    }
                    interfaceC1234380i7N3.onSuccess(currentItemList);
                }

                @Override // X.InterfaceC999670c0o
                public final void LIZ(Exception exc, String str) {
                    InterfaceC1234380i7N interfaceC1234380i7N2 = interfaceC1234380i7N;
                    if (interfaceC1234380i7N2 != null) {
                        interfaceC1234380i7N2.LIZ(exc, str);
                    }
                }
            });
        }
    }
}
