package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.AbstractC1639400sed;
import X.C07VH;
import X.C1641900sif;
import X.C1642720sjz;
import X.C1643690slY;
import X.C1646760sqV;
import X.C1652140szB;
import X.C1652190szG;
import X.InterfaceC1652580szt;
import Y.AConsumerS120S0100000_33;
import com.bytedance.android.livesdk.gift.model.IBaseGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateLoadMoreState;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListPanelRepository;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS96S0201000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftListPagingService implements C07VH {
    public final GiftListPanelRepository a;
    public final HashMap<Integer, AutoRequestTimer> b;
    public C1652190szG c;
    public final HashMap<String, Boolean> d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        Iterator<Map.Entry<Integer, AutoRequestTimer>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            AutoRequestTimer value = it.next().getValue();
            Disposable disposable = value.LIZIZ;
            if (disposable != null) {
                disposable.dispose();
                value.LIZIZ = null;
            }
        }
        this.c = null;
    }

    public static final class AutoRequestTimer {
        public final int LIZ;
        public Disposable LIZIZ;
        public C1652190szG LIZJ;

        public AutoRequestTimer(int i) {
            this.LIZ = i;
        }

        public final void LIZ(Function1<? super C1652190szG, Unit> request) {
            Intrinsics.checkNotNullParameter(request, "request");
            if (this.LIZJ == null) {
                return;
            }
            this.LIZIZ = Observable.timer(this.LIZ, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS505S0200000_32((Function1) request, (Function1<? super C1652190szG, Unit>) this, (AutoRequestTimer) 134), 14));
        }
    }

    public GiftListPagingService(GiftListPanelRepository giftListPanelRepository) {
        Intrinsics.checkNotNullParameter(giftListPanelRepository, "giftListPanelRepository");
        this.a = giftListPanelRepository;
        this.b = new HashMap<>();
        this.d = new HashMap<>();
    }

    public final void LJII(C1652190szG param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.c = param;
        Iterator<Map.Entry<Integer, AutoRequestTimer>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            AutoRequestTimer value = it.next().getValue();
            value.getClass();
            value.LIZJ = param;
        }
    }

    public final boolean LIZJ(int i, long j) {
        String strValueOf;
        if (C1646760sqV.LJFF()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append(j);
            strValueOf = StringBuilderCache.release(sb);
        } else {
            strValueOf = String.valueOf(i);
        }
        Boolean bool = this.d.get(strValueOf);
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        return bool.booleanValue();
    }

    public final void LIZ(ReceiverType receiverType, List<Integer> pageTypeList) {
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        Intrinsics.checkNotNullParameter(pageTypeList, "pageTypeList");
        if (!((InterfaceC1652580szt) C1652140szB.LIZIZ.getValue(null, C1652140szB.LIZ[0])).getEnableAutoRequest()) {
            return;
        }
        Iterator<T> it = pageTypeList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            int autoRequestIntervalSecond = ((InterfaceC1652580szt) C1652140szB.LIZIZ.getValue(null, C1652140szB.LIZ[0])).getAutoRequestIntervalSecond();
            if (autoRequestIntervalSecond > 0 && LIZIZ(receiverType, iIntValue, -1L)) {
                AutoRequestTimer autoRequestTimer = this.b.get(Integer.valueOf(iIntValue));
                if (autoRequestTimer == null) {
                    autoRequestTimer = new AutoRequestTimer(autoRequestIntervalSecond);
                    C1652190szG c1652190szG = this.c;
                    if (c1652190szG != null) {
                        LJII(c1652190szG);
                    }
                    this.b.put(Integer.valueOf(iIntValue), autoRequestTimer);
                }
                Disposable disposable = autoRequestTimer.LIZIZ;
                if (disposable != null && !disposable.isDisposed()) {
                    Disposable disposable2 = autoRequestTimer.LIZIZ;
                    if (disposable2 != null) {
                        disposable2.dispose();
                        autoRequestTimer.LIZIZ = null;
                    }
                    autoRequestTimer.LIZ(new ALambdaS96S0201000_53(this, receiverType, iIntValue, 1));
                } else {
                    autoRequestTimer.LIZ(new ALambdaS96S0201000_53(this, receiverType, iIntValue, 0));
                }
            }
        }
    }

    public final void LIZLLL(ReceiverType receiverType, int i, long j) {
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        C1652190szG c1652190szG = this.c;
        if (c1652190szG != null) {
            LJFF(c1652190szG, receiverType, i, j);
        }
    }

    public final boolean LIZIZ(ReceiverType receiverType, int i, long j) {
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        C1643690slY c1643690slYLIZLLL = this.a.LIZLLL(receiverType, i, j);
        if (c1643690slYLIZLLL != null && (!c1643690slYLIZLLL.LIZJ.isEmpty())) {
            List<IBaseGift> list = c1643690slYLIZLLL.LIZJ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((IBaseGift) it.next()).getId()));
            }
            if (((Number) CollectionsKt___CollectionsKt.last((List) arrayList)).longValue() != c1643690slYLIZLLL.LIZLLL) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJFF(C1652190szG c1652190szG, ReceiverType receiverType, int i, long j) {
        final String strValueOf;
        int iIntValue;
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        C1643690slY c1643690slYLIZLLL = this.a.LIZLLL(receiverType, i, j);
        if (C1646760sqV.LJFF()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append(j);
            strValueOf = StringBuilderCache.release(sb);
        } else {
            strValueOf = String.valueOf(i);
        }
        if (c1643690slYLIZLLL != null && !c1643690slYLIZLLL.LIZJ.isEmpty() && ((IBaseGift) CollectionsKt___CollectionsKt.last((List) c1643690slYLIZLLL.LIZJ)).getId() != c1643690slYLIZLLL.LIZLLL) {
            C1642720sjz c1642720sjzLJ = C1641900sif.LJ();
            if (c1642720sjzLJ != null) {
                c1642720sjzLJ.LIZ(new UpdateLoadMoreState(true, i, Long.valueOf(j)));
            }
            this.d.put(strValueOf, Boolean.TRUE);
            List<IBaseGift> list = c1643690slYLIZLLL.LIZJ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((IBaseGift) it.next()).getId()));
            }
            int iIndexOf = arrayList.indexOf(Long.valueOf(c1643690slYLIZLLL.LIZLLL));
            Integer num = ((InterfaceC1652580szt) C1652140szB.LIZIZ.getValue(null, C1652140szB.LIZ[0])).getCountPerPageMap().get(String.valueOf(i));
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 50;
            }
            List listSubList = arrayList.subList(iIndexOf + 1, Math.min(arrayList.size(), iIndexOf + iIntValue));
            GiftListRepo giftListRepo = GiftListRepo.LIZ;
            GiftListRepo.LJIIJ(new AbstractC1639400sed() { // from class: X.0svZ
                @Override // X.AbstractC1639400sed
                public final void LIZ() {
                    this.LIZ.d.put(strValueOf, Boolean.FALSE);
                }

                @Override // X.AbstractC1639400sed
                public final void LIZIZ(List<IGiftPage> list2) {
                    this.LIZ.d.put(strValueOf, Boolean.FALSE);
                }
            }, c1652190szG.LIZ, c1652190szG.LIZIZ, c1652190szG.LIZJ, 12, c1652190szG.LIZLLL, c1652190szG.LJ, c1652190szG.LJFF, c1652190szG.LJI, c1652190szG.LJII, c1652190szG.LJIIIIZZ, listSubList, null, Integer.valueOf(i), j, null, null, false, 233472);
            return;
        }
        C1642720sjz c1642720sjzLJ2 = C1641900sif.LJ();
        if (c1642720sjzLJ2 != null) {
            c1642720sjzLJ2.LIZ(new UpdateLoadMoreState(false, i, Long.valueOf(j)));
        }
        this.d.put(strValueOf, Boolean.FALSE);
    }
}
