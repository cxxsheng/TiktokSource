package com.bytedance.android.live.service.prerequest;

import X.C0BZR;
import X.C0BZS;
import X.C0BZV;
import X.C1430760nE7;
import X.C1485210odw;
import X.C1486650ogG;
import X.C294230BYk;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC20897416jJ;
import X.InterfaceC21047317Hw;
import X.InterfaceC912590ZkM;
import X.InterfaceC912780Zkf;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserProfileDataResp;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.service.prerequest.PreRequestManager;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes52.dex */
public final class PreRequestManager {
    public final InterfaceC1591810rPs LIZ;
    public final CompositeDisposable LIZIZ;
    public final Map<String, C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra>> LIZJ;
    public final Map<String, Boolean> LIZLLL;
    public final Map<String, Integer> LJ;
    public C294230BYk LJFF;
    public final List<String> LJI;
    public final C0BZR LJII;

    public static boolean LIZ() {
        return C0BZV.LIZ.getValue().LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r0v50, types: [X.0BYk] */
    public final void LIZIZ() {
        IFeatureService iFeatureService;
        InterfaceC912590ZkM featureManager;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String ownerUserIdString;
        Observable<C1485210odw> observableSubscribeOn;
        Observable<C1485210odw> observableObserveOn;
        Disposable disposableSubscribe;
        IRoom value;
        IRoom value2;
        if (!LIZ()) {
            return;
        }
        InterfaceC1162204Zt<IRoom> room = this.LIZ.getRoom();
        if (room != null && (value2 = room.getValue()) != null && value2.isMergeVSRoom()) {
            return;
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            InterfaceC1162204Zt<IRoom> room2 = this.LIZ.getRoom();
            if (room2 != null && (value = room2.getValue()) != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            Observable<C1485210odw> observableFollowStateChanged = iMiddlewareUserCenterUser.followStateChanged(ownerUserIdString);
            if (observableFollowStateChanged != null && (observableSubscribeOn = observableFollowStateChanged.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 537), 297), new AConsumerS94S0100000_6(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.service.prerequest.PreRequestManager$observeFollowStatusChange$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    String message;
                    Throwable th2 = th;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("observeFollowStatusChange error: ");
                    if (th2 != null) {
                        message = th2.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    ALogger.e("PreRequestManager", StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            }, 297))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.LIZIZ);
            }
        }
        C0BZV c0bzv = C0BZV.LIZ;
        if (c0bzv.getValue().LJFF()) {
            if (this.LJFF == null) {
                this.LJFF = new InterfaceC912780Zkf() { // from class: X.0BYk
                    @Override // X.InterfaceC912780Zkf
                    public final void LIZJ(Object obj, String name) {
                        String idString;
                        int iIntValue;
                        String currentUserIdStr;
                        String idString2;
                        long roomId;
                        boolean z;
                        InterfaceC912590ZkM featureManager2;
                        IRoom value3;
                        IBaseUser owner;
                        String idString3;
                        IRoom value4;
                        IRoom value5;
                        IBaseUser owner2;
                        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
                        IRoom value6;
                        IBaseUser owner3;
                        Intrinsics.checkNotNullParameter(name, "name");
                        if (Intrinsics.areEqual(name, "profile_card_preload_predict_result")) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("feature listener onDataChanged, value = ");
                            sb.append(obj);
                            ALogger.i("NewUserProfile_ProfilePre", StringBuilderCache.release(sb));
                            if (Boolean.parseBoolean(String.valueOf(obj))) {
                                InterfaceC1162204Zt<IRoom> room3 = this.a.LIZ.getRoom();
                                if (room3 != null && (value6 = room3.getValue()) != null && (owner3 = value6.getOwner()) != null) {
                                    idString = owner3.getIdString();
                                } else {
                                    idString = null;
                                }
                                Integer num = (Integer) ((HashMap) this.a.LJ).get(idString);
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                                if (iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService2.user()) != null) {
                                    currentUserIdStr = iMiddlewareUserCenterUser2.getCurrentUserIdStr();
                                } else {
                                    currentUserIdStr = null;
                                }
                                String currentId = String.valueOf(currentUserIdStr);
                                InterfaceC1162204Zt<IRoom> room4 = this.a.LIZ.getRoom();
                                if (room4 != null && (value5 = room4.getValue()) != null && (owner2 = value5.getOwner()) != null) {
                                    idString2 = owner2.getIdString();
                                } else {
                                    idString2 = null;
                                }
                                String anchorId = String.valueOf(idString2);
                                InterfaceC1162204Zt<IRoom> room5 = this.a.LIZ.getRoom();
                                if (room5 != null && (value4 = room5.getValue()) != null) {
                                    roomId = value4.getRoomId();
                                } else {
                                    roomId = 0;
                                }
                                if (iIntValue <= 0 && !Intrinsics.areEqual(((HashMap) this.a.LIZLLL).get(idString), Boolean.TRUE)) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                Intrinsics.checkNotNullParameter(currentId, "currentId");
                                Intrinsics.checkNotNullParameter(anchorId, "anchorId");
                                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("current_id", currentId), TuplesKt.to("anchor_id", anchorId), TuplesKt.to("room_id", String.valueOf(roomId)), TuplesKt.to("is_too_late", String.valueOf(z)));
                                C0BZS.LIZ(mapMutableMapOf);
                                MiddlewareLiveLogger.inst().sendLog("livesdk_profile_pre_request_predict_datachange", mapMutableMapOf, new Object[0]);
                                InterfaceC1162204Zt<IRoom> room6 = this.a.LIZ.getRoom();
                                if (room6 != null && (value3 = room6.getValue()) != null && (owner = value3.getOwner()) != null && (idString3 = owner.getIdString()) != null) {
                                    this.a.LJII(idString3, true);
                                }
                                PreRequestManager preRequestManager = this.a;
                                preRequestManager.getClass();
                                IFeatureService iFeatureService2 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                                if (iFeatureService2 != null && (featureManager2 = iFeatureService2.getFeatureManager()) != null) {
                                    featureManager2.LJIIJ(preRequestManager.LJFF);
                                }
                                preRequestManager.LJFF = null;
                            }
                        }
                    }
                };
            }
            C294230BYk c294230BYk = this.LJFF;
            if (c294230BYk != null && (iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class)) != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                featureManager.LJIILLIIL(c294230BYk, CollectionsKt__CollectionsJVMKt.listOf("profile_card_preload_predict_result"));
            }
            long jLJ = c0bzv.getValue().LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PreRequestManager init, is predict, predict delay time is ");
            sb.append(jLJ);
            ALogger.i("NewUserProfile_ProfilePre", StringBuilderCache.release(sb));
            if (jLJ >= 0) {
                ALogger.i("NewUserProfile_ProfilePre", "PreRequestManager init, is predict, set timer");
                RxUtilKt.LIZIZ(Observable.timer(jLJ, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 534), 297)), this.LIZIZ);
            }
        } else {
            long jLIZ = c0bzv.getValue().LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PreRequestManager init, delay time is ");
            sb2.append(jLIZ);
            ALogger.i("NewUserProfile_ProfilePre", StringBuilderCache.release(sb2));
            if (jLIZ >= 0) {
                int iLJII = c0bzv.getValue().LJII();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sampling: ");
                sb3.append(iLJII);
                ALogger.i("NewUserProfile_ProfilePre", StringBuilderCache.release(sb3));
                if (Random.Default.nextInt(1, 1001) <= iLJII) {
                    ALogger.i("NewUserProfile_ProfilePre", "PreRequestManager init, after sampling, timer");
                    RxUtilKt.LIZIZ(Observable.timer(jLIZ, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 535), 297)), this.LIZIZ);
                }
            }
        }
        RxUtilKt.LIZIZ(Observable.timer(c0bzv.getValue().LIZLLL(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 536), 297)), this.LIZIZ);
    }

    public final boolean LIZJ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return ((ArrayList) this.LJI).contains(userId);
    }

    public final void LJI(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        ((HashMap) this.LIZJ).remove(userId);
    }

    public PreRequestManager(InterfaceC1591810rPs roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.LIZ = roomContext;
        this.LIZIZ = new CompositeDisposable();
        this.LIZJ = new LruHashMap(10);
        this.LIZLLL = new HashMap();
        this.LJ = new HashMap();
        this.LJI = new ArrayList();
        this.LJII = new C0BZR(this);
    }

    public final Pair<C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra>, Integer> LJ(String userId) {
        int iIntValue;
        String currentUserIdStr;
        long roomId;
        IRoom value;
        IRoom value2;
        IBaseUser owner;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Integer num = (Integer) ((HashMap) this.LJ).get(userId);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i = iIntValue + 1;
        ((HashMap) this.LJ).put(userId, Integer.valueOf(i));
        Object obj = ((LinkedHashMap) this.LIZJ).get(userId);
        String idString = null;
        if (((ArrayList) this.LJI).contains(userId) && !((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).getRevLinkControlService().LJIIIIZZ()) {
            return TuplesKt.to(null, Integer.valueOf(i));
        }
        if (obj != null && Intrinsics.areEqual(((HashMap) this.LIZLLL).get(userId), Boolean.FALSE)) {
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
            String currentId = String.valueOf(currentUserIdStr);
            InterfaceC1162204Zt<IRoom> room = this.LIZ.getRoom();
            if (room != null && (value2 = room.getValue()) != null && (owner = value2.getOwner()) != null) {
                idString = owner.getIdString();
            }
            String anchorId = String.valueOf(idString);
            InterfaceC1162204Zt<IRoom> room2 = this.LIZ.getRoom();
            if (room2 != null && (value = room2.getValue()) != null) {
                roomId = value.getRoomId();
            } else {
                roomId = 0;
            }
            Intrinsics.checkNotNullParameter(currentId, "currentId");
            Intrinsics.checkNotNullParameter(anchorId, "anchorId");
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("pre_uid", userId), TuplesKt.to("current_id", currentId), TuplesKt.to("anchor_id", anchorId), TuplesKt.to("room_id", String.valueOf(roomId)));
            C0BZS.LIZ(mapMutableMapOf);
            MiddlewareLiveLogger.inst().sendLog("livesdk_profile_pre_request_hit", mapMutableMapOf, new Object[0]);
        }
        return TuplesKt.to(obj, Integer.valueOf(i));
    }

    public final boolean LIZLLL(IRoom room, UserProfileEvent event) {
        String idString;
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LIZ()) {
            return false;
        }
        IBaseUser iBaseUser = event.user;
        if (iBaseUser == null) {
            idString = event.getUserIdStr();
        } else {
            idString = iBaseUser.getIdString();
        }
        String ownerUserIdString = room.getOwnerUserIdString();
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        if (C0BZV.LIZ.getValue().LIZJ()) {
            if (Intrinsics.areEqual(currentUserIdStr, ownerUserIdString) || room.isMergeVSRoom()) {
                return false;
            }
            return true;
        }
        if (!Intrinsics.areEqual(idString, ownerUserIdString) || Intrinsics.areEqual(currentUserIdStr, ownerUserIdString) || room.isMergeVSRoom()) {
            return false;
        }
        return true;
    }

    public final void LJFF(String userId, C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra> response) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(response, "response");
        if (LIZ() && C0BZV.LIZ.getValue().LJI()) {
            ((HashMap) this.LIZLLL).put(userId, Boolean.TRUE);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("缓存更新成功，uid :  ");
            sb.append(userId);
            ALogger.i("NewUserProfile_ProfilePre", StringBuilderCache.release(sb));
            ((HashMap) this.LIZJ).put(userId, response);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(java.lang.String r39, boolean r40) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.service.prerequest.PreRequestManager.LJII(java.lang.String, boolean):void");
    }
}
