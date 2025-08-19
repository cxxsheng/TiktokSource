package X;

import Y.AActionS602S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS46S0000000_43;
import android.graphics.RectF;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.16sL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20953416sL extends C1627510sLS implements C0QHP, InterfaceC1641120shP {
    public final InterfaceC20896516jA b;
    public final InterfaceC1487320ohL c;
    public final InterfaceC20901816k1 d;
    public final CompositeDisposable e;
    public final boolean f;
    public AbstractC20975316vs g;
    public final Map<Observer<Map<String, C0QHT>>, Observer<Map<String, C20953816sP>>> h;
    public final Lazy i;
    public final Map<Observer<Map<String, C0QHT>>, Observer<Map<String, C20953816sP>>> j;
    public final Lazy k;
    public C20953716sO l;

    /* renamed from: m, reason: collision with root package name */
    public C20886916hc f4330m;
    public final ConcurrentHashMap<String, C20953816sP> n;
    public final ConcurrentHashMap<String, C20953816sP> o;
    public final Lazy p;
    public final Lazy q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4331t;
    public boolean u;

    @Override // X.InterfaceC1641120shP
    public final void Gj0() {
        this.o.clear();
    }

    public final C20903316kG LLLIIII() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLIIII();
        }
        return null;
    }

    public final C20953616sN b1() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.b1();
        }
        return null;
    }

    public final HashSet<Observer<Map<String, C20953816sP>>> el1() {
        return (HashSet) this.p.getValue();
    }

    @Override // X.InterfaceC1641120shP
    public final void mD() {
        ((LiveData) this.k.getValue()).setValue(this.o);
    }

    @Override // X.C0QHP
    public final Pair<Integer, Integer> lg() {
        Pair<Integer, Integer> pairLIZIZ;
        C20953616sN c20953616sNB1 = b1();
        if (c20953616sNB1 == null || (pairLIZIZ = c20953616sNB1.LIZIZ(this.g)) == null) {
            return TuplesKt.to(0, 0);
        }
        return pairLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    @Override // X.C0QHP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJZ() {
        /*
            r4 = this;
            boolean r0 = r4.f
            r3 = 1
            if (r0 != 0) goto L16
            X.16k1 r0 = r4.d
            if (r0 == 0) goto L31
            X.16jk r0 = r0.i()
        Ld:
            r2 = 0
            if (r0 == 0) goto L17
            boolean r0 = r0.LIZIZ()
            if (r0 != r3) goto L17
        L16:
            r2 = 1
        L17:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "initRenderFilter isInLink="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "RevLinkWindowRegionContext"
            X.C21223317um.LIZLLL(r0, r1)
            if (r2 == 0) goto L33
            r4.r = r3
            return
        L31:
            r0 = 0
            goto Ld
        L33:
            r4.s = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20953416sL.LJJJZ():void");
    }

    public final void Zk1() {
        InterfaceC907550ZcE interfaceC907550ZcEDl1;
        if (this.f4331t && (interfaceC907550ZcEDl1 = dl1()) != null) {
            boolean zIsEnable = interfaceC907550ZcEDl1.isEnable();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("disableRenderFilterForLiveCore curEnable=");
            sb.append(zIsEnable);
            sb.append(" isSingle=");
            sb.append(interfaceC907550ZcEDl1.isSingleInputMode());
            C21223317um.LIZLLL("RevLinkWindowRegionContext", StringBuilderCache.release(sb));
            if (zIsEnable) {
                this.f4331t = false;
                C20867016eP.LIZIZ();
            }
            C671910QHa.LIZ("", true, false, true);
        }
    }

    public final void al1() {
        if (!this.u) {
            return;
        }
        boolean zC = ((InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class)).C();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disableRenderFilterForPlayer curEnable=");
        sb.append(zC);
        C21223317um.LIZLLL("RevLinkWindowRegionContext", StringBuilderCache.release(sb));
        if (zC) {
            C671910QHa.LIZ("", false, false, true);
            this.u = false;
            C20867016eP.LIZIZ();
        }
    }

    @Override // X.C0QHP
    public final Map<String, C0QHT> jj0() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ConcurrentHashMap<String, C20953816sP> concurrentHashMap = this.o;
        if (concurrentHashMap != null) {
            for (Map.Entry<String, C20953816sP> entry : concurrentHashMap.entrySet()) {
                String key = entry.getKey();
                C20953816sP value = entry.getValue();
                Intrinsics.checkNotNullParameter(value, "<this>");
                linkedHashMap.put(key, new C0QHT(value.LIZ, value.LIZIZ, value.LIZJ, value.LIZLLL, value.LJ));
            }
        }
        return linkedHashMap;
    }

    @Override // X.C0QHP
    public final Map<String, C0QHT> BT() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((ConcurrentHashMap) cl1()).entrySet()) {
            Object key = entry.getKey();
            C20953816sP c20953816sP = (C20953816sP) entry.getValue();
            Intrinsics.checkNotNullParameter(c20953816sP, "<this>");
            linkedHashMap.put(key, new C0QHT(c20953816sP.LIZ, c20953816sP.LIZIZ, c20953816sP.LIZJ, c20953816sP.LIZLLL, c20953816sP.LJ));
        }
        return linkedHashMap;
    }

    public final Map<String, String> bl1() {
        String strLIZJ;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("renderW", String.valueOf(0));
        pairArr[1] = TuplesKt.to("renderH", String.valueOf(0));
        pairArr[2] = TuplesKt.to("screenW", String.valueOf(C1621630sBy.LJJI()));
        pairArr[3] = TuplesKt.to("screenH", String.valueOf(C1621630sBy.LJIL()));
        pairArr[4] = TuplesKt.to("enableRender", "0");
        if (b1() == null || (strLIZJ = C20953616sN.LIZJ(this.o)) == null) {
            strLIZJ = "";
        }
        pairArr[5] = TuplesKt.to("layerP", strLIZJ);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final Map<String, C20953816sP> cl1() {
        String idString;
        C17G4 roomContext;
        IRoomBase iRoomBaseSF0;
        IBaseUser owner;
        ConcurrentHashMap<String, C20953816sP> concurrentHashMap = this.n;
        C20953816sP c20953816sP = concurrentHashMap.get("left");
        InterfaceC1487320ohL interfaceC1487320ohL = this.c;
        String strLIZLLL = null;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (iRoomBaseSF0 = roomContext.sF0()) != null && (owner = iRoomBaseSF0.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        if (c20953816sP != null && idString != null && !StringsKt__StringsKt.isBlank(idString)) {
            concurrentHashMap.put(idString, c20953816sP);
        }
        C20953816sP c20953816sP2 = concurrentHashMap.get("right");
        C20903316kG c20903316kGLLLIIII = LLLIIII();
        if (c20903316kGLLLIIII != null) {
            strLIZLLL = c20903316kGLLLIIII.LIZLLL();
        }
        if (c20953816sP2 != null && strLIZLLL != null && !StringsKt__StringsKt.isBlank(strLIZLLL)) {
            concurrentHashMap.put(strLIZLLL, c20953816sP2);
        }
        return concurrentHashMap;
    }

    public final InterfaceC907550ZcE dl1() {
        InterfaceC20862716di interfaceC20862716diLJJZZIII;
        C20991216yR c20991216yRLJLJLJ;
        C20993716yq liveCore;
        InterfaceC20989816yD interfaceC20989816yD;
        C17G4 roomContext;
        InterfaceC20946216rB interfaceC20946216rBNI;
        C630860Oi1 c630860Oi1LJII;
        InterfaceC907550ZcE interfaceC907550ZcELJIJ;
        InterfaceC1487320ohL interfaceC1487320ohL = this.c;
        if (interfaceC1487320ohL == null || (roomContext = interfaceC1487320ohL.getRoomContext()) == null || (interfaceC20946216rBNI = roomContext.NI()) == null || (c630860Oi1LJII = interfaceC20946216rBNI.LJII()) == null || (interfaceC907550ZcELJIJ = c630860Oi1LJII.LJIJ()) == null) {
            InterfaceC20901816k1 interfaceC20901816k1 = this.d;
            if (interfaceC20901816k1 == null || (interfaceC20862716diLJJZZIII = interfaceC20901816k1.LJJZZIII()) == null || (c20991216yRLJLJLJ = interfaceC20862716diLJJZZIII.LJLJLJ()) == null || (liveCore = c20991216yRLJLJLJ.getLiveCore()) == null) {
                return null;
            }
            Object obj = liveCore.LIZ;
            if (obj instanceof InterfaceC406280Fpf) {
                if (!(obj instanceof InterfaceC20989816yD)) {
                    obj = null;
                }
                interfaceC20989816yD = (InterfaceC20989816yD) obj;
            } else {
                Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(InterfaceC20989816yD.class), liveCore.LIZIZ);
                if (!(objLJ instanceof InterfaceC20989816yD)) {
                    objLJ = null;
                }
                interfaceC20989816yD = (InterfaceC20989816yD) objLJ;
            }
            if (interfaceC20989816yD == null) {
                return null;
            }
            return interfaceC20989816yD.LJIJ();
        }
        return interfaceC907550ZcELJIJ;
    }

    public final void fl1() {
        String strLIZ;
        InterfaceC907550ZcE interfaceC907550ZcEDl1;
        C21223317um.LIZLLL("RevLinkWindowRegionContext", "onLinkDestroy");
        this.g = C20976816w7.LJ;
        al1();
        Zk1();
        if (this.s) {
            C21223317um.LIZLLL("RevLinkWindowRegionContext", "releaseRenderFilterForPlayer");
            ((InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class)).releaseEffect();
            this.s = false;
        }
        if (this.r && (interfaceC907550ZcEDl1 = dl1()) != null) {
            C21223317um.LIZLLL("RevLinkWindowRegionContext", "releaseRenderFilterForLiveCore");
            interfaceC907550ZcEDl1.release();
            this.r = false;
        }
        this.n.clear();
        this.o.clear();
        if (this.f) {
            C20953616sN c20953616sNB1 = b1();
            if (c20953616sNB1 != null) {
                strLIZ = c20953616sNB1.LIZ();
            } else {
                strLIZ = "";
            }
            LH(strLIZ, new RectF(0.0f, 0.0f, 1.0f, 1.0f));
        }
        C20953716sO c20953716sO = this.l;
        if (c20953716sO != null) {
            ((LinkedHashMap) c20953716sO.LIZJ).clear();
            c20953716sO.LIZLLL = null;
            c20953716sO.LJ = null;
            c20953716sO.LJFF = null;
        }
        C20886916hc c20886916hc = this.f4330m;
        if (c20886916hc != null) {
            c20886916hc.LIZLLL = null;
            c20886916hc.LJ = null;
            c20886916hc.LJFF = null;
            c20886916hc.LJI = null;
            c20886916hc.LJII = null;
            c20886916hc.LJIIIIZZ = null;
            c20886916hc.LJIIIZ = null;
            c20886916hc.LJIIJ = null;
        }
        mD();
        ((LiveData) this.i.getValue()).setValue(this.n);
    }

    @Override // X.InterfaceC1641120shP
    public final Map<String, String> getUidToStreamRegionKeyMap() {
        boolean z;
        int iLIZJ;
        String strLIZLLL;
        C17G4 roomContext;
        IRoomBase iRoomBaseSF0;
        IBaseUser owner;
        String idString;
        C20900116jk c20900116jkI;
        String strLIZJ;
        C17G4 roomContext2;
        IRoomBase iRoomBaseSF02;
        IBaseUser owner2;
        String idString2;
        InterfaceC20872216fF interfaceC20872216fFO0;
        InterfaceC20941316qO linkUserCenter;
        Map<String, String> mapLJIIL;
        InterfaceC20887716hk interfaceC20887716hkO;
        int iLIZJ2;
        String strLIZJ2;
        String idString3;
        InterfaceC20872216fF interfaceC20872216fFO02;
        InterfaceC20941316qO linkUserCenter2;
        Map<String, String> mapLJIIL2;
        InterfaceC20887716hk interfaceC20887716hkO2;
        C17G4 roomContext3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1487320ohL interfaceC1487320ohL = this.c;
        if (interfaceC1487320ohL != null && (roomContext3 = interfaceC1487320ohL.getRoomContext()) != null && roomContext3.Qv()) {
            z = true;
        } else {
            z = false;
        }
        String strLIZLLL2 = null;
        String strLIZ = "";
        if (z) {
            InterfaceC20901816k1 interfaceC20901816k1 = this.d;
            if (interfaceC20901816k1 != null && (interfaceC20887716hkO2 = interfaceC20901816k1.O()) != null) {
                iLIZJ2 = interfaceC20887716hkO2.LIZJ();
            } else {
                iLIZJ2 = 0;
            }
            if (C20863616dr.LIZ(iLIZJ2, 64)) {
                InterfaceC20901816k1 interfaceC20901816k12 = this.d;
                if (interfaceC20901816k12 != null && (interfaceC20872216fFO02 = interfaceC20901816k12.O0()) != null && (linkUserCenter2 = interfaceC20872216fFO02.getLinkUserCenter()) != null && (mapLJIIL2 = linkUserCenter2.LJIIL()) != null) {
                    linkedHashMap.putAll(mapLJIIL2);
                }
            } else if (C20863616dr.LIZ(iLIZJ2, 4)) {
                C20903316kG c20903316kGLLLIIII = LLLIIII();
                if (c20903316kGLLLIIII != null) {
                    strLIZLLL2 = c20903316kGLLLIIII.LIZLLL();
                }
                C20903316kG c20903316kGLLLIIII2 = LLLIIII();
                if (c20903316kGLLLIIII2 == null || (strLIZJ2 = c20903316kGLLLIIII2.LIZJ()) == null) {
                    strLIZJ2 = "";
                }
                if (strLIZLLL2 != null) {
                    linkedHashMap.put(strLIZLLL2, strLIZJ2);
                }
            }
            IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
            if (currentUser == null || (idString3 = currentUser.getIdString()) == null) {
                idString3 = "";
            }
            if (idString3.length() > 0) {
                C20953616sN c20953616sNB1 = b1();
                if (c20953616sNB1 != null) {
                    strLIZ = c20953616sNB1.LIZ();
                }
                linkedHashMap.put(idString3, strLIZ);
            }
        } else {
            InterfaceC20901816k1 interfaceC20901816k13 = this.d;
            if (interfaceC20901816k13 != null && (interfaceC20887716hkO = interfaceC20901816k13.O()) != null) {
                iLIZJ = interfaceC20887716hkO.LIZJ();
            } else {
                iLIZJ = 0;
            }
            if (C20863616dr.LIZ(iLIZJ, 64)) {
                InterfaceC20901816k1 interfaceC20901816k14 = this.d;
                if (interfaceC20901816k14 != null && (interfaceC20872216fFO0 = interfaceC20901816k14.O0()) != null && (linkUserCenter = interfaceC20872216fFO0.getLinkUserCenter()) != null && (mapLJIIL = linkUserCenter.LJIIL()) != null) {
                    linkedHashMap.putAll(mapLJIIL);
                    return linkedHashMap;
                }
            } else if (C20863616dr.LIZ(iLIZJ, 4)) {
                InterfaceC20901816k1 interfaceC20901816k15 = this.d;
                if (interfaceC20901816k15 != null && (c20900116jkI = interfaceC20901816k15.i()) != null && c20900116jkI.LIZIZ()) {
                    InterfaceC1487320ohL interfaceC1487320ohL2 = this.c;
                    if (interfaceC1487320ohL2 != null && (roomContext2 = interfaceC1487320ohL2.getRoomContext()) != null && (iRoomBaseSF02 = roomContext2.sF0()) != null && (owner2 = iRoomBaseSF02.getOwner()) != null && (idString2 = owner2.getIdString()) != null) {
                        linkedHashMap.put(idString2, ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).getSelfAnchorLinkMicId());
                    }
                    C20903316kG c20903316kGLLLIIII3 = LLLIIII();
                    if (c20903316kGLLLIIII3 != null) {
                        strLIZLLL2 = c20903316kGLLLIIII3.LIZLLL();
                    }
                    C20903316kG c20903316kGLLLIIII4 = LLLIIII();
                    if (c20903316kGLLLIIII4 != null && (strLIZJ = c20903316kGLLLIIII4.LIZJ()) != null) {
                        strLIZ = strLIZJ;
                    }
                    if (strLIZLLL2 != null) {
                        linkedHashMap.put(strLIZLLL2, strLIZ);
                        return linkedHashMap;
                    }
                } else {
                    InterfaceC1487320ohL interfaceC1487320ohL3 = this.c;
                    if (interfaceC1487320ohL3 != null && (roomContext = interfaceC1487320ohL3.getRoomContext()) != null && (iRoomBaseSF0 = roomContext.sF0()) != null && (owner = iRoomBaseSF0.getOwner()) != null && (idString = owner.getIdString()) != null) {
                        linkedHashMap.put(idString, idString);
                    }
                    C20903316kG c20903316kGLLLIIII5 = LLLIIII();
                    if (c20903316kGLLLIIII5 != null && (strLIZLLL = c20903316kGLLLIIII5.LIZLLL()) != null) {
                        linkedHashMap.put(strLIZLLL, strLIZLLL);
                        return linkedHashMap;
                    }
                }
            }
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1641120shP
    public final void Hq0(Observer<Map<String, C20953816sP>> newObserver) {
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        if (!el1().contains(newObserver)) {
            return;
        }
        el1().remove(newObserver);
        ((LiveData) this.i.getValue()).removeObserver(newObserver);
    }

    @Override // X.InterfaceC1641120shP
    public final void JS0(Observer<Map<String, C20953816sP>> newObserver) {
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        if (el1().contains(newObserver)) {
            return;
        }
        el1().add(newObserver);
        ((LiveData) this.i.getValue()).observeForever(newObserver);
    }

    public final void gl1(String key, C20953816sP region) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(region, "region");
        C20953816sP c20953816sP = this.n.get(key);
        if (c20953816sP != null && c20953816sP.equals(region)) {
            return;
        }
        this.n.put(key, region);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uiRegions key=");
        sb.append(key);
        sb.append(" region=");
        sb.append(region);
        C21223317um.LIZLLL("RevLinkWindowRegionContext", StringBuilderCache.release(sb));
    }

    public final void hl1(String key, C20953816sP region) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(region, "region");
        C20953816sP c20953816sP = this.o.get(key);
        if (c20953816sP != null && c20953816sP.equals(region)) {
            return;
        }
        this.o.put(key, region);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateStreamRegion key=");
        sb.append(key);
        sb.append(" region=");
        sb.append(region);
        C21223317um.LIZLLL("RevLinkWindowRegionContext", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1641120shP
    public final boolean LH(String key, RectF rect) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rect, "rect");
        C20953816sP c20953816sP = this.o.get(key);
        if (c20953816sP != null && Float.compare(c20953816sP.LIZIZ, rect.left) == 0 && Float.compare(c20953816sP.LIZJ, rect.top) == 0 && Float.compare(c20953816sP.LIZLLL, rect.right - rect.left) == 0 && Float.compare(c20953816sP.LJ, rect.bottom - rect.top) == 0) {
            return false;
        }
        ConcurrentHashMap<String, C20953816sP> concurrentHashMap = this.o;
        float f = rect.left;
        float f2 = rect.top;
        concurrentHashMap.put(key, new C20953816sP(key, f, f2, rect.right - f, rect.bottom - f2));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateStreamRegion key=");
        sb.append(key);
        sb.append(" rect=");
        sb.append(rect);
        C21223317um.LIZLLL("RevLinkWindowRegionContext", StringBuilderCache.release(sb));
        return true;
    }

    public C20953416sL(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1) {
        boolean zQv;
        String strLIZ;
        C17G4 roomContext;
        this.b = interfaceC20896516jA;
        this.c = interfaceC1487320ohL;
        this.d = interfaceC20901816k1;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.e = compositeDisposable;
        this.g = C20976816w7.LJ;
        this.h = new HashMap();
        this.i = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(136));
        this.j = new HashMap();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(137));
        this.k = lazy;
        this.n = new ConcurrentHashMap<>();
        this.o = new ConcurrentHashMap<>();
        this.p = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(138));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(139));
        this.q = lazy2;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            zQv = roomContext.Qv();
        } else {
            zQv = false;
        }
        this.f = zQv;
        AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 37);
        if (!((HashSet) lazy2.getValue()).contains(aObjectS180S0100000_43)) {
            ((HashSet) lazy2.getValue()).add(aObjectS180S0100000_43);
            ((LiveData) lazy.getValue()).observeForever(aObjectS180S0100000_43);
        }
        if (zQv) {
            C20953616sN c20953616sNB1 = b1();
            if (c20953616sNB1 != null) {
                strLIZ = c20953616sNB1.LIZ();
            } else {
                strLIZ = "";
            }
            LH(strLIZ, new RectF(0.0f, 0.0f, 1.0f, 1.0f));
        }
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 17)), compositeDisposable);
    }

    @Override // X.InterfaceC1641120shP
    public final void M71(String scene, boolean z, boolean z2) {
        boolean z3;
        String strLIZJ;
        Pair<Integer, Integer> pairLIZIZ;
        String strLIZJ2;
        InterfaceC20901816k1 interfaceC20901816k1;
        C20900116jk c20900116jkI;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (this.f || ((interfaceC20901816k1 = this.d) != null && (c20900116jkI = interfaceC20901816k1.i()) != null && c20900116jkI.LIZIZ())) {
            z3 = true;
        } else {
            z3 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableRenderFilter isInLink=");
        sb.append(z3);
        sb.append(" enable=");
        sb.append(z);
        C21223317um.LIZ("RevLinkWindowRegionContext", StringBuilderCache.release(sb));
        if (z3) {
            InterfaceC907550ZcE interfaceC907550ZcEDl1 = dl1();
            if (interfaceC907550ZcEDl1 != null) {
                if (interfaceC907550ZcEDl1.isEnable() != z) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("enableRenderFilterForLiveCore enable:");
                    sb2.append(z);
                    C21223317um.LIZLLL("RevLinkWindowRegionContext", StringBuilderCache.release(sb2));
                    C671910QHa.LIZ(scene, true, z, z2);
                    this.f4331t = z;
                    if (z) {
                        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                        if (iPerformanceManager != null) {
                            iPerformanceManager.monitorPerformance("revlink_gift_show");
                            iPerformanceManager.onModuleStart("revlink_gift_show", C20867016eP.LIZ());
                        }
                    } else {
                        C20867016eP.LIZIZ();
                        return;
                    }
                } else if (!z) {
                    return;
                }
                C20953616sN c20953616sNB1 = b1();
                if (c20953616sNB1 != null && (pairLIZIZ = c20953616sNB1.LIZIZ(this.g)) != null) {
                    interfaceC907550ZcEDl1.setMixOutput(pairLIZIZ.getFirst().intValue(), pairLIZIZ.getSecond().intValue());
                    ConcurrentHashMap<String, C20953816sP> concurrentHashMap = this.o;
                    if (concurrentHashMap != null && b1() != null && (strLIZJ2 = C20953616sN.LIZJ(concurrentHashMap)) != null) {
                        InterfaceC631670OjK videoEffectManager = interfaceC907550ZcEDl1.getVideoEffectManager();
                        if (videoEffectManager != null) {
                            videoEffectManager.setRenderCacheString("LiveGrids", strLIZJ2);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("enableRenderFilter notifyStreamRegionUpdate:");
                        sb3.append(strLIZJ2);
                        C21223317um.LIZLLL("RevLinkWindowRegionContext", StringBuilderCache.release(sb3));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC20886316hW interfaceC20886316hW = (InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class);
        if (interfaceC20886316hW.C() != z) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("enableRenderFilterForPlayer enable:");
            sb4.append(z);
            C21223317um.LIZLLL("RevLinkWindowRegionContext", StringBuilderCache.release(sb4));
            C671910QHa.LIZ(scene, false, z, z2);
            this.u = z;
            if (z) {
                IPerformanceManager iPerformanceManager2 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager2 != null) {
                    iPerformanceManager2.monitorPerformance("revlink_gift_show");
                    iPerformanceManager2.onModuleStart("revlink_gift_show", C20867016eP.LIZ());
                }
            } else {
                C20867016eP.LIZIZ();
                return;
            }
        } else if (!z) {
            return;
        }
        ConcurrentHashMap<String, C20953816sP> concurrentHashMap2 = this.o;
        if (concurrentHashMap2 == null) {
            return;
        }
        if (b1() == null || (strLIZJ = C20953616sN.LIZJ(concurrentHashMap2)) == null) {
            strLIZJ = "";
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("enableRenderFilter notifyStreamRegionUpdate:");
        sb5.append(strLIZJ);
        C21223317um.LIZLLL("RevLinkWindowRegionContext", StringBuilderCache.release(sb5));
        interfaceC20886316hW.kJ(strLIZJ);
    }
}
