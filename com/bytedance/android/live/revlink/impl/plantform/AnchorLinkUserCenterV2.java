package com.bytedance.android.live.revlink.impl.plantform;

import O.O;
import X.C0AYM;
import X.C0AYO;
import X.C17G4;
import X.C1920220zxZ;
import X.C20310414Sl;
import X.C20868316ec;
import X.C20870816f1;
import X.C20872016fD;
import X.C20882316gs;
import X.C20893516ig;
import X.C20901216jv;
import X.C20902216k5;
import X.C20902716kA;
import X.C20902916kC;
import X.C20903816kL;
import X.C20939316q4;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.C267190ASk;
import X.InterfaceC1487320ohL;
import X.InterfaceC1641590siA;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import X.InterfaceC20938316pu;
import X.InterfaceC20939616q7;
import X.InterfaceC20941316qO;
import X.InterfaceC20981816wv;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS0S1101100_43;
import Y.AObjectS0S1102100_43;
import Y.AObjectS345S0200000_43;
import android.util.LruCache;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenuelink.usercenter.ListUpdateType;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkmicUIConfig;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkMicIdInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes39.dex */
public final class AnchorLinkUserCenterV2 implements InterfaceC20941316qO {
    public static final /* synthetic */ int LJIJJ = 0;
    public final InterfaceC20896516jA LIZ;
    public final InterfaceC1487320ohL LIZIZ;
    public final InterfaceC20901816k1 LIZJ;
    public final InterfaceC1641590siA LIZLLL;
    public C20310414Sl LJIILIIL;
    public ILinkmicUIConfig LJIILJJIL;
    public final boolean LJIILLIIL;
    public final List<Integer> LJIIZILJ;
    public C1920220zxZ LJIJ;
    public String LJIJI;
    public final List<IAnchorLinkUser> LJ = new CopyOnWriteArrayList();
    public final List<IAnchorLinkUser> LJFF = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList<C20870816f1> LJI = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<IBaseUser> LJII = new CopyOnWriteArrayList<>();
    public final ArrayList<IAnchorLinkUser> LJIIIIZZ = new ArrayList<>();
    public final LruCache<String, IAnchorLinkUser> LJIIIZ = new LruCache<>(15);
    public final CompositeDisposable LJIIJ = new CompositeDisposable();
    public final CopyOnWriteArrayList<InterfaceC20939616q7> LJIIJJI = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<Function1<IAnchorLinkUserList, Unit>> LJIIL = new CopyOnWriteArrayList<>();
    public final CompositeDisposable LJIILL = new CompositeDisposable();

    static {
        new C20872016fD();
    }

    @Override // X.InterfaceC20944616qv
    public final List<IAnchorLinkUser> LIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC20941316qO
    public final List<IBaseUser> LJFF() {
        return this.LJII;
    }

    @Override // X.InterfaceC20941316qO
    public final ILinkmicUIConfig LJIILIIL() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC20941316qO
    public final String LJIJJLI() {
        return this.LJIJI;
    }

    @Override // X.InterfaceC20944616qv
    public final List<IAnchorLinkUser> getOnlineUserList() {
        return this.LJ;
    }

    @Override // X.InterfaceC20941316qO
    public final List<C20870816f1> LJIIIIZZ() {
        return CollectionsKt___CollectionsKt.toList(this.LJI);
    }

    @Override // X.InterfaceC20941316qO
    public final List<IAnchorLinkUser> LLILZIL() {
        return CollectionsKt___CollectionsKt.toList(this.LJIIIIZZ);
    }

