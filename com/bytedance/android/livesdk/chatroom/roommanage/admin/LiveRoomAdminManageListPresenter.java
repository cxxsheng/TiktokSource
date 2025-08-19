package com.bytedance.android.livesdk.chatroom.roommanage.admin;

import X.C04QB;
import X.C04YG;
import X.C07HW;
import X.C07IJ;
import X.C07IU;
import X.C07IV;
import X.C07IW;
import X.C1486070ofK;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C1639706Nk;
import X.C1672406Zz;
import X.C1713006gX;
import X.C1783506ru;
import X.C183P;
import X.C1881607Il;
import X.C288390BBy;
import X.C289910BHu;
import X.C941030aUE;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1485280oe3;
import X.InterfaceC1878707Hi;
import Y.AConsumerS26S0210000_3;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.admin.api.AdminApi2;
import com.bytedance.android.livesdk.admin.prompt.PrompterDataContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import me.drakeet.multitype.Items;

/* loaded from: classes34.dex */
public final class LiveRoomAdminManageListPresenter {
    public final C07IV LIZ;
    public final Room LIZIZ;
    public final InterfaceC1878707Hi LIZJ;
    public final AdminApi2 LIZLLL;
    public Disposable LJ;
    public final CompositeDisposable LJFF;
    public final Lazy LJI;
    public boolean LJII;
    public List<? extends C1881607Il> LJIIIIZZ;
    public C07IJ LJIIIZ;
    public Function0<Unit> LJIIJ;

