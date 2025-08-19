package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PxT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC665920PxT {
    public IRoom LIZ;
    public final boolean LIZIZ;
    public LinkWindowLayoutConfig LIZJ;
    public C666250Py0 LIZLLL;
    public final BehaviorSubject<List<AbstractC664820Pvh>> LJ;
    public final CompositeDisposable LJFF;

    public abstract C663070Pss LJ(int i);

    public abstract C666050Pxg LJFF(int i);

    public void LJII(int i, String anchorId, List windowList, List linkedUserMergeDataList) {
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        Intrinsics.checkNotNullParameter(linkedUserMergeDataList, "linkedUserMergeDataList");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
    }

    public abstract void LJIILLIIL();

    public void LIZJ() {
        this.LJFF.dispose();
    }

    public static boolean LIZLLL() {
        InteractiveSongContext interactiveSongContextLIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        InteractiveSongContext.x.getClass();
        if (!C0CID.LJFF() || (interactiveSongContextLIZIZ = C0CID.LIZIZ()) == null || (interfaceC1162204ZtFl1 = interactiveSongContextLIZIZ.fl1()) == null || !interfaceC1162204ZtFl1.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    public static int LIZIZ(List windowList) {
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        int i = 0;
        for (Object obj : windowList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            AbstractC664820Pvh abstractC664820Pvh = (AbstractC664820Pvh) obj;
            if ((abstractC664820Pvh instanceof C664550PvG) && abstractC664820Pvh != null && ((C664550PvG) abstractC664820Pvh).LJIIJ.LIZ.isEnlarged()) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List<X.AbstractC664820Pvh> r7) {
        /*
            r6 = this;
            com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r0 = r6.LIZJ
            int r1 = r0.LJIJJ()
            r0 = 109(0x6d, float:1.53E-43)
            if (r1 == r0) goto L83
            com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r0 = r6.LIZJ
            int r1 = r0.LJIJJ()
            r0 = 111(0x6f, float:1.56E-43)
            if (r1 == r0) goto L83
            r5 = 6
        L15:
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            boolean r0 = r0.dynamicFromAudience()
            r4 = 0
            r2 = 1
            if (r0 != 0) goto L81
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r6.LIZ
            if (r0 == 0) goto L7f
            com.bytedance.android.livesdk.link.model.ILinkerDetail r0 = r0.getLinkerDetail()
            if (r0 == 0) goto L7f
            java.lang.String r1 = r0.getFunctionType2()
        L33:
            java.lang.String r0 = "new_audience"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L81
            r0 = 0
        L3c:
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            int r3 = r7.size()
            if (r0 == 0) goto L6c
            if (r3 != r2) goto L62
            kotlin.properties.ReadOnlyProperty r2 = X.C0Q6W.P
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C0Q6W.LIZ
            r0 = 273(0x111, float:3.83E-43)
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r4, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L61
            X.0Pss r0 = r6.LJ(r3)
        L5e:
            r7.add(r0)
        L61:
            return
        L62:
            r0 = 2
            if (r0 > r3) goto L61
            if (r3 > r5) goto L61
            X.0Pxg r0 = r6.LJFF(r3)
            goto L5e
        L6c:
            if (r2 > r3) goto L61
            if (r3 > r5) goto L61
            if (r3 != r2) goto L7a
            X.0Pss r0 = r6.LJ(r3)
        L76:
            r7.add(r0)
            return
        L7a:
            X.0Pxg r0 = r6.LJFF(r3)
            goto L76
        L7f:
            r1 = r4
            goto L33
        L81:
            r0 = 1
            goto L3c
        L83:
            r5 = 8
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC665920PxT.LIZ(java.util.List):void");
    }

    public final void LJIIJJI(List<AbstractC664820Pvh> windowList) {
        int iLIZIZ;
        C664550PvG c664550PvG;
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        int iLJIJJ = this.LIZJ.LJIJJ();
        switch (iLJIJJ) {
            case 109:
            case 110:
            case 111:
                LJIIL(0, windowList);
                LIZ(windowList);
                break;
        }
        switch (iLJIJJ) {
            case 109:
            case 110:
            case 111:
                if (!windowList.isEmpty()) {
                    ArrayList arrayList = (ArrayList) windowList;
                    Object obj = arrayList.get(0);
                    if ((obj instanceof C664550PvG) && obj != null) {
                        Object objRemove = arrayList.remove(0);
                        Intrinsics.checkNotNull(objRemove, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.commonwindow.viewbinder.MultiLinkGuestViewBinder.GuestItemData");
                        C664550PvG c664550PvG2 = (C664550PvG) objRemove;
                        arrayList.add(0, new C664300Pur(c664550PvG2.LJIIJ, c664550PvG2.LJIIJJI));
                        break;
                    }
                }
                break;
            case 112:
                if ((!windowList.isEmpty()) && (iLIZIZ = LIZIZ(windowList)) >= 0) {
                    ArrayList arrayList2 = (ArrayList) windowList;
                    if (iLIZIZ < arrayList2.size()) {
                        Object obj2 = arrayList2.get(iLIZIZ);
                        if ((obj2 instanceof C664550PvG) && (c664550PvG = (C664550PvG) obj2) != null && c664550PvG.LJIIJ.LIZ.isEnlarged()) {
                            Object objRemove2 = arrayList2.remove(iLIZIZ);
                            Intrinsics.checkNotNull(objRemove2, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.commonwindow.viewbinder.MultiLinkGuestViewBinder.GuestItemData");
                            C664550PvG c664550PvG3 = (C664550PvG) objRemove2;
                            arrayList2.add(0, new C664300Pur(c664550PvG3.LJIIJ, c664550PvG3.LJIIJJI));
                            break;
                        }
                    }
                }
                break;
        }
    }

    public static void LJIIL(int i, List windowList) {
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        Iterator it = windowList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next() instanceof C663070Pss) {
                i2++;
            }
        }
        Iterator it2 = CollectionsKt__ReversedViewsKt.asReversedMutable(windowList).iterator();
        while (it2.hasNext()) {
            if ((it2.next() instanceof C663070Pss) && i2 > i) {
                it2.remove();
                i2--;
            }
        }
    }

    public final void LJIIIZ(String anchorId, List<AbstractC664820Pvh> windowList) {
        C664550PvG c664550PvG;
        int iLIZIZ;
        C664550PvG c664550PvG2;
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        int iLJIJJ = this.LIZJ.LJIJJ();
        if (iLJIJJ == 7 || iLJIJJ == 25 || iLJIJJ == 29) {
            LJIIL(0, windowList);
            LIZ(windowList);
        }
        String idString = null;
        if (iLJIJJ != 1) {
            if (iLJIJJ != 9) {
                if (iLJIJJ != 25 && iLJIJJ != 29) {
                    if (iLJIJJ != 6) {
                        if (iLJIJJ != 7) {
                            return;
                        }
                    }
                }
                if (!(!windowList.isEmpty())) {
                    return;
                }
                ArrayList arrayList = (ArrayList) windowList;
                Object obj = arrayList.get(0);
                if (!(obj instanceof C664550PvG) || obj == null) {
                    return;
                }
                Object objRemove = arrayList.remove(0);
                Intrinsics.checkNotNull(objRemove, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.commonwindow.viewbinder.MultiLinkGuestViewBinder.GuestItemData");
                C664550PvG c664550PvG3 = (C664550PvG) objRemove;
                arrayList.add(0, new C664300Pur(c664550PvG3.LJIIJ, c664550PvG3.LJIIJJI));
                return;
            }
            if (!(!windowList.isEmpty()) || (iLIZIZ = LIZIZ(windowList)) < 0) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) windowList;
            if (iLIZIZ >= arrayList2.size()) {
                return;
            }
            Object obj2 = arrayList2.get(iLIZIZ);
            if (!(obj2 instanceof C664550PvG) || (c664550PvG2 = (C664550PvG) obj2) == null || !c664550PvG2.LJIIJ.LIZ.isEnlarged()) {
                return;
            }
            Object objRemove2 = arrayList2.remove(iLIZIZ);
            Intrinsics.checkNotNull(objRemove2, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.commonwindow.viewbinder.MultiLinkGuestViewBinder.GuestItemData");
            C664550PvG c664550PvG4 = (C664550PvG) objRemove2;
            arrayList2.add(0, new C664300Pur(c664550PvG4.LJIIJ, c664550PvG4.LJIIJJI));
            return;
        }
        if (!(!windowList.isEmpty())) {
            return;
        }
        ArrayList arrayList3 = (ArrayList) windowList;
        Object obj3 = arrayList3.get(0);
        if (!(obj3 instanceof C664550PvG) || (c664550PvG = (C664550PvG) obj3) == null) {
            return;
        }
        IBaseUser user = c664550PvG.LJIIJ.LIZ.getUser();
        if (user != null) {
            idString = user.getIdString();
        }
        if (!Intrinsics.areEqual(idString, anchorId)) {
            return;
        }
        Object objRemove3 = arrayList3.remove(0);
        Intrinsics.checkNotNull(objRemove3, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.commonwindow.viewbinder.MultiLinkGuestViewBinder.GuestItemData");
        C664550PvG c664550PvG5 = (C664550PvG) objRemove3;
        arrayList3.add(0, new C664300Pur(c664550PvG5.LJIIJ, c664550PvG5.LJIIJJI));
    }

    public final void LJIIJ(String anchorId, List<AbstractC664820Pvh> windowList) {
        int i;
        C664550PvG c664550PvG;
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        if (!C0BP5.LIZ(Integer.valueOf(this.LIZJ.LJIILIIL()), Integer.valueOf(this.LIZJ.LJIJJ()))) {
            return;
        }
        if (windowList.isEmpty()) {
            i = 0;
        } else {
            Iterator<AbstractC664820Pvh> it = windowList.iterator();
            i = 0;
            while (it.hasNext()) {
                if ((it.next() instanceof C664550PvG) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        String idString = null;
        if (((Boolean) C0Q6W.Q.getValue(null, C0Q6W.LIZ[274])).booleanValue() && i == 1) {
            LJIIL(1, windowList);
        } else {
            LJIIL(0, windowList);
        }
        if (!windowList.isEmpty()) {
            ArrayList arrayList = (ArrayList) windowList;
            Object obj = arrayList.get(0);
            if ((obj instanceof C664550PvG) && (c664550PvG = (C664550PvG) obj) != null) {
                IBaseUser user = c664550PvG.LJIIJ.LIZ.getUser();
                if (user != null) {
                    idString = user.getIdString();
                }
                if (Intrinsics.areEqual(idString, anchorId)) {
                    Object objRemove = arrayList.remove(0);
                    Intrinsics.checkNotNull(objRemove, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.commonwindow.viewbinder.MultiLinkGuestViewBinder.GuestItemData");
                    final C0CI6 c0ci6 = ((C664550PvG) objRemove).LJIIJ;
                    arrayList.add(0, new C664550PvG(c0ci6) { // from class: X.0Ptj
                        public final C0CI6 LJIILLIIL;

                        public final int hashCode() {
                            return Objects.hash(this.LJIILLIIL);
                        }

                        @Override // X.C664550PvG
                        public final String toString() {
                            return CheckNpe.toStringFormat("MultiLinkPCLandscapeViewBinder$PCLandscapeItemData:%s", this.LJIILLIIL);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(c0ci6, null, 60);
                            Intrinsics.checkNotNullParameter(c0ci6, "linkUserMergeData");
                            this.LJIILLIIL = c0ci6;
                        }

                        public final boolean equals(Object obj2) {
                            if (this == obj2) {
                                return true;
                            }
                            if (!(obj2 instanceof C663600Ptj)) {
                                return false;
                            }
                            return CheckNpe.checkEqual(new Object[]{((C663600Ptj) obj2).LJIILLIIL}, new Object[]{this.LJIILLIIL});
                        }
                    });
                }
            }
        }
    }

    public static void LJIILL(int i, List windowList, List linkedUserMergeDataList) {
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        Intrinsics.checkNotNullParameter(linkedUserMergeDataList, "linkedUserMergeDataList");
        Iterator it = linkedUserMergeDataList.iterator();
        while (it.hasNext()) {
            C0CI6 c0ci6 = (C0CI6) it.next();
            int userPosition = c0ci6.LIZ.getUserPosition();
            if (userPosition >= 0 && userPosition < i) {
                C664550PvG c664550PvG = new C664550PvG(c0ci6, null, 62);
                c664550PvG.LIZ = userPosition;
                ((ArrayList) windowList).set(userPosition, c664550PvG);
            }
        }
    }

    public final void LJIILJJIL(int i, List list, List list2) {
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            C0CI6 c0ci6 = (C0CI6) it.next();
            boolean zIsLinkRoomUser = c0ci6.LIZ.isLinkRoomUser();
            int userPosition = c0ci6.LIZ.getUserPosition();
            int iLJIJJ = this.LIZJ.LJIJJ();
            if (iLJIJJ == 51) {
                if (!zIsLinkRoomUser) {
                    if (userPosition != 0 && userPosition != 1) {
                        if (userPosition != 2 && userPosition != 3) {
                            if (userPosition == 4 || userPosition == 5) {
                                userPosition += 4;
                            }
                        } else {
                            userPosition += 2;
                        }
                    }
                } else if (userPosition != 0 && userPosition != 1) {
                    if (userPosition != 2 && userPosition != 3) {
                        if (userPosition == 4 || userPosition == 5) {
                            userPosition += 6;
                        }
                    } else {
                        userPosition += 4;
                    }
                } else {
                    userPosition += 2;
                }
                if (userPosition < 0) {
                }
            } else {
                switch (iLJIJJ) {
                    case 56:
                    case 57:
                    case 58:
                        if (zIsLinkRoomUser) {
                            userPosition += 6;
                        }
                        if (userPosition < 0 && userPosition < i) {
                            C664550PvG c664550PvG = new C664550PvG(c0ci6, null, 62);
                            c664550PvG.LIZ = userPosition;
                            ((ArrayList) list).set(userPosition, c664550PvG);
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
    }

    public final void LJIILIIL(int i, List list, List list2) {
        String idString;
        String ownerUserIdString;
        try {
            Iterator it = list2.iterator();
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = null;
            C664550PvG c664550PvG = null;
            while (it.hasNext()) {
                C0CI6 c0ci6 = (C0CI6) it.next();
                int userPosition = c0ci6.LIZ.getUserPosition();
                if (userPosition >= 0 && userPosition < i) {
                    IBaseUser user = c0ci6.LIZ.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    IRoom iRoom = this.LIZ;
                    if (iRoom != null) {
                        ownerUserIdString = iRoom.getOwnerUserIdString();
                    } else {
                        ownerUserIdString = null;
                    }
                    if (Intrinsics.areEqual(idString, ownerUserIdString)) {
                        c664550PvG = new C664550PvG(c0ci6, null, 62);
                    } else {
                        C664550PvG c664550PvG2 = new C664550PvG(c0ci6, null, 62);
                        c664550PvG2.LIZ = 1;
                        ((ArrayList) list).set(userPosition, c664550PvG2);
                    }
                }
            }
            if (c664550PvG != null) {
                c664550PvG.LIZ = 0;
                ((ArrayList) list).add(0, c664550PvG);
                C0CI6 c0ci62 = c664550PvG.LJIIJ;
                if (c0ci62 != null) {
                    iLinkPlayerInfoBridge = c0ci62.LIZ;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[PCLandscape] add anchorGuestItem, linkPlayerInfo=");
                sb.append(iLinkPlayerInfoBridge);
                ALogger.i("WindowListHelper", StringBuilderCache.release(sb));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.datamerge.BaseWindowListHelper", "sortBySeiPositionForGuestOnVideoChorusWindow", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sortBySeiPositionForGuestOnVideoChorusWindow exception: ");
            sb2.append(th.getMessage());
            ALogger.e("WindowListHelper", StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0205  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.lang.String r13, java.util.List<X.AbstractC664820Pvh> r14, X.C664600PvL r15) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC665920PxT.LJIIIIZZ(java.lang.String, java.util.List, X.0PvL):void");
    }

    public AbstractC665920PxT(IRoom iRoom, boolean z, LinkWindowLayoutConfig layoutConfig, C666250Py0 windowConfig) {
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(windowConfig, "windowConfig");
        this.LIZ = iRoom;
        this.LIZIZ = z;
        this.LIZJ = layoutConfig;
        this.LIZLLL = windowConfig;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LJ = behaviorSubjectCreateDefault;
        this.LJFF = new CompositeDisposable();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x024c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJI(int r18, java.lang.String r19, java.util.List r20, java.util.List r21) {
        /*
            Method dump skipped, instructions count: 1001
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC665920PxT.LJI(int, java.lang.String, java.util.List, java.util.List):void");
    }
}
