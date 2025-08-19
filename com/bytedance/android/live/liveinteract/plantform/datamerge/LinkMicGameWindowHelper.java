package com.bytedance.android.live.liveinteract.plantform.datamerge;

import X.C0CHL;
import X.C0CHZ;
import X.C0CI6;
import X.C665910PxS;
import X.C666250Py0;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LinkMicGameWindowHelper extends WindowListHelper {
    public final C0CHZ LJIIL;
    public final C0CHL LJIILIIL;
    public final C665910PxS LJIILJJIL;

    @Override // X.AbstractC665920PxT
    public final void LIZJ() {
        super.LIZJ();
        MainThreadPostUtils.LIZLLL(this.LJIILJJIL.LJIIJ);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.datamerge.WindowListHelper
    public final void LJIJ() {
        RxUtilKt.LIZIZ(Observable.combineLatest(this.LJIIL.LJI, this.LJIILIIL.LJI, new BiFunction() { // from class: X.0PzM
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
                    ALogger.i("LinkMicGameWindowHelper", StringBuilderCache.release(sb));
                    this.LIZ.LJIILLIIL();
                }
                return Unit.INSTANCE;
            }
        }).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(64), 99)), this.LJFF);
    }

    @Override // X.AbstractC665920PxT
    public final void LJI(int i, String anchorId, List windowList, List linkedUserMergeDataList) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        Intrinsics.checkNotNullParameter(linkedUserMergeDataList, "linkedUserMergeDataList");
        List<C0CI6> listLJJLJLI = this.LJIILIIL.LJJLJLI();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(linkedUserMergeDataList);
        arrayList.addAll(listLJJLJLI);
        this.LJIILJJIL.LIZ(i, anchorId, windowList, arrayList);
    }

    @Override // X.AbstractC665920PxT
    public final void LJII(int i, String anchorId, List windowList, List linkedUserMergeDataList) {
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        Intrinsics.checkNotNullParameter(linkedUserMergeDataList, "linkedUserMergeDataList");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        List<C0CI6> listLJJLJLI = this.LJIILIIL.LJJLJLI();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(linkedUserMergeDataList);
        arrayList.addAll(listLJJLJLI);
        this.LJIILJJIL.LIZIZ(i, anchorId, windowList, arrayList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkMicGameWindowHelper(IRoom iRoom, boolean z, LinkWindowLayoutConfig layoutConfig, C666250Py0 windowConfig, C0CHZ linkUserDataMergeCenter, C0CHL linkMicGameDataMergeCenter) {
        super(iRoom, z, layoutConfig, windowConfig, linkUserDataMergeCenter);
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(windowConfig, "windowConfig");
        Intrinsics.checkNotNullParameter(linkUserDataMergeCenter, "linkUserDataMergeCenter");
        Intrinsics.checkNotNullParameter(linkMicGameDataMergeCenter, "linkMicGameDataMergeCenter");
        this.LJIIL = linkUserDataMergeCenter;
        this.LJIILIIL = linkMicGameDataMergeCenter;
        this.LJIILJJIL = new C665910PxS(iRoom, z, layoutConfig, this, AFLambdaS312S0000000_15.get$arr$(84));
    }
}
