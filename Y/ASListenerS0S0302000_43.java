package Y;

import X.C1486800ogV;
import X.C15979067i;
import X.C1640940sh7;
import X.C1644670sn8;
import X.C1645650soi;
import X.C1645660soj;
import X.C180L;
import X.C180M;
import X.C180R;
import X.C180S;
import X.InterfaceC1162704Zy;
import X.InterfaceC1458510nws;
import X.InterfaceC15980067j;
import X.InterfaceC1634720sX5;
import X.InterfaceC1640640sgd;
import X.InterfaceC1642330sjM;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.format.revenue.scope.FormatRevenueInstanceScope;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.gift.platform.format.panel.adapter.FormatGiftDialogViewPagerAdapter;
import com.bytedance.android.livesdk.gift.vs.panel.adapter.VSGiftDialogViewPagerAdapter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes39.dex */
public class ASListenerS0S0302000_43 extends RecyclerView.OnScrollListener {
    public final int $t;
    public int i3;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS0S0302000_43 aSListenerS0S0302000_43, RecyclerView recyclerView, int i) {
        List<AbsPanel<?>> list;
        int iIntValue;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value;
        InterfaceC1458510nws interfaceC1458510nws;
        String strSeasonId;
        IRoom iRoomK6;
        IEpisodeExtraInfo episodeExtra;
        Episode episodeUV0;
        FormatRevenueInstanceScope scope;
        FormatRevenueInstanceScope scope2;
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        aSListenerS0S0302000_43.i3 = i;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        InterfaceC1458510nws interfaceC1458510nws2 = null;
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            ((FormatGiftDialogViewPagerAdapter) aSListenerS0S0302000_43.l2).LJJIIZI(linearLayoutManager.findFirstCompletelyVisibleItemPosition(), linearLayoutManager.findLastCompletelyVisibleItemPosition());
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ((TransmitHandler) aSListenerS0S0302000_43.l0).postDelayed((C180L) aSListenerS0S0302000_43.l1, 20L);
                    return;
                }
                return;
            }
            ((FormatGiftDialogViewPagerAdapter) aSListenerS0S0302000_43.l2).j = System.currentTimeMillis();
            return;
        }
        if (Intrinsics.areEqual(((FormatGiftDialogViewPagerAdapter) aSListenerS0S0302000_43.l2).f, new IntRange(-1, -1))) {
            return;
        }
        FormatGiftDialogViewPagerAdapter formatGiftDialogViewPagerAdapter = (FormatGiftDialogViewPagerAdapter) aSListenerS0S0302000_43.l2;
        if (Intrinsics.areEqual(formatGiftDialogViewPagerAdapter.f, ((LinkedHashMap) formatGiftDialogViewPagerAdapter.i).get(Integer.valueOf(aSListenerS0S0302000_43.i4)))) {
            return;
        }
        FormatGiftDialogViewPagerAdapter formatGiftDialogViewPagerAdapter2 = (FormatGiftDialogViewPagerAdapter) aSListenerS0S0302000_43.l2;
        if (formatGiftDialogViewPagerAdapter2.a.a != null) {
            int i2 = aSListenerS0S0302000_43.i4;
            if (GiftUtilsKt.LJIJI()) {
                IntRange intRange = new IntRange((formatGiftDialogViewPagerAdapter2.f.getFirst() / 4) + 1, (formatGiftDialogViewPagerAdapter2.f.getLast() / 4) + 1);
                int last = (formatGiftDialogViewPagerAdapter2.f.getLast() - formatGiftDialogViewPagerAdapter2.f.getFirst()) + 1;
                long jCurrentTimeMillis = (System.currentTimeMillis() - formatGiftDialogViewPagerAdapter2.j) / 1000;
                boolean zLJIILLIIL = GiftUtilsKt.LJIILLIIL();
                ScopeManager scopeManager = ScopeManager.LIZ;
                InterfaceC1634720sX5 interfaceC1634720sX5 = C1640940sh7.LIZ;
                if (interfaceC1634720sX5 != null && (scope2 = interfaceC1634720sX5.getScope()) != null) {
                    scopeManager.getClass();
                    interfaceC1458510nws = (InterfaceC1458510nws) ScopeManager.LJFF(scope2, InterfaceC1642330sjM.class);
                } else {
                    interfaceC1458510nws = null;
                }
                InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) interfaceC1458510nws;
                InterfaceC1634720sX5 interfaceC1634720sX52 = C1640940sh7.LIZ;
                if (interfaceC1634720sX52 != null && (scope = interfaceC1634720sX52.getScope()) != null) {
                    scopeManager.getClass();
                    interfaceC1458510nws2 = (InterfaceC1458510nws) ScopeManager.LJFF(scope, InterfaceC1640640sgd.class);
                }
                InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) interfaceC1458510nws2;
                if ((interfaceC1640640sgd == null || (episodeUV0 = interfaceC1640640sgd.UV0()) == null || (strSeasonId = episodeUV0.getSeasonIdFlex()) == null) && (interfaceC1642330sjM == null || (iRoomK6 = interfaceC1642330sjM.k6()) == null || (episodeExtra = iRoomK6.getEpisodeExtra()) == null || (strSeasonId = episodeExtra.seasonId()) == null)) {
                    strSeasonId = "";
                }
                C1645650soi.LJJIII(i2, intRange, last, jCurrentTimeMillis, zLJIILLIIL ? 1 : 0, strSeasonId);
            } else if (GiftUtilsKt.LJIIZILJ()) {
                C180S c180s = (C180S) ((LinkedHashMap) formatGiftDialogViewPagerAdapter2.e).get(Integer.valueOf(i2));
                if (c180s != null && (list = c180s.b) != null) {
                    GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                    if (giftContextLIZIZ != null && (interfaceC1162704ZyDl1 = giftContextLIZIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null) {
                        iIntValue = value.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    CollectionsKt___CollectionsKt.getOrNull(list, iIntValue);
                }
                C1645660soj.LIZ(i2, new IntRange((formatGiftDialogViewPagerAdapter2.f.getFirst() / 4) + 1, (formatGiftDialogViewPagerAdapter2.f.getLast() / 4) + 1), (formatGiftDialogViewPagerAdapter2.f.getLast() - formatGiftDialogViewPagerAdapter2.f.getFirst()) + 1, (System.currentTimeMillis() - formatGiftDialogViewPagerAdapter2.j) / 1000);
            }
        }
        FormatGiftDialogViewPagerAdapter formatGiftDialogViewPagerAdapter3 = (FormatGiftDialogViewPagerAdapter) aSListenerS0S0302000_43.l2;
        IntRange intRange2 = (IntRange) ((LinkedHashMap) formatGiftDialogViewPagerAdapter3.i).get(Integer.valueOf(aSListenerS0S0302000_43.i4));
        if (intRange2 == null) {
            intRange2 = new IntRange(-1, -1);
        }
        formatGiftDialogViewPagerAdapter3.f = intRange2;
    }

    public static final void onScrollStateChanged$1(ASListenerS0S0302000_43 aSListenerS0S0302000_43, RecyclerView recyclerView, int i) {
        List<AbsPanel<?>> list;
        int iIntValue;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value;
        String strSeasonId;
        IRoom iRoomK6;
        IEpisodeExtraInfo episodeExtra;
        Episode episodeUV0;
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        aSListenerS0S0302000_43.i3 = i;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            ((VSGiftDialogViewPagerAdapter) aSListenerS0S0302000_43.l2).LJJIIZI(linearLayoutManager.findFirstCompletelyVisibleItemPosition(), linearLayoutManager.findLastCompletelyVisibleItemPosition());
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ((TransmitHandler) aSListenerS0S0302000_43.l0).postDelayed((C180M) aSListenerS0S0302000_43.l1, 20L);
                    return;
                }
                return;
            }
            ((VSGiftDialogViewPagerAdapter) aSListenerS0S0302000_43.l2).k = System.currentTimeMillis();
            return;
        }
        if (Intrinsics.areEqual(((VSGiftDialogViewPagerAdapter) aSListenerS0S0302000_43.l2).g, new IntRange(-1, -1))) {
            return;
        }
        VSGiftDialogViewPagerAdapter vSGiftDialogViewPagerAdapter = (VSGiftDialogViewPagerAdapter) aSListenerS0S0302000_43.l2;
        if (Intrinsics.areEqual(vSGiftDialogViewPagerAdapter.g, ((LinkedHashMap) vSGiftDialogViewPagerAdapter.j).get(Integer.valueOf(aSListenerS0S0302000_43.i4)))) {
            return;
        }
        VSGiftDialogViewPagerAdapter vSGiftDialogViewPagerAdapter2 = (VSGiftDialogViewPagerAdapter) aSListenerS0S0302000_43.l2;
        if (vSGiftDialogViewPagerAdapter2.a.a != null) {
            int i2 = aSListenerS0S0302000_43.i4;
            if (GiftUtilsKt.LJIJI()) {
                IntRange intRange = new IntRange((vSGiftDialogViewPagerAdapter2.g.getFirst() / 4) + 1, (vSGiftDialogViewPagerAdapter2.g.getLast() / 4) + 1);
                int last = (vSGiftDialogViewPagerAdapter2.g.getLast() - vSGiftDialogViewPagerAdapter2.g.getFirst()) + 1;
                long jCurrentTimeMillis = (System.currentTimeMillis() - vSGiftDialogViewPagerAdapter2.k) / 1000;
                boolean zLJIILLIIL = GiftUtilsKt.LJIILLIIL();
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
                if ((interfaceC1640640sgd == null || (episodeUV0 = interfaceC1640640sgd.UV0()) == null || (strSeasonId = episodeUV0.getSeasonIdFlex()) == null) && (interfaceC1642330sjM == null || (iRoomK6 = interfaceC1642330sjM.k6()) == null || (episodeExtra = iRoomK6.getEpisodeExtra()) == null || (strSeasonId = episodeExtra.seasonId()) == null)) {
                    strSeasonId = "";
                }
                C1645650soi.LJJIII(i2, intRange, last, jCurrentTimeMillis, zLJIILLIIL ? 1 : 0, strSeasonId);
            } else if (GiftUtilsKt.LJIIZILJ()) {
                C180R c180r = (C180R) ((LinkedHashMap) vSGiftDialogViewPagerAdapter2.f).get(Integer.valueOf(i2));
                if (c180r != null && (list = c180r.b) != null) {
                    GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                    if (giftContextLIZIZ != null && (interfaceC1162704ZyDl1 = giftContextLIZIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null) {
                        iIntValue = value.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    CollectionsKt___CollectionsKt.getOrNull(list, iIntValue);
                }
                C1645660soj.LIZ(i2, new IntRange((vSGiftDialogViewPagerAdapter2.g.getFirst() / 4) + 1, (vSGiftDialogViewPagerAdapter2.g.getLast() / 4) + 1), (vSGiftDialogViewPagerAdapter2.g.getLast() - vSGiftDialogViewPagerAdapter2.g.getFirst()) + 1, (System.currentTimeMillis() - vSGiftDialogViewPagerAdapter2.k) / 1000);
            }
        }
        VSGiftDialogViewPagerAdapter vSGiftDialogViewPagerAdapter3 = (VSGiftDialogViewPagerAdapter) aSListenerS0S0302000_43.l2;
        IntRange intRange2 = (IntRange) ((LinkedHashMap) vSGiftDialogViewPagerAdapter3.j).get(Integer.valueOf(aSListenerS0S0302000_43.i4));
        if (intRange2 == null) {
            intRange2 = new IntRange(-1, -1);
        }
        vSGiftDialogViewPagerAdapter3.g = intRange2;
    }

    public ASListenerS0S0302000_43(final RecyclerView recyclerView, FormatGiftDialogViewPagerAdapter formatGiftDialogViewPagerAdapter, int i, int i2) {
        this.$t = i2;
        this.l2 = formatGiftDialogViewPagerAdapter;
        this.i4 = i;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "FormatGiftDialogViewPagerAdapter$createRecyclerView$1$1_<init>_cancelHandler");
        this.l0 = transmitHandler;
        this.l1 = new Runnable() { // from class: X.180L
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.i3 = -1;
                recyclerView.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
        };
        this.i3 = -1;
    }

    public static final void onScrolled$0(ASListenerS0S0302000_43 aSListenerS0S0302000_43, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0 || i2 != 0) {
            ((FormatGiftDialogViewPagerAdapter) aSListenerS0S0302000_43.l2).LJJIIZ(recyclerView, aSListenerS0S0302000_43.i4, false, true);
        }
        QmiHandler.removeCallbacks2((TransmitHandler) aSListenerS0S0302000_43.l0, (C180L) aSListenerS0S0302000_43.l1);
        if (aSListenerS0S0302000_43.i3 == 2) {
            ((TransmitHandler) aSListenerS0S0302000_43.l0).postDelayed((C180L) aSListenerS0S0302000_43.l1, 20L);
        }
    }

    public static final void onScrolled$1(ASListenerS0S0302000_43 aSListenerS0S0302000_43, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0 || i2 != 0) {
            ((VSGiftDialogViewPagerAdapter) aSListenerS0S0302000_43.l2).LJJIIZ(recyclerView, aSListenerS0S0302000_43.i4, false, true);
        }
        QmiHandler.removeCallbacks2((TransmitHandler) aSListenerS0S0302000_43.l0, (C180M) aSListenerS0S0302000_43.l1);
        if (aSListenerS0S0302000_43.i3 == 2) {
            ((TransmitHandler) aSListenerS0S0302000_43.l0).postDelayed((C180M) aSListenerS0S0302000_43.l1, 20L);
        }
    }

    public ASListenerS0S0302000_43(final RecyclerView recyclerView, VSGiftDialogViewPagerAdapter vSGiftDialogViewPagerAdapter, int i, int i2) {
        this.$t = i2;
        this.l2 = vSGiftDialogViewPagerAdapter;
        this.i4 = i;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "VSGiftDialogViewPagerAdapter$createRecyclerView$1$1_<init>_cancelHandler");
        this.l0 = transmitHandler;
        this.l1 = new Runnable() { // from class: X.180M
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.i3 = -1;
                recyclerView.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
        };
        this.i3 = -1;
    }
}
