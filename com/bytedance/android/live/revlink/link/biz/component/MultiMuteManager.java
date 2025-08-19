package com.bytedance.android.live.revlink.link.biz.component;

import X.AbstractC20909216lD;
import X.AnonymousClass1768;
import X.C0Q74;
import X.C1419670mwE;
import X.C17AR;
import X.C20888316hq;
import X.C20900316jm;
import X.C20909416lF;
import X.C20926316ny;
import X.C20949916rm;
import X.C20950016rn;
import X.C21198317qk;
import X.C267190ASk;
import X.InterfaceC20888816hv;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20913416lt;
import X.InterfaceC20923716nY;
import X.InterfaceC20950116ro;
import X.InterfaceC20951616s3;
import X.InterfaceC20981816wv;
import Y.AConsumerS128S0100000_41;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS132S0000000_41;
import Y.AObjectS134S0000000_43;
import Y.AObjectS25S0210000_43;
import Y.AObjectS345S0200000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.link.biz.component.MultiMuteManager;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkMicIdInfoBridge;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes39.dex */
public final class MultiMuteManager implements InterfaceC20888816hv, InterfaceC20951616s3 {
    public final InterfaceC20900716jq a;
    public final RevLinkDomainAnchorService b;
    public final InterfaceC20923716nY c;
    public final String d;
    public final List<InterfaceC20950116ro> e;
    public final HashSet<String> f;
    public final boolean g;
    public boolean h;
    public final CompositeDisposable i;
    public final CompositeDisposable j;
    public final C20888316hq k;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20951616s3
    public final void LIZ() {
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            ((InterfaceC20950116ro) it.next()).LIZ();
        }
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.i.clear();
        this.j.clear();
        ((ArrayList) this.e).clear();
        this.f.clear();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        List<InterfaceC20913416lt> value = this.b.n.getValue();
        if (value != null) {
            for (InterfaceC20913416lt interfaceC20913416lt : value) {
                if (C20950016rn.LIZ(interfaceC20913416lt)) {
                    this.f.add(interfaceC20913416lt.LIZ());
                }
            }
        }
        DisposableKt.bind(C17AR.LJIIIIZZ(this.b.o, new MultiMuteManager$attach$2(this)), this.i);
    }

    @Override // X.InterfaceC20951616s3
    public final boolean LJIIJJI() {
        boolean zLIZIZ;
        List<C20926316ny> value = this.b.o.getValue();
        if (value == null || value.isEmpty()) {
            return false;
        }
        if (!(value instanceof Collection) || !value.isEmpty()) {
            for (C20926316ny c20926316ny : value) {
                String strLJ = c20926316ny.LJ();
                boolean z = !Intrinsics.areEqual(c20926316ny.LIZIZ, this.b.f.getRoomContext().SS().getIdString());
                if (z) {
                    zLIZIZ = this.b.LIZIZ(strLJ);
                } else {
                    zLIZIZ = false;
                }
                if (!C20950016rn.LIZ(c20926316ny) && !zLIZIZ && z) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void LJIILL() {
        if (C20900316jm.LJJLL(this).LJ()) {
            Iterator it = ((CopyOnWriteArrayList) C20900316jm.LJJIIZ(this).LJ).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (!CollectionsKt___CollectionsKt.contains(this.f, ((IAnchorLinkUser) it.next()).getLinkMicIdStr())) {
                    if (!this.h) {
                        this.c.LIZJ(true);
                        this.h = true;
                    }
                } else {
                    i++;
                }
            }
            if (((CopyOnWriteArrayList) C20900316jm.LJJIIZ(this).LJ).size() == i + 1) {
                this.c.LIZJ(false);
                this.h = false;
            }
        }
    }

    @Override // X.InterfaceC20951616s3
    public final void LJII(InterfaceC20950116ro listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.e).remove(listener);
    }

    @Override // X.InterfaceC20951616s3
    public final void LJIIIZ(String str) {
        TypeIntrinsics.asMutableCollection(this.f).remove(str);
    }

    @Override // X.InterfaceC20951616s3
    public final boolean LJIIJ(String linkMicId) {
        Intrinsics.checkNotNullParameter(linkMicId, "linkMicId");
        return this.f.contains(linkMicId);
    }

    @Override // X.InterfaceC20951616s3
    public final Disposable LIZLLL(InterfaceC20950116ro listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJIIIIZZ(listener);
        return Disposables.INSTANCE.fromAction(new AObjectS345S0200000_43(this, listener, 28));
    }

    @Override // X.InterfaceC20951616s3
    public final void LJIIIIZZ(InterfaceC20950116ro listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ArrayList) this.e).contains(listener)) {
            return;
        }
        ((ArrayList) this.e).add(listener);
    }

    public final void LJIILIIL(boolean z) {
        IAnchorLinkUser guestInfo;
        IAnchorLinkMicIdInfoBridge iAnchorLinkMicIdInfoBridgeLIZIZ;
        if (LJIIJJI() == z) {
            return;
        }
        LJIILL();
        List<C20926316ny> value = this.b.o.getValue();
        if (value != null) {
            for (C20926316ny c20926316ny : value) {
                String strLJ = c20926316ny.LJ();
                String str = c20926316ny.LIZIZ;
                boolean z2 = !Intrinsics.areEqual(str, this.b.f.getRoomContext().SS().getIdString());
                if (z2 && !this.b.LIZIZ(strLJ) && z2) {
                    if (z) {
                        this.f.add(strLJ);
                    } else {
                        this.f.remove(strLJ);
                    }
                    String str2 = "";
                    if (this.g && (guestInfo = C20900316jm.LJJIIZ(this).getGuestInfo(str, strLJ)) != null && (iAnchorLinkMicIdInfoBridgeLIZIZ = C267190ASk.LIZIZ(guestInfo)) != null) {
                        if (Intrinsics.areEqual(strLJ, iAnchorLinkMicIdInfoBridgeLIZIZ.getMainLinkMicId())) {
                            InterfaceC20923716nY interfaceC20923716nY = this.c;
                            String backupLinkMicId = iAnchorLinkMicIdInfoBridgeLIZIZ.getBackupLinkMicId();
                            if (backupLinkMicId == null) {
                                backupLinkMicId = "";
                            }
                            interfaceC20923716nY.LJIIIZ(backupLinkMicId, z, "syncMainToBack");
                        }
                        if (Intrinsics.areEqual(strLJ, iAnchorLinkMicIdInfoBridgeLIZIZ.getBackupLinkMicId())) {
                            InterfaceC20923716nY interfaceC20923716nY2 = this.c;
                            String mainLinkMicId = iAnchorLinkMicIdInfoBridgeLIZIZ.getMainLinkMicId();
                            if (mainLinkMicId == null) {
                                mainLinkMicId = "";
                            }
                            interfaceC20923716nY2.LJIIIZ(mainLinkMicId, z, "syncBackToMain");
                        }
                        if (z) {
                            HashSet<String> hashSet = this.f;
                            String mainLinkMicId2 = iAnchorLinkMicIdInfoBridgeLIZIZ.getMainLinkMicId();
                            if (mainLinkMicId2 == null) {
                                mainLinkMicId2 = "";
                            }
                            hashSet.add(mainLinkMicId2);
                            HashSet<String> hashSet2 = this.f;
                            String backupLinkMicId2 = iAnchorLinkMicIdInfoBridgeLIZIZ.getBackupLinkMicId();
                            if (backupLinkMicId2 == null) {
                                backupLinkMicId2 = "";
                            }
                            hashSet2.add(backupLinkMicId2);
                        } else {
                            this.f.remove(iAnchorLinkMicIdInfoBridgeLIZIZ.getMainLinkMicId());
                            this.f.remove(iAnchorLinkMicIdInfoBridgeLIZIZ.getBackupLinkMicId());
                        }
                    }
                    C20949916rm c20949916rm = c20926316ny.LJI;
                    if (!Intrinsics.areEqual(c20949916rm.LJI.getValue(), Boolean.valueOf(z))) {
                        InterfaceC20923716nY interfaceC20923716nY3 = c20949916rm.LJ;
                        if (interfaceC20923716nY3 != null) {
                            String str3 = c20949916rm.LIZJ;
                            if (str3 != null) {
                                str2 = str3;
                            }
                            interfaceC20923716nY3.LJIIIZ(str2, z, "MuteComponent_allmute");
                        }
                        c20949916rm.LJI.setValue(Boolean.valueOf(z));
                    }
                }
            }
        }
        if (z) {
            DisposableKt.bind(C17AR.LIZ(this.a.LLZ().LJJJJI(this.a.getRoomID(), C20900316jm.LJJIJLIJ(this).LIZ(), 1)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(140), 535), new AConsumerS128S0100000_41((Object) new AObjectS132S0000000_41(8), 70)), this.i);
            C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f11a717, new Object[0]), 0);
        } else {
            C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f11a71f, new Object[0]), 0);
        }
    }

    @Override // X.InterfaceC20951616s3
    public final void LJ(boolean z, boolean z2) {
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            ((InterfaceC20950116ro) it.next()).LIZLLL(z, z2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0013 A[PHI: r1
      0x0013: PHI (r1v3 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String) binds: [B:7:0x0011, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC20951616s3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService r0 = r5.b
            X.16ny r4 = r0.LIZJ(r6, r7)
            java.lang.String r2 = ""
            if (r4 == 0) goto L10
            java.lang.String r1 = r4.LJ()
            if (r1 != 0) goto L13
        L10:
            r1 = r2
            if (r4 == 0) goto L18
        L13:
            java.lang.String r0 = r4.LIZIZ
            if (r0 == 0) goto L18
            r2 = r0
        L18:
            com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService r0 = r5.b
            X.0ohL r0 = r0.f
            X.17G4 r0 = r0.getRoomContext()
            com.bytedance.android.live.base.model.user.IBaseUserBase r0 = r0.SS()
            java.lang.String r0 = r0.getIdString()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            r3 = 0
            if (r0 != 0) goto L43
            com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService r0 = r5.b
            boolean r2 = r0.LIZIZ(r1)
        L35:
            r1 = 1
            if (r4 == 0) goto L40
            boolean r0 = X.C20950016rn.LIZ(r4)
            if (r0 != r1) goto L40
        L3e:
            r3 = 1
        L3f:
            return r3
        L40:
            if (r2 == 0) goto L3f
            goto L3e
        L43:
            r2 = 0
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.component.MultiMuteManager.LJI(java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20951616s3
    public final void LIZJ(boolean z, C20909416lF source, boolean z2) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (z && ((Boolean) AnonymousClass1768.LJJJJJ.getValue(null, AnonymousClass1768.LIZ[45])).booleanValue() && !z2) {
            this.a.mj0().LJIIJ(new AObjectS25S0210000_43(this, z, source, 0));
        } else {
            LJIILIIL(z);
        }
    }

    public MultiMuteManager(InterfaceC20900716jq context, RevLinkDomainAnchorService domainService, InterfaceC20923716nY rtcManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(domainService, "domainService");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        this.a = context;
        this.b = domainService;
        this.c = rtcManager;
        this.d = "MultiMuteManager";
        this.e = new ArrayList();
        this.f = new HashSet<>();
        this.g = !C0Q74.LIZ.LIZ();
        this.h = true;
        this.i = new CompositeDisposable();
        this.j = new CompositeDisposable();
        this.k = new C20888316hq();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d A[PHI: r7
      0x001d: PHI (r7v6 java.lang.String) = (r7v0 java.lang.String), (r7v7 java.lang.String) binds: [B:7:0x0017, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019 A[PHI: r7
      0x0019: PHI (r7v7 java.lang.String) = (r7v0 java.lang.String), (r7v8 java.lang.String) binds: [B:7:0x0017, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(java.lang.String r22, java.lang.String r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.component.MultiMuteManager.LJIILJJIL(java.lang.String, java.lang.String, boolean):void");
    }

    @Override // X.InterfaceC20951616s3
    public final void LJFF(final String str, final String str2, final boolean z, final AbstractC20909216lD source, boolean z2) {
        String nickName;
        IAnchorLinkUser guestInfo;
        IBaseUser user;
        Intrinsics.checkNotNullParameter(source, "source");
        if (z && AnonymousClass1768.LJFF() && !z2) {
            C20926316ny c20926316nyLIZJ = this.b.LIZJ(str, str2);
            C20888316hq c20888316hq = this.k;
            if (c20926316nyLIZJ == null || (guestInfo = c20926316nyLIZJ.LIZLLL.getGuestInfo(c20926316nyLIZJ.LIZIZ, null)) == null || (user = guestInfo.getUser()) == null || (nickName = user.getNickName()) == null) {
                nickName = "";
            }
            c20888316hq.getClass();
            final String strLIZ = C20888316hq.LIZ(nickName);
            if (strLIZ == null) {
                strLIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f119b83, new Object[0]);
            }
            this.a.mj0().LJIIJ(new Function1() { // from class: X.16nL
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    String str3 = strLIZ;
                    MultiMuteManager multiMuteManager = this;
                    String str4 = str;
                    String str5 = str2;
                    boolean z3 = z;
                    AbstractC20909216lD abstractC20909216lD = source;
                    C20922616nN showMuteCheckDialog = (C20922616nN) obj;
                    Intrinsics.checkNotNullParameter(showMuteCheckDialog, "$this$showMuteCheckDialog");
                    showMuteCheckDialog.LIZ = new Function1(str4, str5, z3, abstractC20909216lD) { // from class: X.16nB
                        public final /* synthetic */ String b;
                        public final /* synthetic */ String c;
                        public final /* synthetic */ boolean d;

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            String strLIZJ;
                            String str6;
                            C20897916jO c20897916jOYF0;
                            String linkAnchorCount;
                            MultiMuteManager multiMuteManager2 = this.a;
                            String str7 = this.b;
                            String str8 = this.c;
                            boolean z4 = this.d;
                            C210017170i c210017170i = (C210017170i) obj2;
                            Intrinsics.checkNotNullParameter(c210017170i, "<this>");
                            C20921316nA c20921316nALJJIL = C20900316jm.LJJIL(multiMuteManager2);
                            c20921316nALJJIL.getClass();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            C20900016jj c20900016jjLJIIJJI = c20921316nALJJIL.LJIIJJI();
                            String str9 = "";
                            if (c20900016jjLJIIJJI == null) {
                                strLIZJ = "";
                            } else {
                                strLIZJ = c20900016jjLJIIJJI.LIZJ();
                            }
                            linkedHashMap.put("connection_type", strLIZJ);
                            InterfaceC20897816jN interfaceC20897816jN = c20921316nALJJIL.LIZLLL;
                            if (interfaceC20897816jN != null && (c20897916jOYF0 = interfaceC20897816jN.YF0()) != null && (linkAnchorCount = c20897916jOYF0.getLinkAnchorCount()) != null) {
                                str9 = linkAnchorCount;
                            }
                            linkedHashMap.put("anchor_cnt", str9);
                            linkedHashMap.put("action_type", "click");
                            linkedHashMap.put("click_content", "close");
                            if (AnonymousClass1768.LJFF()) {
                                str6 = "0";
                            } else {
                                str6 = ProfileManager.VERSION;
                            }
                            linkedHashMap.put("is_mention_again", str6);
                            C1148580fsz c1148580fsz = new C1148580fsz();
                            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                            C20936016pX c20936016pX = new C20936016pX();
                            C20903816kL c20903816kLLJFF = c20921316nALJJIL.LJFF();
                            if (c20903816kLLJFF != null) {
                                c20903816kLLJFF.LIZ(c20936016pX);
                            }
                            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                            c20936016pX.LIZIZ(LogCommon.ROOM);
                            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                            ScopeManager.LIZ.getClass();
                            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                            if (objLJFF != null) {
                                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_mute_window", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                                c210017170i.LIZ.invoke();
                                multiMuteManager2.LJIILJJIL(str7, str8, z4);
                                return Unit.INSTANCE;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                        }
                    };
                    showMuteCheckDialog.LIZIZ = str3;
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        LJIILJJIL(str, str2, z);
    }

    @Override // X.InterfaceC20951616s3
    public final void LJIIL(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        String strLJ;
        String str2;
        boolean z5;
        String str3;
        C20926316ny c20926316nyLIZJ = this.b.LIZJ(str, null);
        if (c20926316nyLIZJ == null || (strLJ = c20926316nyLIZJ.LJ()) == null) {
            strLJ = "";
        }
        int i = 100;
        if (z2) {
            InterfaceC20923716nY interfaceC20923716nY = this.c;
            if (z) {
                z5 = false;
            } else {
                z5 = z3;
            }
            interfaceC20923716nY.LJIIIZ(strLJ, z5, "syncChorusState");
            if (!z) {
                this.c.LJLJI(strLJ, 100, "multiChorusAutoUnMute");
                if (z3) {
                    InterfaceC20981816wv interfaceC20981816wvLLZ = this.a.LLZ();
                    long roomID = this.a.getRoomID();
                    if (c20926316nyLIZJ != null) {
                        str3 = c20926316nyLIZJ.LIZIZ;
                    } else {
                        str3 = null;
                    }
                    DisposableKt.bind(C17AR.LIZ(interfaceC20981816wvLLZ.LIZ(7, roomID, C20900316jm.LJJIJLIJ(this).LIZ(), str3)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(139), 532), new AConsumerS128S0100000_41((Object) new AObjectS132S0000000_41(7), 69)), this.i);
                }
            }
        }
        if (z4) {
            InterfaceC20923716nY interfaceC20923716nY2 = this.c;
            if (z) {
                i = 0;
            }
            interfaceC20923716nY2.LJLJI(strLJ, i, "multiChorus");
        }
        if (z && !z2 && z4) {
            AnonymousClass1768.LJJJJI.setValue(null, AnonymousClass1768.LIZ[43], Integer.valueOf(AnonymousClass1768.LJIIL() + 1));
        }
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            InterfaceC20950116ro interfaceC20950116ro = (InterfaceC20950116ro) it.next();
            if (c20926316nyLIZJ != null) {
                str2 = c20926316nyLIZJ.LIZIZ;
            } else {
                str2 = null;
            }
            interfaceC20950116ro.LIZJ(str2, strLJ, z, z2, z3, z4);
        }
    }
}
