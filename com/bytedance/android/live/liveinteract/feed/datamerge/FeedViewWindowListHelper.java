package com.bytedance.android.live.liveinteract.feed.datamerge;

import X.AbstractC664820Pvh;
import X.AbstractC665920PxT;
import X.C0CIO;
import X.C663070Pss;
import X.C663620Ptl;
import X.C664550PvG;
import X.C664600PvL;
import X.C664610PvM;
import X.C666250Py0;
import X.InterfaceC666300Py5;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItemKt;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class FeedViewWindowListHelper extends AbstractC665920PxT {
    public final InterfaceC666300Py5 LJI;
    public boolean LJII;

    @Override // X.AbstractC665920PxT
    public final void LJIILLIIL() {
        boolean z;
        String ownerUserIdString;
        String ownerUserIdString2;
        if (this.LIZJ.LJIIJ() == 16) {
            z = true;
        } else {
            z = false;
        }
        IVoiceLiveTheme voiceLiveTheme = null;
        String str = "";
        if (z) {
            int i = this.LIZLLL.LIZ;
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(LJ(i2));
            }
            IRoom iRoom = this.LIZ;
            if (iRoom != null && (ownerUserIdString2 = iRoom.getOwnerUserIdString()) != null) {
                str = ownerUserIdString2;
            }
            LJI(i, str, arrayList, this.LJI.LJJLJ());
            LJI(i, str, arrayList, this.LJI.LJJLJLI());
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
            LJIJ(arrayList);
            IRoom iRoom2 = this.LIZ;
            if (iRoom2 != null) {
                voiceLiveTheme = iRoom2.getVoiceLiveTheme();
            }
            LJIJI(voiceLiveTheme, arrayList);
            LJIJJ(arrayList);
            this.LJ.onNext(arrayList);
            return;
        }
        int i6 = this.LIZLLL.LIZ;
        ArrayList arrayList2 = new ArrayList(i6);
        for (int i7 = 0; i7 < i6; i7++) {
            arrayList2.add(LJ(i7));
        }
        IRoom iRoom3 = this.LIZ;
        if (iRoom3 != null && (ownerUserIdString = iRoom3.getOwnerUserIdString()) != null) {
            str = ownerUserIdString;
        }
        List listLJJLJ = this.LJI.LJJLJ();
        LJI(i6, str, arrayList2, listLJJLJ);
        LJIJ(arrayList2);
        LJIIJ(str, arrayList2);
        LJIIIZ(str, arrayList2);
        LJIIJJI(arrayList2);
        LJIIIIZZ(str, arrayList2, new C664600PvL(0, null));
        LJII(i6, str, arrayList2, listLJJLJ);
        IRoom iRoom4 = this.LIZ;
        if (iRoom4 != null) {
            voiceLiveTheme = iRoom4.getVoiceLiveTheme();
        }
        LJIJI(voiceLiveTheme, arrayList2);
        LJIJJ(arrayList2);
        this.LJ.onNext(arrayList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    @Override // X.AbstractC665920PxT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C663070Pss LJ(int r12) {
        /*
            r11 = this;
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r11.LIZ
            if (r0 == 0) goto L2d
            com.bytedance.android.livesdk.link.model.ILinkerDetail r0 = r0.getLinkerDetail()
            if (r0 == 0) goto L2d
            java.util.List r2 = r0.getPlayModes()
            if (r2 == 0) goto L2d
            r0 = 5
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            boolean r0 = r2.contains(r0)
            r5 = 1
            if (r0 != r5) goto L2d
        L1d:
            X.0Pss r0 = new X.0Pss
            r2 = 0
            r4 = 0
            r8 = 1
            r10 = 768(0x300, float:1.076E-42)
            r1 = r12
            r3 = r2
            r6 = r4
            r7 = r4
            r9 = r4
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
        L2d:
            r5 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.feed.datamerge.FeedViewWindowListHelper.LJ(int):X.0Pss");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    @Override // X.AbstractC665920PxT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C666050Pxg LJFF(int r9) {
        /*
            r8 = this;
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r8.LIZ
            if (r0 == 0) goto L2a
            com.bytedance.android.livesdk.link.model.ILinkerDetail r0 = r0.getLinkerDetail()
            if (r0 == 0) goto L2a
            java.util.List r2 = r0.getPlayModes()
            if (r2 == 0) goto L2a
            r0 = 5
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            boolean r0 = r2.contains(r0)
            r3 = 1
            if (r0 != r3) goto L2a
        L1d:
            X.0Pxg r0 = new X.0Pxg
            r2 = 0
            r5 = 1
            r7 = 256(0x100, float:3.59E-43)
            r1 = r9
            r4 = r2
            r6 = r2
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
        L2a:
            r3 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.feed.datamerge.FeedViewWindowListHelper.LJFF(int):X.0Pxg");
    }

    public final void LJIJJ(List<AbstractC664820Pvh> list) {
        String idString;
        Map<String, C0CIO> mapLJLI = this.LJI.LJLI();
        C664610PvM c664610PvMLJJLIIJ = this.LJI.LJJLIIJ();
        for (AbstractC664820Pvh abstractC664820Pvh : list) {
            if (abstractC664820Pvh instanceof C664550PvG) {
                C664550PvG c664550PvG = (C664550PvG) abstractC664820Pvh;
                IBaseUser user = c664550PvG.LJIIJ.LIZ.getUser();
                if (user == null || (idString = user.getIdString()) == null) {
                    idString = "";
                }
                c664550PvG.LJIIL = mapLJLI.get(idString);
                c664550PvG.LJIILIIL = c664610PvMLJJLIIJ;
            }
        }
    }

    public final void LJIIZILJ(IRoom iRoom) {
        this.LIZ = iRoom;
        if (this.LIZJ.LJIJJ() == 16) {
            RxUtilKt.LIZIZ(Observable.combineLatest(this.LJI.LJLJJL(), this.LJI.LJLJL(), new BiFunction() { // from class: X.0PzN
                @Override // io.reactivex.functions.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    List list = (List) obj;
                    List remoteList = (List) obj2;
                    Intrinsics.checkNotNullParameter(list, "list");
                    Intrinsics.checkNotNullParameter(remoteList, "remoteList");
                    if (this.LIZ.LJII) {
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
            }).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(49), 70)), this.LJFF);
        } else {
            RxUtilKt.LIZIZ(this.LJI.LJLJJL().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 137), 70)), this.LJFF);
        }
        RxUtilKt.LIZIZ(this.LJI.LJLJJLL().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 138), 70)), this.LJFF);
        RxUtilKt.LIZIZ(this.LJI.LJLIL().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 139), 70)), this.LJFF);
        RxUtilKt.LIZIZ(this.LJI.LJJZ().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 140), 70)), this.LJFF);
        RxUtilKt.LIZIZ(this.LJI.LJLIIIL().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 141), 70)), this.LJFF);
        LJIILLIIL();
        this.LJII = true;
    }

    public final void LJIJ(List<AbstractC664820Pvh> list) {
        for (LinkmicPositionItem linkmicPositionItem : this.LJI.LJJZZI()) {
            for (AbstractC664820Pvh abstractC664820Pvh : list) {
                if (abstractC664820Pvh instanceof C663070Pss) {
                    C663070Pss c663070Pss = (C663070Pss) abstractC664820Pvh;
                    if (c663070Pss.LIZIZ() == ((int) linkmicPositionItem.getPosition())) {
                        int status = linkmicPositionItem.getStatus();
                        LinkmicPositionItem.LinkmicPositionStatus linkmicPositionStatus = LinkmicPositionItem.LinkmicPositionStatus.LOCKED;
                        if (status == linkmicPositionStatus.ordinal()) {
                            ((ArrayList) list).set(c663070Pss.LIZIZ(), new C663620Ptl(c663070Pss.LIZIZ(), linkmicPositionStatus.ordinal(), null, false));
                        } else {
                            c663070Pss.LJIIJJI(LinkmicPositionItemKt.copy(linkmicPositionItem));
                        }
                    }
                } else if (abstractC664820Pvh instanceof C664550PvG) {
                    C664550PvG c664550PvG = (C664550PvG) abstractC664820Pvh;
                    if (c664550PvG.LJIIJ.LIZ.getUserPosition() == ((int) linkmicPositionItem.getPosition())) {
                        c664550PvG.LJIIJ.LIZ.setActiveName(linkmicPositionItem.getActiveName());
                        c664550PvG.LJIIJ.LIZ.setPositionType(linkmicPositionItem.getPositionType());
                        c664550PvG.LJIIJJI = LinkmicPositionItemKt.copy(linkmicPositionItem);
                    }
                }
            }
        }
    }

    public final void LJIJJLI(C666250Py0 windowConfig, LinkWindowLayoutConfig layoutConfig) {
        Intrinsics.checkNotNullParameter(windowConfig, "windowConfig");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        this.LIZLLL = windowConfig;
        this.LIZJ = layoutConfig;
        LJIILLIIL();
    }

    public final void LJIJI(IVoiceLiveTheme iVoiceLiveTheme, List<AbstractC664820Pvh> windowList) {
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        Iterator it = ((ArrayList) windowList).iterator();
        while (it.hasNext()) {
            ((AbstractC664820Pvh) it.next()).LIZJ = iVoiceLiveTheme;
        }
        for (AbstractC664820Pvh abstractC664820Pvh : windowList) {
            abstractC664820Pvh.LJII = this.LIZ;
            abstractC664820Pvh.LIZLLL = this.LJI.LJJLIIIJLJLI();
            abstractC664820Pvh.LJ = this.LJI.getRoomState().LIZIZ;
            abstractC664820Pvh.LJFF = this.LJI.getRoomState().LIZ;
            List<Integer> list = this.LJI.getRoomState().LIZJ;
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            abstractC664820Pvh.LJI = list;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedViewWindowListHelper(IRoom iRoom, LinkWindowLayoutConfig layoutConfig, C666250Py0 windowConfig, InterfaceC666300Py5 dataMergeCenterProxy) {
        super(iRoom, false, layoutConfig, windowConfig);
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(windowConfig, "windowConfig");
        Intrinsics.checkNotNullParameter(dataMergeCenterProxy, "dataMergeCenterProxy");
        this.LJI = dataMergeCenterProxy;
    }
}
