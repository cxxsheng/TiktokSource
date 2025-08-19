package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver;

import X.C07VH;
import X.C0Q6E;
import X.C1486650ogG;
import X.C1486800ogV;
import X.C1635670sYc;
import X.C1641370sho;
import X.C1641900sif;
import X.C1641980sin;
import X.C1642720sjz;
import X.C1643180skj;
import X.C1643510slG;
import X.C1647210srE;
import X.C1647220srF;
import X.C1647250srI;
import X.C1647260srJ;
import X.C1647330srQ;
import X.C1649330sue;
import X.C175I;
import X.C17AI;
import X.C17HY;
import X.C210137174y;
import X.C21223317um;
import X.C21248617yr;
import X.C2481609hD;
import X.C264760AJb;
import X.C266510APu;
import X.C304640Bq7;
import X.C658270Pl8;
import X.C971360bH9;
import X.InterfaceC1486810ogW;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import X.InterfaceC1644660sn7;
import X.InterfaceC1647280srL;
import X.InterfaceC1647360srT;
import X.InterfaceC1647390srW;
import X.InterfaceC20905216kZ;
import X.InterfaceC20938116ps;
import X.InterfaceC21248217yn;
import Y.AComparatorS59S0000000_5;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS169S0100000_32;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.gift.model.AudienceReceiverListResponse;
import com.bytedance.android.livesdk.gift.model.GiftAudienceReceiverItem;
import com.bytedance.android.livesdk.gift.model.NewGroupMemberInfo;
import com.bytedance.android.livesdk.gift.model.NewGroupUsersResponse;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateFanTicket;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class GiftReceiverRepoService implements C07VH {
    public final GiftScope a;
    public final DataCenter b;
    public final InterfaceC1642330sjM c;
    public final InterfaceC1641580si9 d;
    public final ILinkService e;
    public final InterfaceC20905216kZ f;
    public final GroupLiveReceiverService g;
    public final CompositeDisposable h;
    public final Map<Integer, C1647250srI> i;
    public final Lazy j;
    public final Lazy k;
    public final AObjectS169S0100000_32 l;

    /* renamed from: m, reason: collision with root package name */
    public final C1647330srQ f6487m;
    public final List<InterfaceC1647360srT> n;
    public boolean o;

    public final boolean LJIILJJIL() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    public final IBaseUser LJFF() {
        IBaseUser owner = this.c.k6().getOwner();
        if (owner == null) {
            return (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
        }
        return owner;
    }

    public final C266510APu LJIIJJI() {
        C1647250srI c1647250srI = (C1647250srI) ((LinkedHashMap) this.i).get(4);
        if (c1647250srI != null) {
            return c1647250srI.LIZIZ;
        }
        return null;
    }

    public final JSONObject LJIILIIL() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("guest_list", new C1647220srF(this.a, this.b).LIZ());
        return jSONObject;
    }

    public final void LJIJJ() {
        C175I multiAnchorService = this.e.getMultiAnchorService();
        multiAnchorService.LJIJ(this.f6487m);
        multiAnchorService.LJIILLIIL(this.f6487m);
    }

    @Override // X.C07VH
    public final void onStop() {
        this.h.clear();
        this.e.getPkService().LJIIL(this.l);
        this.e.getMultiAnchorService().LJIJ(this.f6487m);
    }

    public final void LIZ() throws JSONException {
        JSONObject jSONObjectLJIILIIL = LJIILIIL();
        C1642720sjz c1642720sjzLIZLLL = C1641900sif.LIZLLL();
        if (c1642720sjzLIZLLL != null) {
            c1642720sjzLIZLLL.LIZ(new UpdateFanTicket(jSONObjectLJIILIIL));
        }
        if (((Boolean) C0Q6E.LIZIZ.getValue(null, C0Q6E.LIZ[0])).booleanValue() && !C1647210srE.LIZLLL(this.c.k6())) {
            C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
            jSONObjectLJIILIIL.put("event_name", "event_broadcast_guest_list_update");
            c17ai.sendEventToAllJsBridges("H5_webcastNotification", jSONObjectLJIILIIL);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIL() {
        if (LIZLLL(8)) {
            return false;
        }
        if (LIZLLL(2) && !LIZLLL(4)) {
            return false;
        }
        if (C1641370sho.LJ() && ((Number) C1649330sue.LJJIFFI.getValue(null, C1649330sue.LIZ[24])).longValue() != 1) {
            return false;
        }
        return ((Boolean) C1643510slG.LJ.getValue(null, C1643510slG.LIZ[3])).booleanValue();
    }

    public final void LJJIJIIJI() {
        if (LJIILJJIL()) {
            if (LJIILJJIL() && this.o) {
                if (((Boolean) this.k.getValue()).booleanValue()) {
                    Single.create(new SingleOnSubscribe() { // from class: X.0srM
                        @Override // io.reactivex.SingleOnSubscribe
                        public final void subscribe(SingleEmitter<Object> singleEmitter) throws JSONException {
                            this.LIZ.LIZ();
                        }
                    }).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
                } else {
                    LIZ();
                }
            }
        } else {
            LIZ();
        }
        Iterator it = ((ArrayList) this.n).iterator();
        while (it.hasNext()) {
            ((InterfaceC1647360srT) it.next()).LIZ();
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1641580si9 interfaceC1641580si9 = this.d;
        C2481609hD.LIZIZ.getClass();
        RxUtilKt.LIZIZ(interfaceC1641580si9.i91(C2481609hD.LJJJJI, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 338), 198)), this.h);
        if (LJIILJJIL()) {
            RxUtilKt.LIZIZ(GiftUtilsKt.LIZ("select_guest_list_page_life_cycle", new ALambdaS916S0100000_32(this, 339)), this.h);
        }
        C971360bH9 c971360bH9 = C1647220srF.LIZJ;
        c971360bH9.getClass();
        C1647220srF.LJFF.clear();
        C1647220srF.LJ = C1647220srF.LIZLLL.getValue(c971360bH9, C971360bH9.LIZ[0]).booleanValue();
    }

    public final List<C1647260srJ> LJIILLIIL() {
        boolean z;
        C1647250srI c1647250srILJII = LJII();
        List<NewGroupMemberInfo> list = c1647250srILJII.LIZJ;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            List<IBaseUser> list2 = c1647250srILJII.LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1647260srJ((IBaseUser) it.next(), null));
            }
            return arrayList;
        }
        List<NewGroupMemberInfo> list3 = c1647250srILJII.LIZJ;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list3) {
            if (((NewGroupMemberInfo) obj).getUser() != null) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            NewGroupMemberInfo newGroupMemberInfo = (NewGroupMemberInfo) it2.next();
            IBaseUser user = newGroupMemberInfo.getUser();
            if (user == null) {
                user = (IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class));
            }
            arrayList3.add(new C1647260srJ(user, newGroupMemberInfo));
        }
        return arrayList3;
    }

    public final void LJIJI() {
        if (this.c.k6() != null && C1647210srE.LIZLLL(this.c.k6())) {
            C17HY c17hy = C17HY.LIZ;
            C1643180skj c1643180skj = new C1643180skj();
            c17hy.getClass();
            C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
            c1635670sYc.LIZ("room_id", Long.valueOf(this.c.k6().getId()).toString());
            Integer num = 1;
            c1635670sYc.LIZ(Scene.SCENE_SERVICE, num.toString());
            this.h.add(((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/anchor/group_live/query_group_member_infos/", TypesJVMKt.getJavaType(Reflection.typeOf(NewGroupUsersResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 334), 198), new AConsumerS119S0100000_32((Function1) AFLambdaS369S0000000_15.get$arr$(130), 198)));
        }
    }

    public final void LJJIIJZLJL() {
        IRoom room = this.c.k6();
        IRoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
        if ((roomAuthStatus != null && !roomAuthStatus.isEnableGift()) || room.isMediaRoom() || !LJIL()) {
            return;
        }
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(room.getId()).toString());
        c1635670sYc.LIZ("anchor_id", LJFF().getIdString());
        c1635670sYc.LIZ("fetch_from", "gift_panel");
        RxUtilKt.LIZIZ(((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/audience_gift/receiver_list/", TypesJVMKt.getJavaType(Reflection.typeOf(AudienceReceiverListResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 336), 198), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(128), 198)), this.h);
    }

    public final void LJJIIZ() {
        IRoom room = this.c.k6();
        IRoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
        if ((roomAuthStatus != null && !roomAuthStatus.isEnableGift()) || room.isMediaRoom()) {
            return;
        }
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(room.getId()).toString());
        Integer num = 4;
        c1635670sYc.LIZ("source", num.toString());
        RxUtilKt.LIZIZ(((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/gift/group_show_users/", TypesJVMKt.getJavaType(Reflection.typeOf(C264760AJb.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 337), 198), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(140), 198)), this.h);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a9, code lost:
    
        r4.add(0, r10.LIZJ());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1647250srI LJII() {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService.LJII():X.0srI");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, java.util.ArrayList] */
    public final void LJIJ() {
        Observable<Boolean> observableLJIILIIL;
        Disposable disposableSubscribe;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this.b.get("data_online_changed_list", (String) new ArrayList());
        Integer num = (Integer) this.b.get("data_link_state", (String) 0);
        InterfaceC1644660sn7 interfaceC1644660sn7DO0 = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0();
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        interfaceC1644660sn7DO0.LIZ();
        if (interfaceC1644660sn7DO0.LIZIZ(iIntValue, 4)) {
            InterfaceC20905216kZ interfaceC20905216kZ = this.f;
            T element = objectRef.element;
            Intrinsics.checkNotNullExpressionValue(element, "element");
            ?? arrayList = new ArrayList();
            for (Object obj : (Iterable) element) {
                if (!interfaceC20905216kZ.sd0(((ILinkPlayerInfoBridge) obj).getInteractId())) {
                    arrayList.add(obj);
                }
            }
            objectRef.element = arrayList;
        }
        T element2 = objectRef.element;
        Intrinsics.checkNotNullExpressionValue(element2, "element");
        LJJIJLIJ(1, LIZJ((List) element2));
        T element3 = objectRef.element;
        Intrinsics.checkNotNullExpressionValue(element3, "element");
        LJJIJLIJ(5, LJIILL((List) element3));
        LJJIJLIJ(3, LIZIZ(this.e.getMultiAnchorService().LJII()));
        LJJIJLIJ(2, LJJIIZI(this.e.getPkService().V2()));
        final AObjectS169S0100000_32 aObjectS169S0100000_32 = new AObjectS169S0100000_32(this, 27);
        this.b.observe("data_online_changed_list", aObjectS169S0100000_32, true);
        this.b.observe("data_link_state", aObjectS169S0100000_32, true);
        this.h.add(new Disposable() { // from class: X.0srK
            public boolean a;

            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                return this.a;
            }

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() {
                this.b.b.removeObserver("data_online_changed_list", aObjectS169S0100000_32);
                this.b.b.removeObserver("data_link_state", aObjectS169S0100000_32);
                this.a = true;
            }
        });
        LJIJJ();
        InterfaceC1647280srL pkService = this.e.getPkService();
        pkService.LJIIL(this.l);
        pkService.LJIILJJIL(this.l);
        if (LJIL()) {
            RxUtilKt.LIZIZ(this.d.X40().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 333), 198)), this.h);
        }
        C210137174y c210137174yNj = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj();
        if (c210137174yNj != null && (observableLJIILIIL = c210137174yNj.LJIILIIL()) != null && (disposableSubscribe = observableLJIILIIL.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 335), 198))) != null) {
            this.h.add(disposableSubscribe);
        }
        LJIJI();
    }

    public final boolean LIZLLL(int i) {
        return !LJIIIZ(i).LIZ.isEmpty();
    }

    public final C1647250srI LJIIIIZZ(int i) {
        Boolean boolValueOf = Boolean.valueOf(LJIIJ(i));
        if (boolValueOf.booleanValue()) {
            boolValueOf.booleanValue();
            C1647250srI c1647250srI = (C1647250srI) ((LinkedHashMap) this.i).get(Integer.valueOf(i));
            if (c1647250srI == null) {
                return new C1647250srI(new ArrayList(), null, null);
            }
            return c1647250srI;
        }
        return new C1647250srI(new ArrayList(), null, null);
    }

    public final boolean LJJ(String receiverUserId) {
        Intrinsics.checkNotNullParameter(receiverUserId, "receiverUserId");
        List list = (List) this.b.get("data_guest_link_changed_list", (String) null);
        String idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
        if (list != null && list.contains(receiverUserId) && list.contains(idString)) {
            return true;
        }
        return false;
    }

    public final boolean LJJII(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        List<IBaseUser> list = LJII().LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((IBaseUserBase) it.next()).getIdString());
        }
        return arrayList.contains(userId);
    }

    public final void LJJIJL(List<NewGroupMemberInfo> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<NewGroupMemberInfo> it = list.iterator();
        while (it.hasNext()) {
            IBaseUser user = it.next().getUser();
            if (user != null) {
                arrayList.add(user);
            }
        }
        this.i.put(7, new C1647250srI(arrayList, null, list));
        LJJIJIIJI();
    }

    public final boolean LJIIJ(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        if (i != 6) {
                            if (i == 7) {
                                return true;
                            }
                            return false;
                        }
                        return LJIL();
                    }
                    Boolean bool = (Boolean) this.b.get("data_support_send_gift_to_official_channel_host", (String) Boolean.TRUE);
                    if (bool == null) {
                        return true;
                    }
                    return bool.booleanValue();
                }
                return this.e.getMultiAnchorService().LJIIIZ();
            }
            return this.e.getPkService().LJIIIZ();
        }
        return GiftManagerKt.LJI;
    }

    public final List<IBaseUser> LJIILL(List<? extends ILinkPlayerInfoBridge> list) {
        Boolean boolValueOf;
        IBaseUser user;
        String idString;
        ArrayList arrayList = new ArrayList();
        for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : list) {
            arrayList.add(LJFF());
            IBaseUser user2 = iLinkPlayerInfoBridge.getUser();
            if (user2 != null && (idString = user2.getIdString()) != null) {
                boolValueOf = Boolean.valueOf(((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).isMicRoomHost(idString));
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (user = iLinkPlayerInfoBridge.getUser()) != null) {
                arrayList.add(user);
            }
        }
        if (list.size() <= 1) {
            C21223317um.LIZLLL("GiftReceiverRepo", "no one on LinkAudience, return empty list");
            return new ArrayList();
        }
        return arrayList;
    }

    public final ReceiverType LJJIIJ(IBaseUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (!LIZLLL(8) && !C1647210srE.LIZLLL(this.c.k6())) {
            if (GiftUtilsKt.LJIJJLI()) {
                return ReceiverType.Anchor;
            }
            if (C1641980sin.LJIIJJI(user)) {
                return ReceiverType.Anchor;
            }
            if (LJJI(4, user)) {
                return ReceiverType.OtherAnchor;
            }
            if (LJJI(2, user)) {
                return ReceiverType.Guest;
            }
            if (LJJI(1024, user)) {
                return ReceiverType.Audience;
            }
            return ReceiverType.Audience;
        }
        if (Intrinsics.areEqual(user.getIdString(), LJFF().getIdString())) {
            return ReceiverType.Anchor;
        }
        return ReceiverType.GroupLive;
    }

    public final List<IBaseUser> LJJIIZI(IBaseUser iBaseUser) {
        if (iBaseUser == null) {
            C21223317um.LIZLLL("GiftReceiverRepo", "PkList is null");
            return new ArrayList();
        }
        IBaseUser owner = this.c.k6().getOwner();
        if (owner == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(owner);
        arrayList.add(iBaseUser);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PkList size = ");
        sb.append(arrayList.size());
        C21223317um.LIZLLL("GiftReceiverRepo", StringBuilderCache.release(sb));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService] */
    public final void LJJIJIL(List<GiftAudienceReceiverItem> list) {
        ?? EmptyList;
        String idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IBaseUser iBaseUser = ((GiftAudienceReceiverItem) it.next()).b;
                if (iBaseUser != null) {
                    arrayList.add(iBaseUser);
                }
            }
            EmptyList = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (!((IBaseUserBase) next).getIdString().equals(idString)) {
                    EmptyList.add(next);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LJJIJLIJ(6, EmptyList);
    }

    public final List<IBaseUser> LIZJ(List<? extends ILinkPlayerInfoBridge> list) {
        IBaseUser user;
        IBaseUser user2;
        IBaseUser user3;
        InterfaceC1644660sn7 interfaceC1644660sn7DO0 = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0();
        DataCenter dataCenter = this.b;
        interfaceC1644660sn7DO0.LJI();
        Integer num = (Integer) dataCenter.get("data_link_state", (String) 0);
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        interfaceC1644660sn7DO0.LJII();
        boolean zLIZIZ = interfaceC1644660sn7DO0.LIZIZ(iIntValue, 2);
        ArrayList arrayList = new ArrayList();
        if (zLIZIZ) {
            if (list.size() <= 1) {
                C21223317um.LIZLLL("GiftReceiverRepo", "no one on LinkAudience, return empty list");
                return new ArrayList();
            }
            List<ILinkPlayerInfoBridge> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS59S0000000_5(8));
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) listSortedWith.get(listSortedWith.size() - 1);
            if (!C304640Bq7.LIZ(iLinkPlayerInfoBridge) && (user3 = iLinkPlayerInfoBridge.getUser()) != null) {
                arrayList.add(user3);
            }
            for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 : listSortedWith) {
                if (!C304640Bq7.LIZ(iLinkPlayerInfoBridge2) && (user2 = iLinkPlayerInfoBridge2.getUser()) != null) {
                    arrayList.add(user2);
                }
            }
            arrayList.remove(arrayList.size() - 1);
        } else {
            for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge3 : CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS59S0000000_5(7))) {
                if (!C304640Bq7.LIZ(iLinkPlayerInfoBridge3) && (user = iLinkPlayerInfoBridge3.getUser()) != null) {
                    arrayList.add(user);
                }
            }
        }
        List<IBaseUser> listLJIILL = LJIILL(list);
        C21223317um.LIZLLL("GiftReceiverRepo", "linkMicList size = " + list.size() + ", micHostList size = " + ((ArrayList) listLJIILL).size());
        return CollectionsKt___CollectionsKt.minus((Iterable) arrayList, (Iterable) listLJIILL);
    }

    public final C1647250srI LJIIIZ(int i) {
        if (i != 2) {
            if (i != 4) {
                if (i != 8) {
                    if (i != 1024) {
                        return new C1647250srI(new ArrayList(), null, null);
                    }
                    List<IBaseUser> list = LJIIIIZZ(6).LIZ;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (hashSet.add(((IBaseUserBase) obj).getIdString())) {
                            arrayList.add(obj);
                        }
                    }
                    return new C1647250srI(arrayList, null, null);
                }
                return new C1647250srI(LJIIIIZZ(7).LIZ, null, LJIIIIZZ(7).LIZJ);
            }
            List listPlus = CollectionsKt___CollectionsKt.plus((Collection) LJIIIIZZ(2).LIZ, (Iterable) LJIIIIZZ(3).LIZ);
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listPlus) {
                if (hashSet2.add(((IBaseUserBase) obj2).getIdString())) {
                    arrayList2.add(obj2);
                }
            }
            return new C1647250srI(arrayList2, null, null);
        }
        List listPlus2 = CollectionsKt___CollectionsKt.plus((Collection) LJIIIIZZ(1).LIZ, (Iterable) LJIIIIZZ(5).LIZ);
        HashSet hashSet3 = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listPlus2) {
            if (hashSet3.add(((IBaseUserBase) obj3).getIdString())) {
                arrayList3.add(obj3);
            }
        }
        return new C1647250srI(arrayList3, null, null);
    }

    public static List LIZIZ(List list) {
        Object objLIZLLL;
        String interactId;
        Object objLIZLLL2;
        if (list == null) {
            C21223317um.LIZLLL("GiftReceiverRepo", "anchorList is null");
            return new ArrayList();
        }
        List<String> listLIZIZ = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getRevenueLinkDataHolder().LIZIZ();
        ArrayList arrayList = new ArrayList();
        Integer numValueOf = null;
        if (listLIZIZ != null) {
            for (String str : listLIZIZ) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    FlexModel flexModel = (IAnchorLinkUserBridge) it.next();
                    Intrinsics.checkNotNullParameter(flexModel, "<this>");
                    if (flexModel instanceof InterfaceC21248217yn) {
                        Object flexInstance = ((InterfaceC21248217yn) flexModel).getFlexInstance();
                        Intrinsics.checkNotNull(flexInstance, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.FlexModel<T of com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoServiceKt.<get-flexInstance>>");
                        flexModel = (FlexModel) flexInstance;
                    }
                    IAnchorLinkUser iAnchorLinkUser = (IAnchorLinkUser) flexModel.castToOrNull(IAnchorLinkUser.class);
                    if (iAnchorLinkUser != null) {
                        interactId = iAnchorLinkUser.getInteractId();
                    } else {
                        interactId = null;
                    }
                    if (Intrinsics.areEqual(str, interactId)) {
                        if (iAnchorLinkUser == null || (objLIZLLL2 = iAnchorLinkUser.getUser()) == null) {
                            objLIZLLL2 = C21248617yr.LIZLLL(IBaseUser.class);
                        }
                        arrayList.add(objLIZLLL2);
                    }
                }
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            FlexModel flexModel2 = (IAnchorLinkUserBridge) it2.next();
            Intrinsics.checkNotNullParameter(flexModel2, "<this>");
            if (flexModel2 instanceof InterfaceC21248217yn) {
                Object flexInstance2 = ((InterfaceC21248217yn) flexModel2).getFlexInstance();
                Intrinsics.checkNotNull(flexInstance2, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.FlexModel<T of com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoServiceKt.<get-flexInstance>>");
                flexModel2 = (FlexModel) flexInstance2;
            }
            IPkLinkUserInfo iPkLinkUserInfo = (IPkLinkUserInfo) flexModel2.castToOrNull(IAnchorLinkUser.class);
            if (iPkLinkUserInfo == null || (objLIZLLL = iPkLinkUserInfo.getUser()) == null) {
                objLIZLLL = C21248617yr.LIZLLL(IBaseUser.class);
            }
            if (!arrayList.contains(objLIZLLL)) {
                arrayList.add(objLIZLLL);
            }
        }
        if (arrayList.size() == 4) {
            Object obj = arrayList.get(2);
            arrayList.set(2, arrayList.get(3));
            arrayList.set(3, obj);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchorList size = ");
        sb.append(list.size());
        sb.append(", regionList size = ");
        if (listLIZIZ != null) {
            numValueOf = Integer.valueOf(listLIZIZ.size());
        }
        sb.append(numValueOf);
        sb.append(", userInfoList size = ");
        sb.append(arrayList.size());
        C21223317um.LIZLLL("GiftReceiverRepo", StringBuilderCache.release(sb));
        return arrayList;
    }

    public final List<C1647260srJ> LJIIZILJ(IBaseUser currentReceiver) {
        boolean z;
        String idString;
        Intrinsics.checkNotNullParameter(currentReceiver, "currentReceiver");
        C1647250srI c1647250srILJII = LJII();
        if (!GiftReceiverSwitchHelper.LIZ()) {
            return LJIILLIIL();
        }
        List<NewGroupMemberInfo> list = c1647250srILJII.LIZJ;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) c1647250srILJII.LIZ);
            Iterator it = mutableList.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(((IBaseUserBase) it.next()).getIdString(), currentReceiver.getIdString())) {
                    if (i >= 0) {
                        mutableList.add(0, mutableList.remove(i));
                    }
                } else {
                    i++;
                }
            }
            mutableList.add(0, currentReceiver);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
            Iterator it2 = mutableList.iterator();
            while (it2.hasNext()) {
                arrayList.add(new C1647260srJ((IBaseUser) it2.next(), null));
            }
            return arrayList;
        }
        List<NewGroupMemberInfo> list2 = c1647250srILJII.LIZJ;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list2) {
            if (((NewGroupMemberInfo) obj).getUser() != null) {
                arrayList2.add(obj);
            }
        }
        List<NewGroupMemberInfo> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        Iterator it3 = mutableList2.iterator();
        int i2 = 0;
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            IBaseUser user = ((NewGroupMemberInfo) it3.next()).getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, currentReceiver.getIdString())) {
                if (i2 >= 0) {
                    mutableList2.add(0, mutableList2.remove(i2));
                }
            } else {
                i2++;
            }
        }
        NewGroupMemberInfo newGroupMemberInfo = new NewGroupMemberInfo();
        newGroupMemberInfo.setUser(currentReceiver);
        mutableList2.add(0, newGroupMemberInfo);
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList2, 10));
        for (NewGroupMemberInfo newGroupMemberInfo2 : mutableList2) {
            IBaseUser user2 = newGroupMemberInfo2.getUser();
            if (user2 == null) {
                user2 = (IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class));
            }
            arrayList3.add(new C1647260srJ(user2, newGroupMemberInfo2));
        }
        return arrayList3;
    }

    public final void LJJIJLIJ(int i, List list) {
        C1647250srI c1647250srI = new C1647250srI(list, null, null);
        this.i.put(Integer.valueOf(i), c1647250srI);
        LJJIJIIJI();
    }

    public final boolean LJJI(int i, IBaseUser receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        if (i == 2 && LJJ(receiver.getIdString())) {
            return true;
        }
        Iterator<IBaseUser> it = LJIIIZ(i).LIZ.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getIdString(), receiver.getIdString())) {
                return true;
            }
        }
        return false;
    }

    public final boolean LJJIFFI(int i, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (i == 2) {
            return LJJ(userId);
        }
        Iterator<IBaseUser> it = LJIIIZ(i).LIZ.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getIdString(), userId)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(com.bytedance.android.live.base.model.user.IBaseUser r23, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType r24) {
        /*
            r22 = this;
            java.lang.String r0 = "user"
            r1 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "receiverType"
            r4 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r5 = com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt.LJIIIIZZ()
            if (r5 != 0) goto L15
            return
        L15:
            r0 = r22
            com.bytedance.ies.sdk.widgets.DataCenter r3 = r0.b
            java.lang.String r2 = "data_is_anchor"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r3.get(r2, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType r2 = com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType.OtherAnchor
            r15 = 0
            java.lang.String r13 = ""
            if (r4 != r2) goto L7c
            long r17 = r5.getId()
            java.lang.String r21 = r1.getIdString()
            r10 = 4
            long r19 = X.C1641980sin.LJ(r1)
            r16 = r10
            X.C1648000ssV.LIZIZ(r16, r17, r19, r21)
            long r6 = r5.getId()
            long r8 = X.C1641980sin.LJ(r1)
            r11 = 3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r12 = r0.booleanValue()
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r5.getOwner()
            if (r0 == 0) goto L5d
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r5.getOwner()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r13 = r0.getSecUid()
        L5d:
            java.lang.String r14 = r1.getSecUid()
            X.067i r0 = X.InterfaceC15980067j.LJJLIL
            r0.getClass()
            X.07bQ r1 = X.C15979067i.LIZ()
            java.lang.Class<X.0sgd> r0 = X.InterfaceC1640640sgd.class
            X.0frc r0 = X.C1486800ogV.LJ(r1, r0)
            X.0sgd r0 = (X.InterfaceC1640640sgd) r0
            if (r0 == 0) goto L78
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r15 = r0.UV0()
        L78:
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo.LJIIIZ(r6, r8, r10, r11, r12, r13, r14, r15)
            return
        L7c:
            com.bytedance.android.live.base.model.user.IBaseUser r2 = r5.getOwner()
            if (r2 == 0) goto L8d
            com.bytedance.android.live.base.model.user.IBaseUser r2 = r5.getOwner()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r13 = r2.getSecUid()
        L8d:
            boolean r2 = com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt.LJIJI()
            if (r2 == 0) goto Le6
            r10 = 16
        L95:
            long r17 = r5.getId()
            boolean r2 = X.C1646420spx.LIZJ()
            if (r2 == 0) goto Le1
            java.lang.String r21 = r1.getUserId()
        La3:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r21)
            long r19 = X.C1641980sin.LJ(r1)
            r16 = r10
            X.C1648000ssV.LIZIZ(r16, r17, r19, r21)
        Laf:
            long r6 = r5.getId()
            long r8 = X.C1641980sin.LJ(r1)
            r11 = 3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r12 = r0.booleanValue()
            java.lang.String r14 = r1.getSecUid()
            if (r14 != 0) goto Lc6
            r14 = r13
        Lc6:
            X.067i r0 = X.InterfaceC15980067j.LJJLIL
            r0.getClass()
            X.07bQ r1 = X.C15979067i.LIZ()
            java.lang.Class<X.0sgd> r0 = X.InterfaceC1640640sgd.class
            X.0frc r0 = X.C1486800ogV.LJ(r1, r0)
            X.0sgd r0 = (X.InterfaceC1640640sgd) r0
            if (r0 == 0) goto Ldd
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r15 = r0.UV0()
        Ldd:
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo.LJIIIZ(r6, r8, r10, r11, r12, r13, r14, r15)
            return
        Le1:
            java.lang.String r21 = r5.getAnchorId()
            goto La3
        Le6:
            boolean r2 = com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt.LJIJ()
            if (r2 == 0) goto Lef
            r10 = 32
            goto L95
        Lef:
            boolean r2 = com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt.LJIIZILJ()
            if (r2 == 0) goto Lf8
            r10 = 64
            goto L95
        Lf8:
            com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType r2 = com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType.AllMic
            if (r4 != r2) goto Lff
            r10 = 512(0x200, float:7.175E-43)
            goto Laf
        Lff:
            com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType r2 = com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType.Audience
            if (r4 != r2) goto L106
            r10 = 1024(0x400, float:1.435E-42)
            goto Laf
        L106:
            r10 = 1
            goto L95
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService.LJJIJIIJIL(com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType):void");
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0srQ] */
    public GiftReceiverRepoService(GiftScope scope, DataCenter dataCenter, InterfaceC1642330sjM roomDataService, InterfaceC1641580si9 roomMessageService, ILinkService revlinkService, InterfaceC20905216kZ pkAudienceService, GroupLiveReceiverService groupLiveReceiverService) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        Intrinsics.checkNotNullParameter(revlinkService, "revlinkService");
        Intrinsics.checkNotNullParameter(pkAudienceService, "pkAudienceService");
        Intrinsics.checkNotNullParameter(groupLiveReceiverService, "groupLiveReceiverService");
        this.a = scope;
        this.b = dataCenter;
        this.c = roomDataService;
        this.d = roomMessageService;
        this.e = revlinkService;
        this.f = pkAudienceService;
        this.g = groupLiveReceiverService;
        this.h = new CompositeDisposable();
        this.i = new LinkedHashMap();
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(140));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 154));
        this.l = new AObjectS169S0100000_32(this, 26);
        this.f6487m = new InterfaceC1647390srW() { // from class: X.0srQ
            @Override // X.InterfaceC1647390srW
            public final void LJIIJ(List list) {
                GiftReceiverRepoService giftReceiverRepoService = this.LIZ;
                giftReceiverRepoService.getClass();
                giftReceiverRepoService.LJJIJLIJ(3, GiftReceiverRepoService.LIZIZ(list));
            }
        };
        this.n = new ArrayList();
    }
}
