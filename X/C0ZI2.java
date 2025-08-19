package X;

import Y.AObjectS159S0100000_21;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.mob.SearchResultStatistics;
import com.ss.android.ugc.aweme.discover.model.SearchChallenge;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZI2, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZI2 extends C901390ZHq implements C0ZHJ {
    public boolean d;

    @Override // X.C0ZHJ
    public final void LJ(boolean z) {
    }

    @Override // X.C0ZHJ
    public final void onCreate(Bundle bundle) {
    }

    @Override // X.C0ZHJ
    public final void onDestroy() {
    }

    @Override // X.C0ZHJ
    public final void onDestroyView() {
    }

    @Override // X.C0ZHJ
    public final void onPause() {
    }

    @Override // X.C0ZHJ
    public final void onResume() {
    }

    @Override // X.C0ZHJ
    public final void onStart() {
    }

    @Override // X.C0ZHJ
    public final void onStop() {
    }

    @Override // X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        if (z != this.d) {
            this.d = z;
        }
    }

    @Override // X.C901390ZHq, X.C0ZHN
    public final void LJIIJJI(C901330ZHk moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LJIIJJI(moduleContext);
        final C0ZF3 c0zf3 = moduleContext.LJIILJJIL;
        if (c0zf3 != null) {
            c0zf3.J(new C900590ZEo() { // from class: X.0ZI4
                @Override // X.C900590ZEo, X.C0ZFA
                public final void onScrollStateChanged(int i) {
                    C0ZI2 c0zi2 = this.b;
                    C0ZF3 cachalotEngine = c0zf3;
                    c0zi2.getClass();
                    Intrinsics.checkNotNullParameter(cachalotEngine, "cachalotEngine");
                    if (i == 0) {
                        C0ZI2.LJIJI(cachalotEngine);
                    }
                }
            });
            ViewTreeObserver viewTreeObserver = c0zf3.LJJIIZI().getViewTreeObserver();
            Intrinsics.checkNotNullExpressionValue(viewTreeObserver, "getViewTreeObserver(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0ZI3
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    if (this.a.d && C0ZI2.LJIJI(c0zf3)) {
                        ViewTreeObserver viewTreeObserver2 = c0zf3.LJJIIZI().getViewTreeObserver();
                        Intrinsics.checkNotNullExpressionValue(viewTreeObserver2, "getViewTreeObserver(...)");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                }
            });
        }
    }

    public static boolean LJIJI(C0ZF3 cachalotEngine) {
        Integer num;
        ArrayList arrayList;
        List<FeedStructModel> flatList;
        Object data;
        SearchChallenge searchChallenge;
        Intrinsics.checkNotNullParameter(cachalotEngine, "cachalotEngine");
        Pair<Integer, Integer> pairLIZIZ = C0MF9.LIZIZ(cachalotEngine.LJJIIZI());
        Intrinsics.checkNotNullExpressionValue(pairLIZIZ, "getVisibleItemRange(...)");
        Integer num2 = pairLIZIZ.first;
        int size = 0;
        if (num2 == null || pairLIZIZ.second == null || num2.intValue() == -1 || ((num = pairLIZIZ.second) != null && num.intValue() == -1)) {
            return false;
        }
        Integer num3 = pairLIZIZ.first;
        Intrinsics.checkNotNull(num3);
        int iIntValue = num3.intValue();
        Integer num4 = pairLIZIZ.second;
        Intrinsics.checkNotNull(num4);
        int iIntValue2 = num4.intValue();
        try {
            FeedModel feedModel = cachalotEngine.s;
            List listSubList = null;
            if (feedModel != null && (flatList = feedModel.getFlatList()) != null) {
                arrayList = new ArrayList();
                Iterator<T> it = flatList.iterator();
                while (it.hasNext()) {
                    BusinessDataItem businessDataItem = ((FeedStructModel) it.next()).getBusinessDataItem();
                    if (businessDataItem != null) {
                        data = businessDataItem.getData();
                    } else {
                        data = null;
                    }
                    if ((data instanceof SearchChallenge) && (searchChallenge = (SearchChallenge) data) != null) {
                        arrayList.add(searchChallenge);
                    }
                }
            } else {
                arrayList = null;
            }
            if (iIntValue >= 0 && iIntValue <= iIntValue2) {
                if (arrayList != null) {
                    size = arrayList.size();
                }
                if (iIntValue2 <= size) {
                    SearchResultStatistics searchResultStatistics = SearchResultStatistics.INSTANCE;
                    if (arrayList != null) {
                        listSubList = arrayList.subList(iIntValue, iIntValue2);
                    }
                    searchResultStatistics.addShownList(listSubList);
                    return true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.ass2.mod.mob29.bui11", "oitsho7", "java/lang/Exception", ProfileManager.VERSION);
        }
        return true;
    }

    @Override // X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1196770h8i<C0ZJ2> c1196770h8i = LJIILLIIL().LJII;
        if (c1196770h8i != null) {
            c1196770h8i.LIZ(LJIILLIIL().LIZIZ, new AObjectS159S0100000_21(this, 381));
        }
    }

    @Override // X.C0ZHJ
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
