package com.bytedance.android.live.liveinteract.plantform.datamerge;

import X.AbstractC664820Pvh;
import X.C0CHK;
import X.C0CHZ;
import X.C309360Bxj;
import X.C666250Py0;
import X.InterfaceC1162204Zt;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LinkRoomFightWindowListHelper extends WindowListHelper {
    public final C0CHZ LJIIL;
    public final C0CHK LJIILIIL;

    @Override // com.bytedance.android.live.liveinteract.plantform.datamerge.WindowListHelper
    public final void LJIJ() {
        RxUtilKt.LIZIZ(Observable.combineLatest(this.LJIIL.LJI, this.LJIILIIL.LJI, new BiFunction() { // from class: X.0PzL
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                List list = (List) obj;
                List remoteList = (List) obj2;
                Intrinsics.checkNotNullParameter(list, "list");
                Intrinsics.checkNotNullParameter(remoteList, "remoteList");
                if (this.LIZ.LJIIIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("linkedUserMergeDataListObservable and remoteLinkedUserMergeDataListObservable change, size: self ");
                    sb.append(list.size());
                    sb.append(" remote ");
                    sb.append(remoteList.size());
                    ALogger.i("WindowListHelper", StringBuilderCache.release(sb));
                    this.LIZ.LJIILLIIL();
                }
                return Unit.INSTANCE;
            }
        }).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(65), 100)), this.LJFF);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.datamerge.WindowListHelper, X.AbstractC665920PxT
    public final void LJIILLIIL() {
        String ownerUserIdString;
        IRoom value;
        int i = this.LIZLLL.LIZ;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(LJ(i2));
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (value = room.getValue()) == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        LJI(i, ownerUserIdString, arrayList, this.LJIIL.LJJLJ());
        LJI(i, ownerUserIdString, arrayList, this.LJIILIIL.LJJLJLI());
        switch (this.LIZJ.LJIJJ()) {
            case 56:
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    AbstractC664820Pvh abstractC664820Pvh = (AbstractC664820Pvh) it.next();
                    int i3 = abstractC664820Pvh.LIZ;
                    if (1 <= i3 && i3 < 6) {
                        abstractC664820Pvh.LJIIIZ = false;
                    }
                }
                break;
            case 57:
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    AbstractC664820Pvh abstractC664820Pvh2 = (AbstractC664820Pvh) it2.next();
                    int i4 = abstractC664820Pvh2.LIZ;
                    if (7 <= i4 && i4 < 12) {
                        abstractC664820Pvh2.LJIIIZ = false;
                    }
                }
                break;
            case 58:
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    AbstractC664820Pvh abstractC664820Pvh3 = (AbstractC664820Pvh) it3.next();
                    int i5 = abstractC664820Pvh3.LIZ;
                    if (1 <= i5 && (i5 < 6 || (7 <= i5 && i5 < 12))) {
                        abstractC664820Pvh3.LJIIIZ = false;
                    }
                }
                break;
        }
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((AbstractC664820Pvh) arrayList.get(i6)).LIZIZ = i6;
        }
        LJIL(arrayList);
        LJIJJLI(arrayList);
        LJJI(arrayList);
        LJJ(this.LJIIL.LJIILIIL.getValue(), arrayList);
        LJIJJ(arrayList);
        this.LJ.onNext(arrayList);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateWindowList, size: ");
        sb.append(arrayList.size());
        ALogger.i("WindowListHelper", StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkRoomFightWindowListHelper(IRoom iRoom, boolean z, LinkWindowLayoutConfig layoutConfig, C666250Py0 windowConfig, C0CHZ linkUserDataMergeCenter, C0CHK linkRoomFightDataMergeCenter) {
        super(iRoom, z, layoutConfig, windowConfig, linkUserDataMergeCenter);
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(windowConfig, "windowConfig");
        Intrinsics.checkNotNullParameter(linkUserDataMergeCenter, "linkUserDataMergeCenter");
        Intrinsics.checkNotNullParameter(linkRoomFightDataMergeCenter, "linkRoomFightDataMergeCenter");
        this.LJIIL = linkUserDataMergeCenter;
        this.LJIILIIL = linkRoomFightDataMergeCenter;
    }
}
