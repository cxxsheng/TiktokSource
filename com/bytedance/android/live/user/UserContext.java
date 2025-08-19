package com.bytedance.android.live.user;

import X.C07A5;
import X.C07AB;
import X.C07AG;
import X.C07AH;
import X.C07AJ;
import X.C07AK;
import X.C07AL;
import X.C1430760nE7;
import X.C1627510sLS;
import X.C1783506ru;
import X.C1783606rv;
import X.C1860407Ah;
import X.InterfaceC1162204Zt;
import Y.AActionS571S0100000_3;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.api.event.UpdateUserReason;
import com.bytedance.android.live.user.api.permission.PermissionChangeType;
import com.bytedance.android.live.user.monitor.DataType;
import com.bytedance.android.live.user.monitor.EndType;
import com.bytedance.android.live.user.monitor.UserMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class UserContext extends C1627510sLS implements C07A5 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f6212m = 0;
    public final DataCenter b;
    public final MiddlewareRoomContext c;
    public final CompositeDisposable d;
    public final Lazy e;
    public final PublishSubject<List<C07AL>> f;
    public final PublishSubject<C07AB> g;
    public final PropertyOwner<C07AH> h;
    public final C1860407Ah i;
    public final C1860407Ah j;
    public final PropertyOwner<List<LiveRoomPermission>> k;
    public final PublishSubject l;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.C07A5
    public final PublishSubject EF0() {
        return this.g;
    }

    @Override // X.C07A5
    public final Property<User> getUser() {
        return this.i;
    }

    @Override // X.C07A5
    public final PropertyOwner hk0() {
        return this.k;
    }

    @Override // X.C07A5
    public final C1860407Ah isAdmin() {
        return this.j;
    }

    public final UserMonitor Zk1() {
        return (UserMonitor) this.e.getValue();
    }

    @Override // X.C07A5
    public final Observable<List<C07AL>> gl0() {
        Observable map = this.l.map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(64), 8));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.C07A5
    public final void ST0() {
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Single<C1430760nE7<IBaseUser, UserExtra>> singleQueryUserWithParamsMap;
        Single<C1430760nE7<IBaseUser, UserExtra>> singleObserveOn;
        Disposable disposableSubscribe;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        IBaseUser currentUser;
        String secUid;
        IMiddlewareUserCenter iMiddlewareUserCenterUser3;
        C07AJ c07ajLIZLLL = Zk1().LIZLLL(UpdateUserReason.REV_UPDATE, this.c.getRoom().getValue());
        c07ajLIZLLL.LIZIZ(DataType.RevReason, "update_vip_info");
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        String str = "";
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser3 = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser3.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService2.user()) != null && (currentUser = iMiddlewareUserCenterUser2.getCurrentUser()) != null && (secUid = currentUser.getSecUid()) != null) {
            str = secUid;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("target_uid", currentUserIdStr);
        map.put("sec_target_uid", str);
        map.put("packed_level", String.valueOf(2));
        map.put("request_from", "admin");
        map.put("current_room_id", String.valueOf(this.c.getRoom().getValue().getId()));
        map.put("client_call_from", "update_vip_info");
        DataType dataType = DataType.Request;
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        c07ajLIZLLL.LIZIZ(dataType, "placeholder");
        IMiddlewareUserService iMiddlewareUserService3 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService3 != null && (iMiddlewareUserCenterUser = iMiddlewareUserService3.user()) != null && (singleQueryUserWithParamsMap = iMiddlewareUserCenterUser.queryUserWithParamsMap(map)) != null && (singleObserveOn = singleQueryUserWithParamsMap.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = singleObserveOn.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(c07ajLIZLLL, this, 23), 69), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(c07ajLIZLLL, 148), 69))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.d);
        }
    }

    @Override // X.C07A5
    public final Observable<List<C07AL>> gV0(LiveRoomPermission... targetTypes) {
        Intrinsics.checkNotNullParameter(targetTypes, "targetTypes");
        Observable map = this.l.map(new AFunctionS439S0100000_3((Function1) new ALambdaS887S0100000_3(targetTypes, 146), 8));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public UserContext(DataCenter dataCenter, MiddlewareRoomContext middlewareRoomContext, C07AK c07ak) {
        this.b = dataCenter;
        this.c = middlewareRoomContext;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        RxUtilKt.LIZIZ(middlewareRoomContext.Yk1().subscribe(new AActionS571S0100000_3(this, 7)), compositeDisposable);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 54));
        PublishSubject<List<C07AL>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.f = publishSubjectCreate;
        PublishSubject<C07AB> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.g = publishSubjectCreate2;
        C07A5.M3.getClass();
        PropertyOwner<C07AH> propertyOwner = new PropertyOwner<>(C07AG.LIZIZ);
        this.h = propertyOwner;
        AFLambdaS355S0000000_3 mapAction = AFLambdaS355S0000000_3.get$arr$(66);
        Intrinsics.checkNotNullParameter(mapAction, "mapAction");
        C1860407Ah c1860407Ah = new C1860407Ah(propertyOwner, mapAction);
        this.i = c1860407Ah;
        AFLambdaS355S0000000_3 mapAction2 = AFLambdaS355S0000000_3.get$arr$(63);
        Intrinsics.checkNotNullParameter(mapAction2, "mapAction");
        this.j = new C1860407Ah(c1860407Ah, mapAction2);
        this.k = new PropertyOwner<>(CollectionsKt__CollectionsKt.emptyList());
        this.l = publishSubjectCreate;
    }

    public final void al1(User newUser, UpdateUserReason updateUserReason, C07AJ c07aj, boolean z) {
        List<LiveRoomPermission> newPermissions;
        InterfaceC1162204Zt<List<LiveRoomPermission>> interfaceC1162204ZtZk1;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        Intrinsics.checkNotNullParameter(updateUserReason, "updateUserReason");
        UserMonitor userMonitorZk1 = Zk1();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateUser, updateUserReason = ");
        sb.append(updateUserReason);
        sb.append(", notifyUserCenterCacheUserChange = ");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        userMonitorZk1.getClass();
        UserMonitor.LIZ(strRelease);
        if (c07aj != null) {
            DataType dataType = DataType.UpdateUser;
            Intrinsics.checkNotNullParameter(dataType, "dataType");
            c07aj.LIZIZ(dataType, "placeholder");
            UserAttr userAttr = newUser.getUserAttr();
            if (userAttr != null) {
                c07aj.LIZIZ(DataType.IsAdmin, Boolean.valueOf(userAttr.isAdmin()));
                c07aj.LIZIZ(DataType.IsMuted, Boolean.valueOf(userAttr.isMuted()));
                c07aj.LIZIZ(DataType.AdminPrivileges, userAttr.adminPrivileges);
            } else {
                c07aj.LIZIZ(DataType.UserAttrNull, Boolean.TRUE);
            }
        }
        UserAttr userAttr2 = newUser.getUserAttr();
        if (userAttr2 == null) {
            userAttr2 = new UserAttr();
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService.user()) != null) {
            iMiddlewareUserCenterUser2.LIZJ(newUser, z);
        }
        IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser = iMiddlewareUserService2.user()) != null) {
            iMiddlewareUserCenterUser.updateCurrentUserAttr(userAttr2);
        }
        this.c.getUser().setValue(newUser);
        this.b.lambda$put$1("data_user_in_room", newUser);
        this.h.LIZJ(new C07AH(newUser, updateUserReason));
        boolean zIsAnchor = DataCenterExtensionsKt.isAnchor(this.b, false);
        if (c07aj != null) {
            c07aj.LIZIZ(DataType.IsAnchor, Boolean.valueOf(zIsAnchor));
        }
        if (!zIsAnchor && newUser.getUserAttr() != null) {
            if (newUser.getUserAttr().isAdmin()) {
                LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
                newPermissions = LiveRoomPermission.Companion.LIZIZ(-1, newUser.getUserAttr().adminPrivileges);
            } else {
                newPermissions = CollectionsKt__CollectionsKt.emptyList();
            }
            C1783506ru value = this.c.qm1().getValue();
            C1783506ru.d.getClass();
            if (C1783606rv.LIZ() && value != null && (interfaceC1162204ZtZk1 = value.Zk1()) != null) {
                interfaceC1162204ZtZk1.setValue(newPermissions);
            }
            List<LiveRoomPermission> oldPermissions = this.k.c;
            Set<LiveRoomPermission> setSubtract = CollectionsKt___CollectionsKt.subtract(newPermissions, oldPermissions);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setSubtract, 10));
            for (LiveRoomPermission addPermission : setSubtract) {
                Intrinsics.checkNotNullParameter(addPermission, "addPermission");
                arrayList.add(new C07AL(addPermission, PermissionChangeType.ADD));
            }
            Set<LiveRoomPermission> setSubtract2 = CollectionsKt___CollectionsKt.subtract(oldPermissions, newPermissions);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setSubtract2, 10));
            for (LiveRoomPermission deletePermission : setSubtract2) {
                Intrinsics.checkNotNullParameter(deletePermission, "deletePermission");
                arrayList2.add(new C07AL(deletePermission, PermissionChangeType.DELETE));
            }
            this.k.LIZJ(newPermissions);
            Zk1().getClass();
            Intrinsics.checkNotNullParameter(newPermissions, "newPermissions");
            Intrinsics.checkNotNullParameter(oldPermissions, "oldPermissions");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("UserContext logPermissionChange. oldPermissions: ");
            sb2.append(UserMonitor.LIZJ(oldPermissions));
            UserMonitor.LIZ(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("UserContext logPermissionChange. newPermissions: ");
            sb3.append(UserMonitor.LIZJ(newPermissions));
            UserMonitor.LIZ(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("UserContext logPermissionChange. addPermissions: ");
            sb4.append(UserMonitor.LIZIZ(arrayList));
            UserMonitor.LIZ(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("UserContext logPermissionChange. deletePermissions: ");
            sb5.append(UserMonitor.LIZIZ(arrayList2));
            UserMonitor.LIZ(StringBuilderCache.release(sb5));
            if (c07aj != null) {
                DataType dataType2 = DataType.OldPermissions;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldPermissions, 10));
                Iterator<T> it = oldPermissions.iterator();
                while (it.hasNext()) {
                    arrayList3.add(Integer.valueOf(((LiveRoomPermission) it.next()).LIZ));
                }
                c07aj.LIZIZ(dataType2, arrayList3);
                DataType dataType3 = DataType.NewPermissions;
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(newPermissions, 10));
                Iterator<T> it2 = newPermissions.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(Integer.valueOf(((LiveRoomPermission) it2.next()).LIZ));
                }
                c07aj.LIZIZ(dataType3, arrayList4);
                DataType dataType4 = DataType.AddPermissions;
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(Integer.valueOf(((C07AL) it3.next()).LIZ.LIZ));
                }
                c07aj.LIZIZ(dataType4, arrayList5);
                DataType dataType5 = DataType.DeletePermissions;
                ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    arrayList6.add(Integer.valueOf(((C07AL) it4.next()).LIZ.LIZ));
                }
                c07aj.LIZIZ(dataType5, arrayList6);
            }
            if ((!arrayList.isEmpty()) || (!arrayList2.isEmpty())) {
                this.f.onNext(CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2));
            }
        }
        if (c07aj != null) {
            c07aj.LIZ(EndType.Success);
        }
    }
}
