package com.bytedance.android.live.liveinteract.plantform.datamerge;

import X.AbstractC664820Pvh;
import X.AbstractC665920PxT;
import X.C0C5M;
import X.C0C7H;
import X.C0CCE;
import X.C0CHZ;
import X.C0Q4F;
import X.C307960BvT;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C311630C3i;
import X.C663070Pss;
import X.C663620Ptl;
import X.C664550PvG;
import X.C664610PvM;
import X.C665270PwQ;
import X.C666050Pxg;
import X.C666160Pxr;
import X.C666250Py0;
import X.InterfaceC1702406ep;
import X.InterfaceC314510CEk;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItemKt;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class WindowListHelper extends AbstractC665920PxT {
    public static final Integer LJIIJJI = new SSettingKey<Integer>() { // from class: X.04U1
    }.getValue();
    public final boolean LJI;
    public final C0CHZ LJII;
    public InterfaceC314510CEk LJIIIIZZ;
    public boolean LJIIIZ;
    public final HashMap<String, Disposable> LJIIJ;

    public void LJIJ() {
        RxUtilKt.LIZIZ(this.LJII.LJI.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 244), 101)), this.LJFF);
    }

    public final void LJIIZILJ() {
        C0Q4F.LJ("WindowListHelper", "call attach");
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ.LJFF();
        }
        LJIJ();
        RxUtilKt.LIZIZ(this.LJII.LJII.subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(66), 101)), this.LJFF);
        RxUtilKt.LIZIZ(this.LJII.LJIIIZ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 236), 101)), this.LJFF);
        RxUtilKt.LIZIZ(this.LJII.LJIILL.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 237), 101)), this.LJFF);
        RxUtilKt.LIZIZ(this.LJII.LJIILLIIL.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 238), 101)), this.LJFF);
        RxUtilKt.LIZIZ(this.LJII.LJIILJJIL.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 239), 101)), this.LJFF);
        RxUtilKt.LIZIZ(this.LJII.LJIIZILJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, ReportExperiment.MASK_REPORT), 101)), this.LJFF);
        RxUtilKt.LIZIZ(this.LJII.LJIJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 241), 101)), this.LJFF);
        RxUtilKt.LIZIZ(this.LJII.LJIILIIL.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 242), 101)), this.LJFF);
        RxUtilKt.LIZIZ(this.LJII.LJIIL.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 243), 101)), this.LJFF);
        RxUtilKt.LIZIZ(this.LJII.LJIJJLI.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 232), 101)), this.LJFF);
        RxUtilKt.LIZIZ(this.LJII.LJJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 233), 101)), this.LJFF);
        RxUtilKt.LIZIZ(this.LJII.LJIJJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 234), 101)), this.LJFF);
        RxUtilKt.LIZIZ(this.LJII.LJJI.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 235), 101)), this.LJFF);
        LJIILLIIL();
        this.LJIIIZ = true;
        this.LJIIIIZZ = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
    }

    /* JADX WARN: Code restructure failed: missing block: B:246:0x0489, code lost:
    
        if (X.C308770Bwm.LJ() == false) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x048f, code lost:
    
        if (X.C308510BwM.LJI(null) != false) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0493, code lost:
    
        r8 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x049b, code lost:
    
        if (r8.hasNext() == false) goto L332;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x049d, code lost:
    
        r4 = r8.next();
        r2 = (X.AbstractC664820Pvh) r4;
        r0 = X.C309430Bxq.LJI();
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x04a8, code lost:
    
        if (r0 == null) goto L333;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x04b0, code lost:
    
        if (r0.intValue() != 26) goto L330;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x04b4, code lost:
    
        if ((r2 instanceof X.C663070Pss) == false) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x04bd, code lost:
    
        if (((X.C663070Pss) r2).LIZIZ() == 1) goto L340;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x04c1, code lost:
    
        if ((r4 instanceof X.C663070Pss) == false) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x04c3, code lost:
    
        r4 = (X.C663070Pss) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x04c5, code lost:
    
        if (r4 == null) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x04cb, code lost:
    
        if (r4.LIZIZ() == 0) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x04cd, code lost:
    
        r1 = X.C0C7H.LJIIJ().LIZIZ;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "getData(...)");
        r5.set(r5.indexOf(r4), new X.C663570Ptg(r7, ((java.lang.Number) r1).intValue(), r4.LIZIZ(), r4.LIZJ()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x04f6, code lost:
    
        if ((r2 instanceof X.C663070Pss) == false) goto L338;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x04f9, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0204  */
    @Override // X.AbstractC665920PxT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIILLIIL() {
        /*
            Method dump skipped, instructions count: 1317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.datamerge.WindowListHelper.LJIILLIIL():void");
    }

    public final void LJJI(List<AbstractC664820Pvh> windowList) {
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        C664610PvM c664610PvMLJJLIIJ = this.LJII.LJJLIIJ();
        for (AbstractC664820Pvh abstractC664820Pvh : windowList) {
            if (abstractC664820Pvh instanceof C664550PvG) {
                ((C664550PvG) abstractC664820Pvh).LJIILIIL = c664610PvMLJJLIIJ;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC665920PxT
    public final C663070Pss LJ(int i) {
        boolean z;
        boolean zLJJIFFI = this.LJII.LJJIFFI();
        Boolean value = this.LJII.LJIIZILJ.getValue();
        if (value != null) {
            boolean zBooleanValue = value.booleanValue();
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num != null && 2 == num.intValue()) {
                z = true;
            } else {
                z = false;
            }
            return new C663070Pss(i, null, null, zLJJIFFI, zBooleanValue, z, false, false, this.LJII.LJJII(), 704);
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC665920PxT
    public final C666050Pxg LJFF(int i) {
        boolean z;
        boolean zLJJIFFI = this.LJII.LJJIFFI();
        Boolean value = this.LJII.LJIIZILJ.getValue();
        if (value != null) {
            boolean zBooleanValue = value.booleanValue();
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num != null && 2 == num.intValue()) {
                z = true;
            } else {
                z = false;
            }
            return new C666050Pxg(i, zLJJIFFI, zBooleanValue, z, false, this.LJII.LJJII(), 192);
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public final int LJIJI(String userId) {
        String idString;
        Intrinsics.checkNotNullParameter(userId, "userId");
        List<AbstractC664820Pvh> value = this.LJ.getValue();
        int iIndexOf = -1;
        if (value != null) {
            for (AbstractC664820Pvh abstractC664820Pvh : value) {
                if (abstractC664820Pvh instanceof C664550PvG) {
                    IBaseUser user = ((C664550PvG) abstractC664820Pvh).LJIIJ.LIZ.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, userId)) {
                        iIndexOf = value.indexOf(abstractC664820Pvh);
                    }
                }
            }
        }
        return iIndexOf;
    }

    public final void LJIJJ(List<AbstractC664820Pvh> windowList) {
        String idString;
        String idString2;
        Object objBe;
        C665270PwQ c665270PwQ;
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        C666160Pxr value = this.LJII.LJIJJLI.getValue();
        if (value != null) {
            C666160Pxr c666160Pxr = value;
            for (AbstractC664820Pvh abstractC664820Pvh : windowList) {
                for (C665270PwQ c665270PwQ2 : c666160Pxr.LIZLLL) {
                    abstractC664820Pvh.LJIIIIZZ.put(c665270PwQ2.LIZ().name(), c665270PwQ2);
                }
                for (C665270PwQ c665270PwQ3 : c666160Pxr.LIZJ) {
                    if (c665270PwQ3.LIZIZ() == abstractC664820Pvh.LIZIZ) {
                        abstractC664820Pvh.LJIIIIZZ.put(c665270PwQ3.LIZ().name(), c665270PwQ3);
                    }
                }
                if (abstractC664820Pvh instanceof C664550PvG) {
                    C664550PvG c664550PvG = (C664550PvG) abstractC664820Pvh;
                    IBaseUser user = c664550PvG.LJIIJ.LIZ.getUser();
                    if (user != null && (idString2 = user.getIdString()) != null) {
                        InterfaceC314510CEk interfaceC314510CEk = this.LJIIIIZZ;
                        if (interfaceC314510CEk != null) {
                            objBe = interfaceC314510CEk.Be(idString2);
                        } else {
                            objBe = null;
                        }
                        if ((objBe instanceof C665270PwQ) && (c665270PwQ = (C665270PwQ) objBe) != null) {
                            abstractC664820Pvh.LJIIIIZZ.put(c665270PwQ.LIZ().name(), c665270PwQ);
                        }
                    }
                    for (C665270PwQ c665270PwQ4 : c666160Pxr.LIZIZ) {
                        String strLIZJ = c665270PwQ4.LIZJ();
                        IBaseUser user2 = c664550PvG.LJIIJ.LIZ.getUser();
                        if (user2 != null) {
                            idString = user2.getIdString();
                        } else {
                            idString = null;
                        }
                        if (Intrinsics.areEqual(strLIZJ, idString)) {
                            abstractC664820Pvh.LJIIIIZZ.put(c665270PwQ4.LIZ().name(), c665270PwQ4);
                        }
                    }
                }
            }
            return;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0026 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(java.util.List<X.AbstractC664820Pvh> r9) {
        /*
            r8 = this;
            java.lang.String r0 = "windowList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.0CHZ r0 = r8.LJII
            io.reactivex.subjects.BehaviorSubject<java.lang.Boolean> r0 = r0.LJIJI
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto Ld4
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r7 = r0.booleanValue()
            X.0CHZ r0 = r8.LJII
            X.0PsN r0 = r0.LJJ()
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.LIZ
            r2 = 0
            r3 = 1
            if (r0 == 0) goto Ld1
            r6 = 1
        L22:
            java.util.Iterator r5 = r9.iterator()
        L26:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Ld0
            java.lang.Object r4 = r5.next()
            X.0Pvh r4 = (X.AbstractC664820Pvh) r4
            com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r0 = r8.LIZJ
            int r0 = r0.LJIJJ()
            boolean r0 = X.C311630C3i.LJ(r0)
            if (r0 == 0) goto L97
            int r0 = r4.LIZ
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = X.C309430Bxq.LJI()
            if (r0 == 0) goto L95
            int r0 = r0.intValue()
        L4e:
            boolean r0 = X.C311770C3w.LIZ(r0, r1)
            if (r0 == 0) goto L26
            boolean r0 = r4 instanceof X.C663070Pss
            if (r0 == 0) goto L26
        L58:
            boolean r0 = r4 instanceof X.C663070Pss
            if (r0 == 0) goto L26
            X.0Pss r4 = (X.C663070Pss) r4
            X.0C7H r0 = X.C0C7H.LJIIJ()
            T r0 = r0.LIZIZ
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L93
            int r1 = r0.intValue()
            r0 = 2
            if (r0 != r1) goto L93
            r0 = 1
        L70:
            r4.LJIIL(r0)
            if (r6 == 0) goto Lc6
            X.0CHZ r0 = r8.LJII
            X.0PsN r0 = r0.LJJ()
            com.bytedance.android.live.base.model.user.IBaseUser r3 = r0.LIZ
            boolean r1 = r0.LIZIZ
            X.0PsN r0 = new X.0PsN
            r0.<init>(r3, r1)
            r4.LJIIIZ(r0)
            X.0CHZ r3 = r8.LJII
            X.0PsN r1 = new X.0PsN
            r0 = 0
            r1.<init>(r0, r2)
            r3.LJIILIIL(r1)
            return
        L93:
            r0 = 0
            goto L70
        L95:
            r0 = 0
            goto L4e
        L97:
            java.lang.Integer r0 = X.C309430Bxq.LJI()
            if (r0 == 0) goto Lc1
            int r0 = r0.intValue()
            r1 = 26
            if (r0 != r1) goto Lc1
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            int r0 = r0.getAnchorManualUiLayout()
            if (r0 != r1) goto Lc1
            boolean r0 = r4 instanceof X.C663070Pss
            if (r0 == 0) goto L26
            r0 = r4
            X.0Pss r0 = (X.C663070Pss) r0
            int r0 = r0.LIZIZ()
            if (r0 == r3) goto L26
            goto L58
        Lc1:
            boolean r0 = r4 instanceof X.C663070Pss
            if (r0 == 0) goto L26
            goto L58
        Lc6:
            if (r7 == 0) goto L26
            r4.LJIIJ()
            X.0CHZ r0 = r8.LJII
            r0.LIZLLL(r2)
        Ld0:
            return
        Ld1:
            r6 = 0
            goto L22
        Ld4:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Required value was null."
            r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.datamerge.WindowListHelper.LJIJJLI(java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIL(List<AbstractC664820Pvh> windowList) {
        int position;
        boolean z;
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        List<LinkmicPositionItem> value = this.LJII.LJIIIZ.getValue();
        if (value != null) {
            for (LinkmicPositionItem linkmicPositionItem : value) {
                int i = 0;
                for (AbstractC664820Pvh abstractC664820Pvh : windowList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    AbstractC664820Pvh abstractC664820Pvh2 = abstractC664820Pvh;
                    if (abstractC664820Pvh2 instanceof C663070Pss) {
                        if (C311630C3i.LJ(this.LIZJ.LJIJJ())) {
                            int position2 = (int) linkmicPositionItem.getPosition();
                            position = position2 + ((position2 / 2) * 2);
                        } else {
                            position = (int) linkmicPositionItem.getPosition();
                        }
                        C663070Pss c663070Pss = (C663070Pss) abstractC664820Pvh2;
                        if (c663070Pss.LIZIZ() == position) {
                            int status = linkmicPositionItem.getStatus();
                            LinkmicPositionItem.LinkmicPositionStatus linkmicPositionStatus = LinkmicPositionItem.LinkmicPositionStatus.LOCKED;
                            if (status == linkmicPositionStatus.ordinal()) {
                                int iLIZIZ = c663070Pss.LIZIZ();
                                int iOrdinal = linkmicPositionStatus.ordinal();
                                LinkmicPositionItem linkmicPositionItemCopy = LinkmicPositionItemKt.copy(linkmicPositionItem);
                                Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
                                if (num != null && 2 == num.intValue()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                ((ArrayList) windowList).set(i, new C663620Ptl(iLIZIZ, iOrdinal, linkmicPositionItemCopy, z));
                            } else {
                                c663070Pss.LJIIJJI(LinkmicPositionItemKt.copy(linkmicPositionItem));
                            }
                        }
                    } else if (abstractC664820Pvh2 instanceof C664550PvG) {
                        C664550PvG c664550PvG = (C664550PvG) abstractC664820Pvh2;
                        if (c664550PvG.LJIIJ.LIZ.getUserPosition() == ((int) linkmicPositionItem.getPosition())) {
                            c664550PvG.LJIIJJI = LinkmicPositionItemKt.copy(linkmicPositionItem);
                            ILinkPlayerInfoBridge playerInfo = c664550PvG.LJIIJ.LIZ;
                            Intrinsics.checkNotNullParameter(playerInfo, "playerInfo");
                            playerInfo.setStats(linkmicPositionItem.getStatus());
                            playerInfo.setActiveName(linkmicPositionItem.getActiveName());
                            playerInfo.setVerifyStatus(linkmicPositionItem.getVerifyStatus());
                            playerInfo.setPositionType(linkmicPositionItem.getPositionType());
                        }
                    }
                    i = i2;
                }
            }
            return;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public final void LJJIFFI(C666250Py0 windowConfig, LinkWindowLayoutConfig layoutConfig) {
        Intrinsics.checkNotNullParameter(windowConfig, "windowConfig");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        this.LIZLLL = windowConfig;
        this.LIZJ = layoutConfig;
        LJIILLIIL();
    }

    public final void LJJ(IVoiceLiveTheme iVoiceLiveTheme, List<AbstractC664820Pvh> windowList) {
        int iIntValue;
        List<Integer> listEmptyList;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        Iterator it = ((ArrayList) windowList).iterator();
        while (it.hasNext()) {
            ((AbstractC664820Pvh) it.next()).LIZJ = iVoiceLiveTheme;
        }
        for (AbstractC664820Pvh abstractC664820Pvh : windowList) {
            abstractC664820Pvh.LJII = this.LIZ;
            abstractC664820Pvh.LIZLLL = this.LJII.LJ;
            abstractC664820Pvh.LJ = C309430Bxq.LJ();
            Integer numLJI = C309430Bxq.LJI();
            if (numLJI != null) {
                iIntValue = numLJI.intValue();
            } else {
                iIntValue = 0;
            }
            abstractC664820Pvh.LJFF = iIntValue;
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
            if (interfaceC1702406epLLIIZ == null || (value = interfaceC1702406epLLIIZ.getValue()) == null || (c0c5mLJJIII = value.LJJIII()) == null || (listEmptyList = c0c5mLJJIII.LIZIZ) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Intrinsics.checkNotNullParameter(listEmptyList, "<set-?>");
            abstractC664820Pvh.LJI = listEmptyList;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowListHelper(IRoom iRoom, boolean z, LinkWindowLayoutConfig layoutConfig, C666250Py0 windowConfig, C0CHZ linkUserDataMergeCenter) {
        super(iRoom, z, layoutConfig, windowConfig);
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(windowConfig, "windowConfig");
        Intrinsics.checkNotNullParameter(linkUserDataMergeCenter, "linkUserDataMergeCenter");
        this.LJI = z;
        this.LJII = linkUserDataMergeCenter;
        this.LJIIJ = new HashMap<>();
    }
}