    public final C20882316gs LJJII() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLLJ();
        }
        return null;
    }

    public final C20902916kC LJJIII() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.n();
        }
        return null;
    }

    public final C20902716kA LJJIIJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.M1();
        }
        return null;
    }

    public final C20903816kL LJJIIZI() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.N();
        }
        return null;
    }

    public final C20939316q4 LJJIJIIJI() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.x1();
        }
        return null;
    }

    public final C20902216k5 LJJIJIIJIL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.A2();
        }
        return null;
    }

    public final int LJJIIZ() {
        InterfaceC20938316pu interfaceC20938316puLLILIL;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null && (interfaceC20938316puLLILIL = interfaceC20901816k1.LLILIL()) != null && interfaceC20938316puLLILIL.S1()) {
            return 1;
        }
        return 7;
    }

    public final IRoom LJJIJ() {
        IRoomBase iRoomBaseSF0;
        C17G4 roomContext;
        InterfaceC1487320ohL interfaceC1487320ohL = this.LIZIZ;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        return (IRoom) iRoomBaseSF0;
    }

    @Override // X.InterfaceC20941316qO
    public final int LLILZ() {
        if (!(!this.LJ.isEmpty())) {
            return 1;
        }
        return ((CopyOnWriteArrayList) this.LJ).size();
    }

    public final void LJJI() {
        Observable observableI91;
        Disposable disposableSubscribe;
        InterfaceC1641590siA interfaceC1641590siA = this.LIZLLL;
        if (interfaceC1641590siA != null && (observableI91 = interfaceC1641590siA.i91(C2482809hP.LIZ(C2482709hO.LJFF), false, null)) != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnchorLinkUserCenterV2$attach$1(this), 1004))) != null) {
            DisposableKt.bind(disposableSubscribe, this.LJIILL);
        }
    }

    @Override // X.InterfaceC20941316qO
    public final List<IBaseUser> LLILII() {
        CopyOnWriteArrayList<C20870816f1> copyOnWriteArrayList = this.LJI;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
        Iterator<C20870816f1> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LIZ);
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    @Override // X.InterfaceC20944616qv
    public final Map<String, String> LJIIL() {
        String idString;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, IAnchorLinkUser> mapSnapshot = this.LJIIIZ.snapshot();
        Intrinsics.checkNotNullExpressionValue(mapSnapshot, "snapshot(...)");
        ArrayList arrayList = new ArrayList(mapSnapshot.size());
        Iterator<Map.Entry<String, IAnchorLinkUser>> it = mapSnapshot.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            String idString2 = null;
            if (!it2.hasNext()) {
                break;
            }
            IAnchorLinkUser iAnchorLinkUser = (IAnchorLinkUser) it2.next();
            IBaseUser user = iAnchorLinkUser.getUser();
            if (user != null) {
                idString2 = user.getIdString();
            }
            String interactId = iAnchorLinkUser.getInteractId();
            if (idString2 != null && interactId != null) {
                linkedHashMap.put(idString2, interactId);
            }
        }
        for (IAnchorLinkUser iAnchorLinkUser2 : CollectionsKt___CollectionsKt.plus((Collection) this.LJ, (Iterable) this.LJFF)) {
            IBaseUser user2 = iAnchorLinkUser2.getUser();
            if (user2 != null) {
                idString = user2.getIdString();
            } else {
                idString = null;
            }
            String interactId2 = iAnchorLinkUser2.getInteractId();
            if (idString != null && interactId2 != null) {
                linkedHashMap.put(idString, interactId2);
            }
        }
        return linkedHashMap;
    }

    public final long LJJIIJZLJL() {
        C20902216k5 c20902216k5LJJIJIIJIL;
        C20902216k5 c20902216k5LJJIJIIJIL2;
        C20902216k5 c20902216k5LJJIJIIJIL3;
        C20893516ig c20893516igU2;
        long jLIZ;
        StringBuilder sb;
        C20893516ig c20893516igU22;
        C20893516ig c20893516igU23;
        Comparable comparable;
        StringBuilder sb2;
        C20893516ig c20893516igU24;
        C20902716kA c20902716kALJJIIJ;
        C20903816kL c20903816kLLJJIIZI = LJJIIZI();
        if (c20903816kLLJJIIZI != null && c20903816kLLJJIIZI.LIZJ() == 0 && (((c20902216k5LJJIJIIJIL = LJJIJIIJIL()) != null && c20902216k5LJJIJIIJIL.LJFF()) || ((c20902216k5LJJIJIIJIL2 = LJJIJIIJIL()) != null && c20902216k5LJJIJIIJIL2.LJ()))) {
            if (this.LJIILLIIL && (c20902716kALJJIIJ = LJJIIJ()) != null) {
                c20902716kALJJIIJ.LIZIZ("");
            }
            Long lValueOf = null;
            String str = " fixed";
            if (!this.LJIILLIIL && LJJIII() != null) {
                LJJIJ();
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
                if (interfaceC20901816k1 != null && interfaceC20901816k1.LLLLLLZZ() != null) {
                    C20902716kA c20902716kALJJIIJ2 = LJJIIJ();
                    if (c20902716kALJJIIJ2 != null && System.currentTimeMillis() - c20902716kALJJIIJ2.LIZJ >= 300) {
                        c20902716kALJJIIJ2.LIZJ = System.currentTimeMillis();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        InterfaceC20901816k1 interfaceC20901816k12 = c20902716kALJJIIJ2.LIZIZ;
                        if (interfaceC20901816k12 != null && (c20893516igU24 = interfaceC20901816k12.u2()) != null && (lValueOf = Long.valueOf(c20893516igU24.LIZ())) != null) {
                            comparable = lValueOf;
                        } else {
                            comparable = "null";
                        }
                        linkedHashMap.put("audience_channel_id", comparable);
                        if (lValueOf != null && lValueOf.longValue() != 0) {
                            sb2 = StringBuilderCache.get();
                            sb2.append("list");
                        } else {
                            sb2 = StringBuilderCache.get();
                            sb2.append("list");
                            str = " exception";
                        }
                        sb2.append(str);
                        linkedHashMap.put("error_msg", StringBuilderCache.release(sb2));
                        c20902716kALJJIIJ2.LIZJ("audience_use_link_context_channel_id", linkedHashMap);
                    }
                    InterfaceC20901816k1 interfaceC20901816k13 = this.LIZJ;
                    if (interfaceC20901816k13 == null || (c20893516igU23 = interfaceC20901816k13.u2()) == null) {
                        return 0L;
                    }
                    return c20893516igU23.LIZ();
                }
            }
            if (this.LJIILLIIL && (c20902216k5LJJIJIIJIL3 = LJJIJIIJIL()) != null && c20902216k5LJJIJIIJIL3.LJ() && LJJIII() != null) {
                LJJIJ();
                C20902716kA c20902716kALJJIIJ3 = LJJIIJ();
                if (c20902716kALJJIIJ3 != null && System.currentTimeMillis() - c20902716kALJJIIJ3.LIZJ >= 300) {
                    c20902716kALJJIIJ3.LIZJ = System.currentTimeMillis();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    InterfaceC20901816k1 interfaceC20901816k14 = c20902716kALJJIIJ3.LIZIZ;
                    if (interfaceC20901816k14 != null && (c20893516igU22 = interfaceC20901816k14.u2()) != null) {
                        jLIZ = c20893516igU22.LIZ();
                    } else {
                        jLIZ = 0;
                    }
                    linkedHashMap2.put("anchor_channel_id", Long.valueOf(jLIZ));
                    if (jLIZ != 0) {
                        sb = StringBuilderCache.get();
                        sb.append("list");
                    } else {
                        sb = StringBuilderCache.get();
                        sb.append("list");
                        str = " exception";
                    }
                    sb.append(str);
                    linkedHashMap2.put("error_msg", StringBuilderCache.release(sb));
                    c20902716kALJJIIJ3.LIZJ("anchor_use_link_context_channel_id", linkedHashMap2);
                }
                InterfaceC20901816k1 interfaceC20901816k15 = this.LIZJ;
                if (interfaceC20901816k15 == null || (c20893516igU2 = interfaceC20901816k15.u2()) == null) {
                    return 0L;
                }
                return c20893516igU2.LIZ();
            }
        }
        C20903816kL c20903816kLLJJIIZI2 = LJJIIZI();
        if (c20903816kLLJJIIZI2 == null) {
            return 0L;
        }
        return c20903816kLLJJIIZI2.LIZJ();
    }

    @Override // X.InterfaceC20944616qv
    public final void LJII(InterfaceC20939616q7 interfaceC20939616q7) {
        this.LJIIJJI.remove(interfaceC20939616q7);
    }

    @Override // X.InterfaceC20944616qv
    public final void LJIJ(InterfaceC20939616q7 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIIJJI.add(callback);
    }

    @Override // X.InterfaceC20941316qO
    public final void LJJ(IBaseUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LJIIJ(new C20870816f1(user, null));
    }

    @Override // X.InterfaceC20944616qv
    public final Disposable LJ(final Function2<? super List<? extends IAnchorLinkUser>, ? super Integer, Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        C20868316ec c20868316ec = new C20868316ec() { // from class: X.16q6
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZJ(int i, List<? extends IAnchorLinkUser> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                onChange.invoke(list, Integer.valueOf(i));
            }

            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LJIIIIZZ(int i, List<? extends IAnchorLinkUser> list) {
                Function2<List<? extends IAnchorLinkUser>, Integer, Unit> function2 = onChange;
                if (list == null) {
                    list = CollectionsKt__CollectionsKt.emptyList();
                }
                function2.invoke(list, Integer.valueOf(i));
            }
        };
        LJIJ(c20868316ec);
        return Disposables.INSTANCE.fromAction(new AObjectS345S0200000_43(this, c20868316ec, 40));
    }

    @Override // X.InterfaceC20941316qO
    public final void LJIIIZ(String str) {
        this.LJIJI = str;
        Iterator<InterfaceC20939616q7> it = this.LJIIJJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LJFF(str);
        }
    }

    @Override // X.InterfaceC20941316qO
    public final void LJIL(IAnchorLinkUserList iAnchorLinkUserList) {
        Iterator<Function1<IAnchorLinkUserList, Unit>> it = this.LJIIL.iterator();
        while (it.hasNext()) {
            it.next().invoke(iAnchorLinkUserList);
        }
    }

    @Override // X.InterfaceC20941316qO
    public final boolean LLILLJJLI(String str) {
        String idString;
        IBaseUser user;
        IAnchorLinkUser iAnchorLinkUserLIZIZ = C0AYM.LIZIZ(this.LJ);
        if (iAnchorLinkUserLIZIZ != null && (user = iAnchorLinkUserLIZIZ.getUser()) != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        return Intrinsics.areEqual(str, idString);
    }

    @Override // X.InterfaceC20941316qO
    public final void LIZIZ(boolean z) {
        int i;
        String strLIZIZ;
        LJJIJL(this, "CLEAR List");
        if (z) {
            i = 1;
        } else {
            i = 7;
        }
        ListUpdateType listUpdateType = ListUpdateType.CLEAR;
        C20882316gs c20882316gsLJJII = LJJII();
        if (c20882316gsLJJII == null || (strLIZIZ = c20882316gsLJJII.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        this.LJIJ = new C1920220zxZ(listUpdateType, "clearList", i, strLIZIZ, null, 0L, 112);
        this.LJIIIIZZ.clear();
        this.LJII.clear();
        ((CopyOnWriteArrayList) this.LJ).clear();
        this.LJI.clear();
    }

    @Override // X.InterfaceC20941316qO
    public final void LJIJI(IBaseUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LJII.remove(user);
        Iterator<InterfaceC20939616q7> it = this.LJIIJJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC20939616q7 next = it.next();
            if (next != null) {
                next.LIZ();
            }
        }
    }

    public final boolean LJJIJIL(int i) {
        C20902216k5 c20902216k5LJJIJIIJIL;
        if (!this.LJIILLIIL || i != 7 || (((c20902216k5LJJIJIIJIL = LJJIJIIJIL()) != null && c20902216k5LJJIJIIJIL.LJ()) || LJJIIJZLJL() != 0)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC20941316qO
    public final void LJIILJJIL(IBaseUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Iterator<IBaseUser> it = this.LJII.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            IBaseUser next = it.next();
            if (user.getSecUid().length() > 0 && Intrinsics.areEqual(next.getSecUid(), user.getSecUid())) {
                return;
            }
            if (user.getIdString().length() > 0 && Intrinsics.areEqual(next.getIdString(), user.getIdString())) {
                return;
            }
        }
        this.LJII.add(user);
        Iterator<InterfaceC20939616q7> it2 = this.LJIIJJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            InterfaceC20939616q7 next2 = it2.next();
            if (next2 != null) {
                next2.LIZ();
            }
        }
    }

    @Override // X.InterfaceC20941316qO
    public final void clear(boolean z) {
        int i;
        String strLIZIZ;
        LJJIJL(this, "CLEAR and callback");
        if (z) {
            i = 1;
        } else {
            i = 7;
        }
        ListUpdateType listUpdateType = ListUpdateType.CLEAR;
        C20882316gs c20882316gsLJJII = LJJII();
        if (c20882316gsLJJII == null || (strLIZIZ = c20882316gsLJJII.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        this.LJIJ = new C1920220zxZ(listUpdateType, "clear", i, strLIZIZ, null, 0L, 112);
        ((CopyOnWriteArrayList) this.LJFF).clear();
        ((CopyOnWriteArrayList) this.LJ).clear();
        this.LJIIIIZZ.clear();
        Iterator<InterfaceC20939616q7> it = this.LJIIJJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC20939616q7 next = it.next();
            if (i == 1) {
                next.LJIIIIZZ(i, this.LJ);
                next.LJII(i, 0);
            } else {
                next.LIZLLL(i, this.LJFF);
                next.LIZJ(i, this.LJ);
                next.LJ(i, this.LJIIIIZZ);
            }
        }
    }

    @Override // X.InterfaceC20941316qO
    public final void LJI(final Function1 function1) {
        C20310414Sl c20310414Sl;
        InterfaceC20981816wv interfaceC20981816wvLLZ;
        long id;
        Disposable disposableSubscribe;
        if (!this.LJIILLIIL && Intrinsics.areEqual("enter_room_backup", "enter_room_preload")) {
            c20310414Sl = new C20310414Sl(null, true, 5);
        } else {
            c20310414Sl = null;
        }
        this.LJIILIIL = c20310414Sl;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null && (interfaceC20981816wvLLZ = interfaceC20901816k1.LLZ()) != null) {
            long jLJJIIJZLJL = LJJIIJZLJL();
            long j = 4;
            boolean z = !this.LJIILLIIL;
            IRoom iRoomLJJIJ = LJJIJ();
            if (iRoomLJJIJ != null) {
                id = iRoomLJJIJ.getId();
            } else {
                id = 0;
            }
            Observable observableLJIJJ = interfaceC20981816wvLLZ.LJIJJ(jLJJIIJZLJL, j, 7, z, "enter_room_backup", id);
            if (observableLJIJJ != null) {
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Observable observableSubscribeOn = observableLJIJJ.subscribeOn(schedulerIo);
                if (observableSubscribeOn != null) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                    if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.16q8
                        public final /* synthetic */ String b = "enter_room_backup";
                        public final /* synthetic */ int d = 4;
                        public final /* synthetic */ int e = 7;

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) throws JSONException {
                            boolean z2;
                            AnchorLinkUserCenterV2 anchorLinkUserCenterV2 = this.a;
                            String str = this.b;
                            long j2 = jCurrentTimeMillis;
                            int i = this.d;
                            int i2 = this.e;
                            Function1 function12 = function1;
                            ExtraResponse<IAnchorLinkUserList, Extra> extraResponse = (ExtraResponse) obj;
                            Intrinsics.checkNotNull(extraResponse);
                            long jLIZ = C20867316eS.LIZ(j2);
                            if (function12 != null && ((Boolean) function12.invoke(extraResponse)).booleanValue()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            anchorLinkUserCenterV2.LJJIJLIJ(str, extraResponse, jLIZ, i, i2, z2);
                            return Unit.INSTANCE;
                        }
                    }, 1000), new AConsumerS130S0100000_43((Object) new AObjectS0S1101100_43(jCurrentTimeMillis, this, 5), 1001))) != null) {
                        this.LJIIJ.add(disposableSubscribe);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC20941316qO
    public final void LJIIJ(C20870816f1 user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Iterator<C20870816f1> it = this.LJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C20870816f1 next = it.next();
            if (user.LIZ.getSecUid() != null && Intrinsics.areEqual(next.LIZ.getSecUid(), user.LIZ.getSecUid())) {
                return;
            }
            if (user.LIZ.getIdString() != null && Intrinsics.areEqual(next.LIZ.getIdString(), user.LIZ.getIdString())) {
                return;
            }
        }
        this.LJI.add(user);
        StringBuilder sb = new StringBuilder("scene=");
        sb.append(LJJIIZ());
        sb.append(" addInvitee ");
        sb.append(user.LIZ());
        sb.append(' ');
        CopyOnWriteArrayList<C20870816f1> copyOnWriteArrayList = this.LJI;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
        Iterator<C20870816f1> it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().LIZ());
        }
        sb.append(arrayList);
        C21223317um.LIZLLL("ttlive_anchor_link_users_v2", sb.toString());
        Iterator<InterfaceC20939616q7> it3 = this.LJIIJJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            InterfaceC20939616q7 next2 = it3.next();
            int iLJJIIZ = LJJIIZ();
            CopyOnWriteArrayList<C20870816f1> copyOnWriteArrayList2 = this.LJI;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList2, 10));
            Iterator<C20870816f1> it4 = copyOnWriteArrayList2.iterator();
            while (it4.hasNext()) {
                arrayList2.add(it4.next().LIZ);
            }
            next2.LIZIZ(iLJJIIZ, arrayList2);
        }
    }

    @Override // X.InterfaceC20941316qO
    public final void LJIIJJI(String str) {
        Iterator<C20870816f1> it = this.LJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C20870816f1 next = it.next();
            if (Intrinsics.areEqual(next.LIZ.getSecUid(), str)) {
                this.LJI.remove(next);
                StringBuilder sb = new StringBuilder("scene=");
                sb.append(LJJIIZ());
                sb.append(" removeInvitee ");
                sb.append(next.LIZ());
                sb.append(' ');
                CopyOnWriteArrayList<C20870816f1> copyOnWriteArrayList = this.LJI;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
                Iterator<C20870816f1> it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next().LIZ());
                }
                sb.append(arrayList);
                C21223317um.LIZLLL("ttlive_anchor_link_users_v2", sb.toString());
            }
        }
        Iterator<InterfaceC20939616q7> it3 = this.LJIIJJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            InterfaceC20939616q7 next2 = it3.next();
            int iLJJIIZ = LJJIIZ();
            CopyOnWriteArrayList<C20870816f1> copyOnWriteArrayList2 = this.LJI;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList2, 10));
            Iterator<C20870816f1> it4 = copyOnWriteArrayList2.iterator();
            while (it4.hasNext()) {
                arrayList2.add(it4.next().LIZ);
            }
            next2.LIZIZ(iLJJIIZ, arrayList2);
        }
    }

    @Override // X.InterfaceC20941316qO
    public final void LJIILL(String str) {
        Iterator<C20870816f1> it = this.LJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C20870816f1 next = it.next();
            if (Intrinsics.areEqual(next.LIZ.getIdString(), str)) {
                this.LJI.remove(next);
                StringBuilder sb = new StringBuilder("scene=");
                sb.append(LJJIIZ());
                sb.append(" removeInvitee ");
                sb.append(next.LIZ());
                sb.append(' ');
                CopyOnWriteArrayList<C20870816f1> copyOnWriteArrayList = this.LJI;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
                Iterator<C20870816f1> it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next().LIZ());
                }
                sb.append(arrayList);
                C21223317um.LIZLLL("ttlive_anchor_link_users_v2", sb.toString());
            }
        }
        Iterator<InterfaceC20939616q7> it3 = this.LJIIJJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            InterfaceC20939616q7 next2 = it3.next();
            int iLJJIIZ = LJJIIZ();
            CopyOnWriteArrayList<C20870816f1> copyOnWriteArrayList2 = this.LJI;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList2, 10));
            Iterator<C20870816f1> it4 = copyOnWriteArrayList2.iterator();
            while (it4.hasNext()) {
                arrayList2.add(it4.next().LIZ);
            }
            next2.LIZIZ(iLJJIIZ, arrayList2);
        }
    }

    @Override // X.InterfaceC20941316qO
    public final void LJIILLIIL(IBaseUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Iterator<C20870816f1> it = this.LJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C20870816f1 next = it.next();
            if (Intrinsics.areEqual(user.getIdString(), next.LIZ.getIdString())) {
                this.LJI.remove(next);
                StringBuilder sb = new StringBuilder("scene=");
                sb.append(LJJIIZ());
                sb.append(" removeInvitee ");
                sb.append(user.getIdString());
                sb.append(' ');
                CopyOnWriteArrayList<C20870816f1> copyOnWriteArrayList = this.LJI;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
                Iterator<C20870816f1> it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next().LIZ());
                }
                sb.append(arrayList);
                C21223317um.LIZLLL("ttlive_anchor_link_users_v2", sb.toString());
            }
        }
        StringBuilder sb2 = new StringBuilder("scene=");
        sb2.append(LJJIIZ());
        sb2.append(" removeInvitee ");
        sb2.append(user.getIdString());
        sb2.append(' ');
        CopyOnWriteArrayList<C20870816f1> copyOnWriteArrayList2 = this.LJI;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList2, 10));
        Iterator<C20870816f1> it3 = copyOnWriteArrayList2.iterator();
        while (it3.hasNext()) {
            arrayList2.add(it3.next().LIZ());
        }
        sb2.append(arrayList2);
        C21223317um.LIZLLL("ttlive_anchor_link_users_v2", sb2.toString());
        Iterator<InterfaceC20939616q7> it4 = this.LJIIJJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            InterfaceC20939616q7 next2 = it4.next();
            int iLJJIIZ = LJJIIZ();
            CopyOnWriteArrayList<C20870816f1> copyOnWriteArrayList3 = this.LJI;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList3, 10));
            Iterator<C20870816f1> it5 = copyOnWriteArrayList3.iterator();
            while (it5.hasNext()) {
                arrayList3.add(it5.next().LIZ);
            }
            next2.LIZIZ(iLJJIIZ, arrayList3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    @Override // X.InterfaceC20944616qv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "reqSrc"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.16k1 r0 = r2.LIZJ
            if (r0 == 0) goto L1a
            X.16pu r0 = r0.LLILIL()
            r1 = 1
            if (r0 == 0) goto L1a
            boolean r0 = r0.S1()
            if (r0 != r1) goto L1a
        L16:
            r2.LIZLLL(r1, r3, r4)
            return
        L1a:
            r1 = 7
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2.LIZJ(int, java.lang.String):void");
    }

    public static void LJJIJL(AnchorLinkUserCenterV2 anchorLinkUserCenterV2, String str) {
        String strRelease;
        C20901216jv c20901216jvLLLLZ;
        Long lValueOf;
        String strLIZIZ;
        C20882316gs c20882316gsLLLLJ;
        C20903816kL c20903816kLN;
        anchorLinkUserCenterV2.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("");
        sb.append(" current:");
        InterfaceC20901816k1 interfaceC20901816k1 = anchorLinkUserCenterV2.LIZJ;
        if (interfaceC20901816k1 != null && (c20901216jvLLLLZ = interfaceC20901816k1.LLLLZ()) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("local_channel_id=");
            InterfaceC20901816k1 interfaceC20901816k12 = c20901216jvLLLLZ.LIZ;
            if (interfaceC20901816k12 != null && (c20903816kLN = interfaceC20901816k12.N()) != null) {
                lValueOf = Long.valueOf(c20903816kLN.LIZJ());
            } else {
                lValueOf = null;
            }
            sb2.append(lValueOf);
            sb2.append(",linkType=");
            InterfaceC20901816k1 interfaceC20901816k13 = c20901216jvLLLLZ.LIZ;
            if (interfaceC20901816k13 != null && (c20882316gsLLLLJ = interfaceC20901816k13.LLLLJ()) != null) {
                strLIZIZ = c20882316gsLLLLJ.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            sb2.append(strLIZIZ);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = null;
        }
        sb.append(strRelease);
        sb.append(' ');
        sb.append("");
        sb.append(" last:");
        sb.append(anchorLinkUserCenterV2.LJIJ);
        C21223317um.LJ("ttlive_anchor_link_users_v2", StringBuilderCache.release(sb), null);
    }

    @Override // X.InterfaceC20941316qO
    public final IAnchorLinkUser LLILLL(String str, boolean z) {
        String mainLinkMicId;
        String backupLinkMicId;
        IAnchorLinkUser iAnchorLinkUser;
        String mainLinkMicId2;
        Iterator it = ((CopyOnWriteArrayList) this.LJ).iterator();
        while (true) {
            String backupLinkMicId2 = null;
            if (it.hasNext()) {
                iAnchorLinkUser = (IAnchorLinkUser) it.next();
                if (Intrinsics.areEqual(str, iAnchorLinkUser.getInteractId())) {
                    return iAnchorLinkUser;
                }
                if (z && C267190ASk.LIZIZ(iAnchorLinkUser) != null && str != null && str.length() != 0) {
                    IAnchorLinkMicIdInfoBridge iAnchorLinkMicIdInfoBridgeLIZIZ = C267190ASk.LIZIZ(iAnchorLinkUser);
                    if (iAnchorLinkMicIdInfoBridgeLIZIZ != null) {
                        mainLinkMicId2 = iAnchorLinkMicIdInfoBridgeLIZIZ.getMainLinkMicId();
                    } else {
                        mainLinkMicId2 = null;
                    }
                    if (Intrinsics.areEqual(str, mainLinkMicId2)) {
                        break;
                    }
                    IAnchorLinkMicIdInfoBridge iAnchorLinkMicIdInfoBridgeLIZIZ2 = C267190ASk.LIZIZ(iAnchorLinkUser);
                    if (iAnchorLinkMicIdInfoBridgeLIZIZ2 != null) {
                        backupLinkMicId2 = iAnchorLinkMicIdInfoBridgeLIZIZ2.getBackupLinkMicId();
                    }
                    if (Intrinsics.areEqual(str, backupLinkMicId2)) {
                        break;
                    }
                }
            } else {
                Iterator it2 = ((CopyOnWriteArrayList) this.LJFF).iterator();
                while (it2.hasNext()) {
                    IAnchorLinkUser iAnchorLinkUser2 = (IAnchorLinkUser) it2.next();
                    if (Intrinsics.areEqual(str, iAnchorLinkUser2.getInteractId())) {
                        return iAnchorLinkUser2;
                    }
                    if (z && C267190ASk.LIZIZ(iAnchorLinkUser2) != null && str != null && str.length() != 0) {
                        IAnchorLinkMicIdInfoBridge iAnchorLinkMicIdInfoBridgeLIZIZ3 = C267190ASk.LIZIZ(iAnchorLinkUser2);
                        if (iAnchorLinkMicIdInfoBridgeLIZIZ3 != null) {
                            mainLinkMicId = iAnchorLinkMicIdInfoBridgeLIZIZ3.getMainLinkMicId();
                        } else {
                            mainLinkMicId = null;
                        }
                        if (!Intrinsics.areEqual(str, mainLinkMicId)) {
                            IAnchorLinkMicIdInfoBridge iAnchorLinkMicIdInfoBridgeLIZIZ4 = C267190ASk.LIZIZ(iAnchorLinkUser2);
                            if (iAnchorLinkMicIdInfoBridgeLIZIZ4 != null) {
                                backupLinkMicId = iAnchorLinkMicIdInfoBridgeLIZIZ4.getBackupLinkMicId();
                            } else {
                                backupLinkMicId = null;
                            }
                            if (Intrinsics.areEqual(str, backupLinkMicId)) {
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getLinkUserByInteractId from waitingList ");
                        sb.append(iAnchorLinkUser2.toSimpleString());
                        C21223317um.LIZJ(4, "ttlive_anchor_link_users_v2", StringBuilderCache.release(sb), null);
                        C20939316q4 c20939316q4LJJIJIIJI = LJJIJIIJI();
                        if (c20939316q4LJJIJIIJI != null) {
                            String linkUserInfo = iAnchorLinkUser2.toSimpleString();
                            Intrinsics.checkNotNullParameter(linkUserInfo, "linkUserInfo");
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            if (str == null) {
                                str = "null";
                            }
                            linkedHashMap.put("link_mic_id", str);
                            linkedHashMap.put("link_user", linkUserInfo);
                            c20939316q4LJJIJIIJI.LIZ(linkedHashMap);
                            c20939316q4LJJIJIIJI.LJFF(linkedHashMap);
                            c20939316q4LJJIJIIJI.LJJJJIZL("get_link_user_from_waiting_list_link_mic_id", linkedHashMap);
                        }
                        return iAnchorLinkUser2;
                    }
                }
                return null;
            }
        }
        return iAnchorLinkUser;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[LOOP:1: B:20:0x0043->B:70:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[LOOP:3: B:45:0x00ac->B:75:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
    @Override // X.InterfaceC20944616qv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livesdk.link.model.IAnchorLinkUser getGuestInfo(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            java.util.List<com.bytedance.android.livesdk.link.model.IAnchorLinkUser> r0 = r4.LJ
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            java.util.Iterator r2 = r0.iterator()
        L8:
            boolean r0 = r2.hasNext()
            r3 = 0
            if (r0 == 0) goto L3b
            java.lang.Object r1 = r2.next()
            com.bytedance.android.livesdk.link.model.IAnchorLinkUser r1 = (com.bytedance.android.livesdk.link.model.IAnchorLinkUser) r1
            if (r6 == 0) goto L28
            int r0 = r6.length()
            if (r0 <= 0) goto L28
            java.lang.String r0 = r1.getInteractId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L2a
            return r1
        L28:
            if (r1 == 0) goto L34
        L2a:
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r1.getUser()
            if (r0 == 0) goto L34
            java.lang.String r3 = r0.getIdString()
        L34:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            if (r0 == 0) goto L8
            return r1
        L3b:
            java.util.List<com.bytedance.android.livesdk.link.model.IAnchorLinkUser> r0 = r4.LJFF
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            java.util.Iterator r2 = r0.iterator()
        L43:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r1 = r2.next()
            com.bytedance.android.livesdk.link.model.IAnchorLinkUser r1 = (com.bytedance.android.livesdk.link.model.IAnchorLinkUser) r1
            if (r6 == 0) goto L62
            int r0 = r6.length()
            if (r0 <= 0) goto L62
            java.lang.String r0 = r1.getInteractId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L64
            return r1
        L62:
            if (r1 == 0) goto L75
        L64:
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r1.getUser()
            if (r0 == 0) goto L75
            java.lang.String r0 = r0.getIdString()
        L6e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L43
            return r1
        L75:
            r0 = r3
            goto L6e
        L77:
            android.util.LruCache<java.lang.String, com.bytedance.android.livesdk.link.model.IAnchorLinkUser> r0 = r4.LJIIIZ
            java.util.Map r1 = r0.snapshot()
            if (r1 == 0) goto La4
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = r1.size()
            r2.<init>(r0)
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r1 = r0.iterator()
        L90:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto La8
            java.lang.Object r0 = r1.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            r2.add(r0)
            goto L90
        La4:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        La8:
            java.util.Iterator r2 = r2.iterator()
        Lac:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Le0
            java.lang.Object r1 = r2.next()
            com.bytedance.android.livesdk.link.model.IAnchorLinkUser r1 = (com.bytedance.android.livesdk.link.model.IAnchorLinkUser) r1
            if (r6 == 0) goto Lcb
            int r0 = r6.length()
            if (r0 <= 0) goto Lcb
            java.lang.String r0 = r1.getInteractId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto Lcd
            return r1
        Lcb:
            if (r1 == 0) goto Lde
        Lcd:
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r1.getUser()
            if (r0 == 0) goto Lde
            java.lang.String r0 = r0.getIdString()
        Ld7:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto Lac
            return r1
        Lde:
            r0 = r3
            goto Ld7
        Le0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2.getGuestInfo(java.lang.String, java.lang.String):com.bytedance.android.livesdk.link.model.IAnchorLinkUser");
    }

    @Override // X.InterfaceC20941316qO
    public final void LIZLLL(int i, int i2, String reqSrc) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        LJIIZILJ(i, i2, 0L, reqSrc);
    }

    @Override // X.InterfaceC20941316qO
    public final void LJIJJ(Long l, String from, List list) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(from, "from");
        if (list == null) {
            return;
        }
        if (l != null && l.longValue() != 0) {
            if (!LJJIFFI(l, list, null, from)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("intercept refresh with version=");
                sb.append(l);
                sb.append(" from=");
                sb.append(from);
                sb.append(' ');
                sb.append(this.LJIJ);
                C21223317um.LJ("ttlive_anchor_link_users_v2", StringBuilderCache.release(sb), null);
                return;
            }
            ListUpdateType listUpdateType = ListUpdateType.REFRESH_WITH_VERSION;
            C20882316gs c20882316gsLJJII = LJJII();
            if (c20882316gsLJJII == null || (strLIZIZ = c20882316gsLJJII.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            this.LJIJ = new C1920220zxZ(listUpdateType, from, 7, strLIZIZ, null, l.longValue(), 80);
            LJJIZ(list, 7, from, null);
            return;
        }
        LJJIZ(list, 7, from, null);
    }

    public AnchorLinkUserCenterV2(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1641590siA interfaceC1641590siA) {
        boolean zQv;
        String strLIZIZ;
        C17G4 roomContext;
        this.LIZ = interfaceC20896516jA;
        this.LIZIZ = interfaceC1487320ohL;
        this.LIZJ = interfaceC20901816k1;
        this.LIZLLL = interfaceC1641590siA;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            zQv = roomContext.Qv();
        } else {
            zQv = false;
        }
        this.LJIILLIIL = zQv;
        this.LJIIZILJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{7, 1, 2});
        ListUpdateType listUpdateType = ListUpdateType.NONE;
        C20882316gs c20882316gsLJJII = LJJII();
        this.LJIJ = new C1920220zxZ(listUpdateType, null, 0, (c20882316gsLJJII == null || (strLIZIZ = c20882316gsLJJII.LIZIZ()) == null) ? "" : strLIZIZ, null, 0L, 118);
    }

    @Override // X.InterfaceC20941316qO
    public final void LJIIZILJ(int i, int i2, long j, String reqSrc) {
        C20310414Sl c20310414Sl;
        InterfaceC20981816wv interfaceC20981816wvLLZ;
        Disposable disposableSubscribe;
        long jLJJIIJZLJL = j;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        long id = 0;
        if (jLJJIIJZLJL == 0) {
            jLJJIIJZLJL = LJJIIJZLJL();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryLinkList channelId:");
        sb.append(jLJJIIJZLJL);
        sb.append(" status:");
        sb.append(i2);
        sb.append(" reqSrc:");
        sb.append(reqSrc);
        sb.append(" scene=");
        sb.append(i);
        C21223317um.LJ("ttlive_anchor_link_users_v2", StringBuilderCache.release(sb), null);
        if (jLJJIIJZLJL == 0) {
            return;
        }
        if (!this.LJIILLIIL && Intrinsics.areEqual(reqSrc, "enter_room_preload")) {
            c20310414Sl = new C20310414Sl(null, true, 5);
        } else {
            c20310414Sl = null;
        }
        this.LJIILIIL = c20310414Sl;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null && (interfaceC20981816wvLLZ = interfaceC20901816k1.LLZ()) != null) {
            long j2 = i2;
            boolean z = !this.LJIILLIIL;
            IRoom iRoomLJJIJ = LJJIJ();
            if (iRoomLJJIJ != null) {
                id = iRoomLJJIJ.getId();
            }
            Observable observableLJIJJ = interfaceC20981816wvLLZ.LJIJJ(jLJJIIJZLJL, j2, i, z, reqSrc, id);
            if (observableLJIJJ != null) {
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Observable observableSubscribeOn = observableLJIJJ.subscribeOn(schedulerIo);
                if (observableSubscribeOn != null) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                    if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS0S1102100_43(i2, i, jCurrentTimeMillis, this, reqSrc, 0), 1002), new AConsumerS130S0100000_43((Object) new AObjectS0S1102100_43(i, i2, jCurrentTimeMillis, this, reqSrc, 1), 1003))) != null) {
                        this.LJIIJ.add(disposableSubscribe);
                    }
                }
            }
        }
    }

    public final boolean LJJIFFI(Long l, List<? extends IAnchorLinkUser> list, ILinkerMessage iLinkerMessage, String str) {
        Integer numValueOf;
        boolean z;
        if (this.LJIILLIIL && l != null && l.longValue() != 0 && this.LJIJ.LIZ.isVersionMsgV2() && this.LJIJ.LJFF > l.longValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJIJ.LIZ);
            sb.append('_');
            sb.append(((CopyOnWriteArrayList) this.LJ).size());
            sb.append("->");
            sb.append(str);
            sb.append('_');
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            String listSizeInfo = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LJIJ.LJFF);
            sb2.append("->");
            sb2.append(l);
            String versionInfo = StringBuilderCache.release(sb2);
            if (list != null && list.size() == ((CopyOnWriteArrayList) this.LJ).size()) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = !z;
            C20902716kA c20902716kALJJIIJ = LJJIIJ();
            if (c20902716kALJJIIJ != null) {
                String localOnlineListInfo = C0AYM.LIZJ(this.LJ);
                String refreshInfo = this.LJIJ.toString();
                Intrinsics.checkNotNullParameter(versionInfo, "versionInfo");
                Intrinsics.checkNotNullParameter(listSizeInfo, "listSizeInfo");
                Intrinsics.checkNotNullParameter(localOnlineListInfo, "localOnlineListInfo");
                Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("version_info", versionInfo);
                linkedHashMap.put("list_size_info", listSizeInfo);
                linkedHashMap.put("error_msg", listSizeInfo);
                linkedHashMap.put("intercept_msg", Boolean.valueOf(z2));
                linkedHashMap.put("local_onlineList", localOnlineListInfo);
                linkedHashMap.put("refresh_info", refreshInfo);
                if (iLinkerMessage != null) {
                    linkedHashMap.put("msg_id", String.valueOf(iLinkerMessage.getMessageId()));
                    linkedHashMap.put("msg_scene", Long.valueOf(iLinkerMessage.getScene()));
                    linkedHashMap.put("msg_type", Long.valueOf(iLinkerMessage.getType()));
                }
                c20902716kALJJIIJ.LIZJ("anchor_link_list_version_rollback", linkedHashMap);
            }
            C20902916kC c20902916kCLJJIII = LJJIII();
            if (c20902916kCLJJIII != null && c20902916kCLJJIII.LIZJ() && c20902916kCLJJIII.LIZIZ().getCheckListVersion() && z2) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("not consume old version list ");
                sb3.append(listSizeInfo);
                C21223317um.LIZJ(4, "ttlive_anchor_link_users_v2", StringBuilderCache.release(sb3), null);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIZ(List<? extends IAnchorLinkUser> list, int i, String source, ILinkerMessage iLinkerMessage) {
        String idString;
        String idString2;
        String idString3;
        String idString4;
        ArrayList arrayList = new ArrayList(this.LJ);
        ((CopyOnWriteArrayList) this.LJ).clear();
        if (list != null) {
            ((CopyOnWriteArrayList) this.LJ).addAll(list);
        }
        Iterator it = ((ArrayList) C0AYO.LIZ(arrayList, this.LJ)).iterator();
        while (it.hasNext()) {
            IPkLinkUserInfo iPkLinkUserInfo = (IPkLinkUserInfo) it.next();
            IBaseUser user = iPkLinkUserInfo.getUser();
            if (user != null && (idString3 = user.getIdString()) != null && idString3.length() != 0) {
                LruCache<String, IAnchorLinkUser> lruCache = this.LJIIIZ;
                IBaseUser user2 = iPkLinkUserInfo.getUser();
                if (user2 == null || (idString4 = user2.getIdString()) == null) {
                    idString4 = "";
                }
                lruCache.put(idString4, iPkLinkUserInfo);
            }
        }
        Iterator<InterfaceC20939616q7> it2 = this.LJIIJJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            InterfaceC20939616q7 next = it2.next();
            if (i == 1) {
                next.LJIIIIZZ(i, this.LJ);
            } else {
                next.LIZJ(i, this.LJ);
            }
        }
        List<IAnchorLinkUser> list2 = this.LJFF;
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = ((CopyOnWriteArrayList) list2).iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            IPkLinkUserInfo iPkLinkUserInfo2 = (IPkLinkUserInfo) next2;
            if (list != null) {
                Iterator<T> it4 = list.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        Object next3 = it4.next();
                        IBaseUser user3 = ((IPkLinkUserInfo) next3).getUser();
                        if (user3 != null) {
                            idString = user3.getIdString();
                        } else {
                            idString = null;
                        }
                        IBaseUser user4 = iPkLinkUserInfo2.getUser();
                        if (user4 != null) {
                            idString2 = user4.getIdString();
                        } else {
                            idString2 = null;
                        }
                        if (Intrinsics.areEqual(idString, idString2)) {
                            if (next3 != null) {
                                arrayList2.add(next2);
                            }
                        }
                    }
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            ((CopyOnWriteArrayList) this.LJFF).removeAll(arrayList2);
            Iterator<InterfaceC20939616q7> it5 = this.LJIIJJI.iterator();
            while (it5.hasNext()) {
                InterfaceC20939616q7 next4 = it5.next();
                int iLJJIIZ = LJJIIZ();
                List<IAnchorLinkUser> list3 = this.LJFF;
                ((CopyOnWriteArrayList) list3).size();
                next4.LIZLLL(iLJJIIZ, list3);
            }
            new StringBuilder();
            C21223317um.LJ("ttlive_anchor_link_users_v2", O.C(source, " ALREADY linkedUserInWaitingList: ", C0AYM.LIZJ(arrayList2)), null);
        }
        this.LJIIIIZZ.clear();
        this.LJIIIIZZ.addAll(this.LJ);
        this.LJIIIIZZ.addAll(this.LJFF);
        C21223317um.LJ("ttlive_anchor_link_users_v2", O.C("updateList ", source, " waiting: ", C0AYM.LIZJ(this.LJFF), " online:", C0AYM.LIZJ(this.LJ)), null);
        C20939316q4 c20939316q4LJJIJIIJI = LJJIJIIJI();
        if (c20939316q4LJJIJIIJI != null) {
            List<IAnchorLinkUser> list4 = this.LJ;
            Intrinsics.checkNotNullParameter(source, "source");
            if (c20939316q4LJJIJIIJI.LJIIJ() && list4 != null && !((CopyOnWriteArrayList) list4).isEmpty() && C0AYM.LIZIZ(list4) == null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("source", source);
                linkedHashMap.put("online_list", C0AYM.LIZJ(list4));
                if (iLinkerMessage != null) {
                    linkedHashMap.put("msg_id", String.valueOf(iLinkerMessage.getMessageId()));
                    linkedHashMap.put("msg_linker_id", Long.valueOf(iLinkerMessage.getLinkerId()));
                }
                c20939316q4LJJIJIIJI.LJJJJIZL("miss_multi_anchor_organizer", linkedHashMap);
            }
        }
        Iterator<InterfaceC20939616q7> it6 = this.LJIIJJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it6, "iterator(...)");
        while (it6.hasNext()) {
            it6.next().LJ(i, this.LJIIIIZZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0619  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.bytedance.android.livesdk.link.model.ILinkerMessage, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ(java.lang.String r41, com.bytedance.android.live.network.response.ExtraResponse<com.bytedance.android.livesdk.link.model.IAnchorLinkUserList, com.bytedance.android.live.base.model.Extra> r42, long r43, int r45, int r46, boolean r47) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2.LJJIJLIJ(java.lang.String, com.bytedance.android.live.network.response.ExtraResponse, long, int, int, boolean):void");
    }
}
