package X;

import android.util.SparseIntArray;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.RipsSessionListAdapter;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import java.util.TreeSet;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yS7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862280yS7 {
    public static final SparseIntArray LIZ = new SparseIntArray();
    public static String LIZIZ = "";
    public static final TreeSet<Integer> LIZJ = new TreeSet<>();
    public static long LIZLLL;
    public static int LJ;
    public static boolean LJFF;
    public static boolean LJI;

    public static void LIZ(int i, RecyclerView recyclerView, RipsSessionListAdapter adapter, Function1 function1) {
        RecyclerView.LayoutManager layoutManager;
        int i2;
        int i3;
        UnreadState.UnreadStyle unreadStyleLIZJ;
        UnreadState unreadStateLIZIZ;
        UnreadState.UnreadStyle unreadStyleLIZJ2;
        int iLIZLLL;
        UnreadState.UnreadStyle unreadStyleLIZJ3;
        int iLIZLLL2;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        LJ = i;
        if (i > 10) {
            return;
        }
        LIZIZ = "";
        List<T> list = adapter.mItems;
        if (list != 0 && list.size() != 0) {
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            if (linearLayoutManager == null) {
                return;
            }
            int iLIZ = C1738730vEq.LIZ();
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition >= 0 && iFindFirstVisibleItemPosition < adapter.getBasicItemCount() && adapter.getItemViewType(iFindFirstVisibleItemPosition) == 10102) {
                i2 = iFindFirstVisibleItemPosition + 1;
            } else {
                i2 = iFindFirstVisibleItemPosition;
            }
            int i4 = i2 + 1;
            while (i4 < list.size()) {
                Object obj = list.get(i4);
                if (obj instanceof InterfaceC1857730yKm) {
                    UnreadState unreadStateLIZIZ2 = ((InterfaceC1857730yKm) obj).LIZIZ();
                    if (iLIZ > 0) {
                        if (unreadStateLIZIZ2 != null && unreadStateLIZIZ2.LIZJ() == UnreadState.UnreadStyle.Number && unreadStateLIZIZ2.LIZLLL() > 0) {
                            i3 = i4;
                            break;
                        }
                    } else if (unreadStateLIZIZ2 != null && unreadStateLIZIZ2.LIZJ() == UnreadState.UnreadStyle.Dot && unreadStateLIZIZ2.LIZLLL() > 0) {
                        i3 = i4;
                        break;
                    }
                }
                i4++;
                if (function1 != null && i4 == list.size() && iLIZ > 0) {
                    int i5 = 0;
                    for (Object obj2 : list) {
                        if (obj2 instanceof InterfaceC1857730yKm) {
                            InterfaceC1857730yKm interfaceC1857730yKm = (InterfaceC1857730yKm) obj2;
                            UnreadState unreadStateLIZIZ3 = interfaceC1857730yKm.LIZIZ();
                            if (unreadStateLIZIZ3 != null) {
                                unreadStyleLIZJ3 = unreadStateLIZIZ3.LIZJ();
                            } else {
                                unreadStyleLIZJ3 = null;
                            }
                            if (unreadStyleLIZJ3 == UnreadState.UnreadStyle.Number) {
                                UnreadState unreadStateLIZIZ4 = interfaceC1857730yKm.LIZIZ();
                                if (unreadStateLIZIZ4 != null) {
                                    iLIZLLL2 = unreadStateLIZIZ4.LIZLLL();
                                } else {
                                    iLIZLLL2 = 0;
                                }
                                i5 += iLIZLLL2;
                            }
                        }
                    }
                    if (iLIZ > i5) {
                        LIZLLL = ((Number) function1.invoke("scrollToUnreadSessionPosition2_loadMore")).longValue();
                        IMLog2.LJIIJ(IMModuleTag.TAB_CLICK_TO_UNREAD, "ScrollSessionListUtils_scrollToUnreadSessionPosition2 trigger loadMore", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("loadMoreOpId", Long.valueOf(LIZLLL))));
                        return;
                    }
                }
            }
            i3 = -1;
            IMLog2.LJIIJ(IMModuleTag.TAB_CLICK_TO_UNREAD, "ScrollSessionListUtils_scrollToUnreadSessionPosition2", MapsKt__MapsKt.mapOf(TuplesKt.to("objectList", Integer.valueOf(list.size())), TuplesKt.to("i", Integer.valueOf(i4)), TuplesKt.to("positionOfShow", Integer.valueOf(i3)), TuplesKt.to("first", Integer.valueOf(iFindFirstVisibleItemPosition)), TuplesKt.to("visibleFirst", Integer.valueOf(i2)), TuplesKt.to("last", Integer.valueOf(iFindLastVisibleItemPosition)), TuplesKt.to("headViewCount", String.valueOf(0)), TuplesKt.to("isDoubleClick", String.valueOf(false))));
            if (i3 != -1) {
                if (function1 != null && iLIZ > 0) {
                    int i6 = 0;
                    for (Object obj3 : list) {
                        if (obj3 instanceof InterfaceC1857730yKm) {
                            InterfaceC1857730yKm interfaceC1857730yKm2 = (InterfaceC1857730yKm) obj3;
                            UnreadState unreadStateLIZIZ5 = interfaceC1857730yKm2.LIZIZ();
                            if (unreadStateLIZIZ5 != null) {
                                unreadStyleLIZJ2 = unreadStateLIZIZ5.LIZJ();
                            } else {
                                unreadStyleLIZJ2 = null;
                            }
                            if (unreadStyleLIZJ2 == UnreadState.UnreadStyle.Number) {
                                UnreadState unreadStateLIZIZ6 = interfaceC1857730yKm2.LIZIZ();
                                if (unreadStateLIZIZ6 != null) {
                                    iLIZLLL = unreadStateLIZIZ6.LIZLLL();
                                } else {
                                    iLIZLLL = 0;
                                }
                                i6 += iLIZLLL;
                            }
                        }
                    }
                    if (iLIZ > i6) {
                        int i7 = i3 + 1;
                        int size = list.size();
                        while (true) {
                            if (i7 < size) {
                                Object obj4 = list.get(i7);
                                if (obj4 instanceof InterfaceC1857730yKm) {
                                    InterfaceC1857730yKm interfaceC1857730yKm3 = (InterfaceC1857730yKm) obj4;
                                    UnreadState unreadStateLIZIZ7 = interfaceC1857730yKm3.LIZIZ();
                                    if (unreadStateLIZIZ7 != null) {
                                        unreadStyleLIZJ = unreadStateLIZIZ7.LIZJ();
                                    } else {
                                        unreadStyleLIZJ = null;
                                    }
                                    if (unreadStyleLIZJ == UnreadState.UnreadStyle.Number && (unreadStateLIZIZ = interfaceC1857730yKm3.LIZIZ()) != null && unreadStateLIZIZ.LIZLLL() > 0) {
                                        break;
                                    }
                                }
                                i7++;
                            } else {
                                function1.invoke("scrollToUnreadSessionPosition2_loadMore_preload");
                                IMLog2.LJIIJ(IMModuleTag.TAB_CLICK_TO_UNREAD, "ScrollSessionListUtils_scrollToUnreadSessionPosition2 trigger loadMore for preload", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("loadMoreOpId", Long.valueOf(LIZLLL))));
                                break;
                            }
                        }
                    }
                }
                if (i3 != -1) {
                    LIZIZ(recyclerView, adapter, iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition, i3);
                    return;
                }
            }
            LIZIZ(recyclerView, adapter, iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(final androidx.recyclerview.widget.RecyclerView r11, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.RipsSessionListAdapter r12, int r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1862280yS7.LIZIZ(androidx.recyclerview.widget.RecyclerView, com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.RipsSessionListAdapter, int, int, int):void");
    }
}