    public final boolean LIZ() {
        int i;
        List<? extends C1881607Il> list = this.LJIIIIZZ;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((C1881607Il) it.next()).LIZ() && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i >= this.LJIIIZ.c) {
            return false;
        }
        return true;
    }

    public final boolean LIZLLL() {
        String ownerUserIdString;
        C04QB hostService;
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        IUser currentUser;
        String idString;
        Room room = this.LIZIZ;
        if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null || (hostService = TTLiveSDKContext.getHostService()) == null || (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) == null || (currentUser = interfaceC1485280oe3LJIIIIZZ.getCurrentUser()) == null || (idString = currentUser.getIdString()) == null) {
            return false;
        }
        return Intrinsics.areEqual(ownerUserIdString, idString);
    }

    public final void LIZJ() {
        String ownerUserIdString;
        Room room = this.LIZIZ;
        if (room != null && (ownerUserIdString = room.getOwnerUserIdString()) != null) {
            Disposable disposable = this.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LIZ.setLoadingViewShow(true);
            Observable<C288390BBy<C1881607Il, C07IJ>> observableFetchAdministrators2 = this.LIZLLL.fetchAdministrators2(ownerUserIdString, ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getSecUserId(ownerUserIdString), ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getCurrentUser().getSecUid(), this.LIZIZ.getId());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LJ = observableFetchAdministrators2.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 408), 212), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 409), 212));
        }
    }

    public final void LJI() {
        C1783506ru value;
        boolean z;
        int i;
        Set<C1639706Nk> set;
        C07HW c07hw;
        InterfaceC1162704Zy<C1783506ru> interfaceC1162704ZyQm1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyQm1 = roomContextLIZLLL.qm1()) != null) {
            value = interfaceC1162704ZyQm1.getValue();
        } else {
            value = null;
        }
        if (value != null && value.al1().getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        C07IV c07iv = this.LIZ;
        C07IJ c07ij = this.LJIIIZ;
        c07iv.LIZ(c07ij.a, c07ij.LIZ());
        if (this.LJIIIIZZ.isEmpty()) {
            this.LIZ.setEmptyViewShow(true);
            return;
        }
        if (z) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(Reflection.getOrCreateKotlinClass(C07HW.class));
            if ((c1627510sLSLJFF instanceof C07HW) && (c07hw = (C07HW) c1627510sLSLJFF) != null) {
                C951570alE c951570alE = c07hw.d;
                KProperty<?>[] kPropertyArr = C07HW.h;
                ((InterfaceC1162304Zu) c951570alE.LIZ(c07hw, kPropertyArr[2])).setValue(this.LJIIIIZZ);
                ((InterfaceC1162304Zu) c07hw.g.LIZ(c07hw, kPropertyArr[5])).setValue(this);
                ((InterfaceC1162304Zu) c07hw.e.LIZ(c07hw, kPropertyArr[3])).setValue(this.LJIIIZ.e);
                c07hw.cl1().LIZLLL(Integer.valueOf(this.LJIIIZ.c));
            }
        }
        Items items = new Items();
        if (!z) {
            items.add(new Object());
            List<? extends C1881607Il> list = this.LJIIIIZZ;
            if ((list instanceof Collection) && list.isEmpty()) {
                i = 0;
            } else {
                Iterator<T> it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((C1881607Il) it.next()).LIZ() && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            items.add(new C1672406Zz(i, this.LJIIIZ.c, ((Boolean) this.LJI.getValue()).booleanValue()));
            List<? extends C1881607Il> list2 = this.LJIIIIZZ;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((C1881607Il) obj).LIZ()) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                items.addAll(arrayList);
                C289910BHu.LJ(new PluginProperty("should_show_admin_prompt_subtitle", Boolean.TRUE), Boolean.FALSE);
                C1627510sLS c1627510sLSLJFF2 = C183P.LJFF("PrompterDataContext");
                if (!(c1627510sLSLJFF2 instanceof PrompterDataContext)) {
                    c1627510sLSLJFF2 = null;
                }
                PrompterDataContext prompterDataContext = (PrompterDataContext) c1627510sLSLJFF2;
                if (prompterDataContext != null && (set = prompterDataContext.d) != null) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C1881607Il c1881607Il = (C1881607Il) it2.next();
                        String idString = c1881607Il.LIZ.getIdString();
                        Intrinsics.checkNotNullExpressionValue(idString, "<get-idString>(...)");
                        User mUser = c1881607Il.LIZ;
                        Intrinsics.checkNotNullExpressionValue(mUser, "mUser");
                        arrayList2.add(new C1639706Nk(idString, mUser));
                    }
                    set.addAll(arrayList2);
                }
            }
            items.add(new Object());
        }
        List<? extends C1881607Il> list3 = this.LJIIIIZZ;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list3) {
            C1881607Il c1881607Il2 = (C1881607Il) obj2;
            if (z || !c1881607Il2.LIZ()) {
                arrayList3.add(obj2);
            }
        }
        items.addAll(arrayList3);
        items.add(new C07IU());
        this.LIZ.setEmptyViewShow(false);
        this.LIZ.setList(items);
        Function0<Unit> function0 = this.LJIIJ;
        if (function0 != null) {
            function0.invoke();
        }
        this.LJIIJ = null;
    }

    public final void LJFF(C1881607Il adminUser) {
        Room room;
        String ownerUserIdString;
        String secUid;
        Intrinsics.checkNotNullParameter(adminUser, "adminUser");
        if (!this.LJII && (room = this.LIZIZ) != null && (ownerUserIdString = room.getOwnerUserIdString()) != null) {
            long id = this.LIZIZ.getId();
            User owner = this.LIZIZ.getOwner();
            if (owner == null || (secUid = owner.getSecUid()) == null) {
                secUid = "";
            }
            User user = adminUser.LIZ;
            if (user == null) {
                return;
            }
            this.LJII = true;
            Observable<C941030aUE<Object>> observableUpdateAdmin = this.LIZLLL.updateAdmin(3, user.getIdStr(), user.getSecUid(), ownerUserIdString, secUid, id, "room", "admin_list");
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LJFF.add(observableUpdateAdmin.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, adminUser, 57), 212), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 410), 212)));
        }
    }

    public final void LIZIZ(C1881607Il adminUser, Function0 function0) {
        Room room;
        String ownerUserIdString;
        String secUid;
        Intrinsics.checkNotNullParameter(adminUser, "adminUser");
        if (!this.LJII && (room = this.LIZIZ) != null && (ownerUserIdString = room.getOwnerUserIdString()) != null) {
            long id = this.LIZIZ.getId();
            User owner = this.LIZIZ.getOwner();
            if (owner == null || (secUid = owner.getSecUid()) == null) {
                secUid = "";
            }
            User user = adminUser.LIZ;
            if (user == null) {
                return;
            }
            this.LJII = true;
            Observable<C941030aUE<Object>> observableUpdateAdmin = this.LIZLLL.updateAdmin(2, user.getIdStr(), user.getSecUid(), ownerUserIdString, secUid, id, "room", "admin_list");
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LJFF.add(observableUpdateAdmin.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS226S0300000_3(this, (LiveRoomAdminManageListPresenter) adminUser, (C1881607Il) function0, (Function0<Unit>) 10), 212), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 407), 212)));
        }
    }

    public final void LJ(boolean z, C1881607Il c1881607Il) {
        Observable<C941030aUE<Object>> observableEnablePrompt;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
        String secUid = null;
        if (!(c1627510sLSLJFF instanceof RoomContext)) {
            c1627510sLSLJFF = null;
        }
        CommonRoomContext commonRoomContext = (CommonRoomContext) c1627510sLSLJFF;
        if (commonRoomContext == null) {
            ALogger.e("AdminPresenter", "update prompt abort, roomContext null");
            return;
        }
        long id = commonRoomContext.getRoom().getValue().getId();
        User owner = commonRoomContext.getRoom().getValue().getOwner();
        if (owner != null) {
            secUid = owner.getSecUid();
        }
        if (z) {
            C1713006gX.LIZLLL().getClass();
            observableEnablePrompt = ((AdminApi2) LiveClient.get().getService(AdminApi2.class)).revokePrompt(c1881607Il.LIZ.getSecUid(), secUid, id);
        } else {
            C1713006gX.LIZLLL().getClass();
            observableEnablePrompt = ((AdminApi2) LiveClient.get().getService(AdminApi2.class)).enablePrompt(c1881607Il.LIZ.getSecUid(), secUid, id);
        }
        Observable<C941030aUE<Object>> observableSubscribeOn = observableEnablePrompt.subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        this.LJFF.add(RxUtilKt.LJ(observableSubscribeOn).subscribe(new AConsumerS26S0210000_3(c1881607Il, z, this, 0), C07IW.a));
    }

    public LiveRoomAdminManageListPresenter(C07IV view, Room room, InterfaceC1878707Hi panelHandle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(panelHandle, "panelHandle");
        this.LIZ = view;
        this.LIZIZ = room;
        this.LIZJ = panelHandle;
        C1713006gX.LIZLLL().getClass();
        this.LIZLLL = (AdminApi2) LiveClient.get().getService(AdminApi2.class);
        this.LJFF = new CompositeDisposable();
        this.LJI = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS299S0000000_3.get$arr$(BalanceExecutionNormalLow.ID));
        this.LJIIIIZZ = CollectionsKt__CollectionsKt.emptyList();
        this.LJIIIZ = new C07IJ();
    }
}
