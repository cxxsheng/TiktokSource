package com.bytedance.android.live.liveinteract.feed.datamerge;

import X.C0CI6;
import X.C665910PxS;
import X.C666250Py0;
import X.InterfaceC666300Py5;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LinkMicGameFeedViewWindowListHelper extends FeedViewWindowListHelper {
    public final C665910PxS LJIIIIZZ;

    @Override // X.AbstractC665920PxT
    public final void LIZJ() {
        super.LIZJ();
        MainThreadPostUtils.LIZLLL(this.LJIIIIZZ.LJIIJ);
    }

    @Override // X.AbstractC665920PxT
    public final void LJI(int i, String anchorId, List windowList, List linkedUserMergeDataList) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        Intrinsics.checkNotNullParameter(linkedUserMergeDataList, "linkedUserMergeDataList");
        List<C0CI6> listLJJLJLI = this.LJI.LJJLJLI();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(linkedUserMergeDataList);
        arrayList.addAll(listLJJLJLI);
        this.LJIIIIZZ.LIZ(i, anchorId, windowList, arrayList);
    }

    @Override // X.AbstractC665920PxT
    public final void LJII(int i, String anchorId, List windowList, List linkedUserMergeDataList) {
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        Intrinsics.checkNotNullParameter(linkedUserMergeDataList, "linkedUserMergeDataList");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        List<C0CI6> listLJJLJLI = this.LJI.LJJLJLI();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(linkedUserMergeDataList);
        arrayList.addAll(listLJJLJLI);
        this.LJIIIIZZ.LIZIZ(i, anchorId, windowList, arrayList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkMicGameFeedViewWindowListHelper(IRoom iRoom, LinkWindowLayoutConfig layoutConfig, C666250Py0 windowConfig, InterfaceC666300Py5 dataMergeCenterProxy, Function0<? extends SeiAppData> getLastSeiAppData) {
        super(iRoom, layoutConfig, windowConfig, dataMergeCenterProxy);
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(windowConfig, "windowConfig");
        Intrinsics.checkNotNullParameter(dataMergeCenterProxy, "dataMergeCenterProxy");
        Intrinsics.checkNotNullParameter(getLastSeiAppData, "getLastSeiAppData");
        this.LJIIIIZZ = new C665910PxS(iRoom, false, layoutConfig, this, new ALambdaS846S0100000_15(getLastSeiAppData, (Function0<Unit>) 166));
    }
}
