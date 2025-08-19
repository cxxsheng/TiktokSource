package com.bytedance.android.live.room.navi.userinfo_p.mvi;

import X.AbstractC1635750sYk;
import X.C0C7G;
import X.C1140104Rg;
import X.C1430760nE7;
import X.C1485210odw;
import X.C1566205xx;
import X.C1612020rwT;
import X.C1635900sYz;
import X.C1689206ch;
import X.C1696806dv;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1612240rwp;
import X.InterfaceC1612480rxD;
import X.InterfaceC1614080rzn;
import X.InterfaceC1694406dX;
import X.InterfaceC1695206df;
import X.InterfaceC1697006dx;
import X.InterfaceC1697106dy;
import X.InterfaceC1697506e2;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.ai.api.model.RechargeCurrentCacheData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.CoreSettingUtil;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService;
import com.bytedance.android.live.room.api.userinfo.INavigationProxyService;
import com.bytedance.android.live.room.navi.userinfo_p.viewmodel.ElementMiddleVM;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.chatroom.event.LiveLoginEvent;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.model.FollowLog;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.FollowWithVerifyParams;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.utils.LiveAdTrackUtil;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS32S0100100_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class UserInfoDataSource implements Observer<KVData> {
    public final InterfaceC1612240rwp a;
    public final String b;
    public final CompositeDisposable c;
    public IMiddlewareUserCenter d;
    public boolean e;
    public InterfaceC1614080rzn f;
    public boolean g;
    public String h;
    public C1696806dv i;

    public final void LIZIZ() {
        String ownerUserIdString;
        IRoom room;
        Observable<AbstractC1635750sYk> observableKm0;
        Observable<AbstractC1635750sYk> observableSubscribeOn;
        Observable<AbstractC1635750sYk> observableObserveOn;
        Disposable disposableSubscribe;
        Observable<C1485210odw> observableFollowStateChanged;
        Observable<C1485210odw> observableSubscribeOn2;
        Observable<C1485210odw> observableObserveOn2;
        Disposable disposableSubscribe2;
        this.i = new C1696806dv(this.a.getRoom(), this.a.getDataCenter());
        this.f = C1635900sYz.LIZJ();
        this.h = (String) this.a.getDataCenter().get("log_enter_live_source");
        if (!this.a.isAnchor()) {
            this.d = (IMiddlewareUserCenter) this.a.getDataCenter().get("data_user_center");
            IRoom room2 = this.a.getRoom();
            if (room2 != null && (ownerUserIdString = room2.getOwnerUserIdString()) != null && (room = this.a.getRoom()) != null) {
                long id = room.getId();
                IMiddlewareUserCenter iMiddlewareUserCenter = this.d;
                if (iMiddlewareUserCenter != null && (observableFollowStateChanged = iMiddlewareUserCenter.followStateChanged(ownerUserIdString)) != null && (observableSubscribeOn2 = observableFollowStateChanged.subscribeOn(Schedulers.io())) != null && (observableObserveOn2 = observableSubscribeOn2.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe2 = observableObserveOn2.subscribe(new AConsumerS91S0100000_3(this, 63), new AConsumerS91S0100000_3(this, 64))) != null) {
                    this.c.add(disposableSubscribe2);
                }
                Disposable disposableSubscribe3 = RxBus.LIZJ().LIZIZ(C1140104Rg.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS32S0100100_3(this, id, 3), 62));
                if (disposableSubscribe3 != null) {
                    this.c.add(disposableSubscribe3);
                }
                InterfaceC1614080rzn interfaceC1614080rzn = this.f;
                if (interfaceC1614080rzn != null && (observableKm0 = interfaceC1614080rzn.km0()) != null && (observableSubscribeOn = observableKm0.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS916S0100000_32(this, 109), 62))) != null) {
                    this.c.add(disposableSubscribe);
                }
            } else {
                return;
            }
        }
        this.a.getDataCenter().observeForever("data_login_event", this);
    }

    public UserInfoDataSource(C1612020rwT userInfoAbility) {
        Intrinsics.checkNotNullParameter(userInfoAbility, "userInfoAbility");
        this.a = userInfoAbility;
        this.b = "UserInfoDataSource";
        this.c = new CompositeDisposable();
    }

    public final void LIZ(IFollowPair iFollowPair) {
        IRoom room;
        boolean z;
        if (!this.a.isViewValid() || iFollowPair == null || (room = this.a.getRoom()) == null) {
            return;
        }
        DataCenter dataCenter = this.a.getDataCenter();
        InterfaceC1612480rxD interfaceC1612480rxDLIZ = this.a.LIZ();
        IBaseUser owner = room.getOwner();
        if (owner != null) {
            owner.setFollowStatus(iFollowPair.getFollowStatus());
        }
        if (iFollowPair.getFollowStatus() != 0) {
            z = true;
        } else {
            z = false;
        }
        dataCenter.lambda$put$1("data_is_followed", Boolean.valueOf(z));
        if (iFollowPair.getFollowStatus() == 0) {
            ElementMiddleVM elementMiddleVMNg0 = interfaceC1612480rxDLIZ.ng0();
            InterfaceC1697506e2 interfaceC1697506e2 = new InterfaceC1697506e2() { // from class: X.06e0
            };
            elementMiddleVMNg0.getClass();
            elementMiddleVMNg0.cl1(interfaceC1697506e2);
            this.e = false;
            return;
        }
        if (!this.e) {
            ElementMiddleVM elementMiddleVMNg02 = interfaceC1612480rxDLIZ.ng0();
            InterfaceC1697506e2 interfaceC1697506e22 = new InterfaceC1697506e2() { // from class: X.06e1
            };
            elementMiddleVMNg02.getClass();
            elementMiddleVMNg02.cl1(interfaceC1697506e22);
            this.e = true;
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        LiveLoginEvent liveLoginEvent;
        IRoom room;
        DataCenter dataCenter;
        InterfaceC1695206df userService;
        String idString;
        Single<C1430760nE7<IBaseUser, UserExtra>> singleObserveOn;
        Single<R> map;
        Disposable disposableSubscribe;
        KVData kVData = (KVData) obj;
        if (this.a.isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            if (key.hashCode() == 506917167 && key.equals("data_login_event") && (liveLoginEvent = (LiveLoginEvent) kVData.getData()) != null && (room = this.a.getRoom()) != null && (dataCenter = this.a.getDataCenter()) != null && liveLoginEvent.success && (userService = ((INavigationProxyService) ServiceManager.LJIIJ(INavigationProxyService.class)).getUserService()) != null) {
                IBaseUser owner = room.getOwner();
                if (owner == null || (idString = owner.getIdString()) == null) {
                    idString = "0";
                }
                Single<C1430760nE7<IBaseUser, UserExtra>> singleLLILZ = userService.LLILZ(idString);
                if (singleLLILZ != null && (singleObserveOn = singleLLILZ.observeOn(AndroidSchedulers.mainThread())) != null && (map = singleObserveOn.map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(58), 7))) != 0 && (disposableSubscribe = map.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, dataCenter, 18), 62), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(59), 62))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.c);
                }
            }
        }
    }

    public final void LIZJ(boolean z) {
        FragmentActivity fragmentActivity;
        IBaseUser owner;
        Object obj;
        LiveMode streamType;
        String str;
        Object obj2;
        Long currentGameId;
        String currentGameName;
        String linkAnchorCount;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        InterfaceC1697006dx audienceGameContext;
        InterfaceC1697006dx audienceGameContext2;
        RechargeCurrentCacheData currentRechargeCacheDataObject;
        String idString;
        String idString2;
        if (!this.a.isViewValid()) {
            return;
        }
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
        if (!iMiddlewareUserCenterUser.isLogin()) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", "live_detail");
            bundle.putString("action_type", "follow");
            bundle.putString("source", "live");
            bundle.putString("v1_source", "follow");
            this.g = true;
            Context context = this.a.getContext();
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(CoreSettingUtil.getLoginPromptForFollow());
            builder.setImageUrl(CoreSettingUtil.getLoginImageForFollow());
            builder.setEnterFrom("live_detail");
            builder.setActionType("follow");
            builder.setSource("live");
            builder.setFromType(1);
            iMiddlewareUserCenterUser.login(context, builder.build()).subscribe(new LiveEmptyObserver());
            return;
        }
        Context context2 = this.a.getContext();
        if (context2 == null) {
            return;
        }
        if (context2 instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context2;
            if (fragmentActivity != null) {
                ((IMiddlewareHostApp) ServiceManager.LJIIJ(IMiddlewareHostApp.class)).checkAndShowGuide(fragmentActivity, "live", ((ContextThemeWrapper) context2).getResources().getString(R.string.__res_0x7f115365));
            }
        } else {
            fragmentActivity = null;
        }
        IRoom room = this.a.getRoom();
        if (room == null || (owner = room.getOwner()) == null) {
            return;
        }
        if (z) {
            C1696806dv c1696806dv = this.i;
            if (c1696806dv != null) {
                IRoom iRoom = c1696806dv.LIZIZ;
                if (DouPlusUtil.LIZJ(c1696806dv.LIZ) && iRoom != null && iRoom.getOwner() != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        IBaseUser owner2 = iRoom.getOwner();
                        if (owner2 != null) {
                            idString2 = owner2.getIdString();
                        } else {
                            idString2 = null;
                        }
                        jSONObject.put("anchor_id", String.valueOf(idString2));
                        jSONObject.put("room_id", String.valueOf(iRoom.getId()));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.ut.use27", "ldouplu1owanfol", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e(c1696806dv.LIZJ, "logDouPlusOnWannaFollow", e);
                    }
                    ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                    Mob.Extra extraObtain = Mob.Extra.obtain();
                    extraObtain.putAdExtra(jSONObject);
                    extraObtain.putAll(DouPlusUtil.LJ(c1696806dv.LIZ));
                    iLiveDouPlusService.logEvent(true, "live_ad", "follow", extraObtain.map());
                }
                if (DouPlusUtil.LIZLLL(c1696806dv.LIZ) && iRoom != null && iRoom.getOwner() != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        IBaseUser owner3 = iRoom.getOwner();
                        if (owner3 != null) {
                            idString = owner3.getIdString();
                        } else {
                            idString = null;
                        }
                        jSONObject2.put("anchor_id", String.valueOf(idString));
                        jSONObject2.put("room_id", String.valueOf(iRoom.getId()));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.l.r.nav.use1.ut.use27", "ldouplu1owanfol", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e(c1696806dv.LIZJ, "logDouPlusOnWannaFollow", e2);
                    }
                    ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                    Mob.Extra extraObtain2 = Mob.Extra.obtain();
                    extraObtain2.putAdExtra(jSONObject2);
                    extraObtain2.putAll(DouPlusUtil.LJFF(c1696806dv.LIZ));
                    iLiveDouPlusService2.logEvent(true, "live_ad", "follow", extraObtain2.map());
                    LiveAdTrackUtil.trackAutoEnterAdClickEvent(c1696806dv.LIZ, jSONObject2);
                }
            }
            FollowWithVerifyParams.BuilderForKt builderForKt = new FollowWithVerifyParams.BuilderForKt();
            builderForKt.setUserId(owner.getIdString());
            FollowWithVerifyParams.BuilderForKt builderForKt2 = builderForKt;
            builderForKt2.setRequestId(room.getRequestId());
            builderForKt2.setEnterLiveSource(this.h);
            builderForKt2.setFromLabel("live");
            builderForKt2.setRoomId(room.getId());
            builderForKt2.setRoomLabels(room.getLabels());
            FollowWithVerifyParams.BuilderForKt builderForKt3 = builderForKt2;
            builderForKt3.setActivity(fragmentActivity);
            FollowWithVerifyParams.BuilderForKt builderForKt4 = builderForKt3;
            builderForKt4.setPage("live_detail");
            FollowWithVerifyParams.BuilderForKt builderForKt5 = builderForKt4;
            builderForKt5.setScene("follow");
            builderForKt5.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.FANS_CLUB_MESSAGE));
            RxUtilKt.LIZIZ(iMiddlewareUserCenterUser.followWithRobotVerify(builderForKt5.build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(context2, this, 19), 62), new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, context2, 20), 62)), this.c);
        }
        InterfaceC1697106dy rechargeServiceExternal = ((INavigationProxyService) ServiceManager.LJIIJ(INavigationProxyService.class)).getRechargeServiceExternal();
        if (rechargeServiceExternal != null && (currentRechargeCacheDataObject = rechargeServiceExternal.getCurrentRechargeCacheDataObject()) != null) {
            currentRechargeCacheDataObject.setFollowed(true);
        }
        if (z) {
            try {
                IRoom room2 = this.a.getRoom();
                HashMap map = new HashMap();
                map.put("growth_deepevent", ProfileManager.VERSION);
                if (!((IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class)).isPlayingGame()) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                map.put("is_gaming", obj);
                if (room2 != null) {
                    streamType = room2.getStreamType();
                } else {
                    streamType = null;
                }
                map.put("live_type", C0C7G.LIZ(streamType));
                map.putAll(C0C7G.LIZIZ(room2));
                if (room2 == null || room2.getAutoCover() != 0) {
                    if (room2 != null && room2.getAutoCover() == 1) {
                        str = "autocover";
                    } else {
                        str = "other";
                    }
                    map.put("cover_type", str);
                }
                if (!LiveInfraPluginProperties.LIVE_IS_CLEAR_SCREEN_OPTIMIZE.LIZ().booleanValue()) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                map.put("is_screen_clear", obj2);
                INavigationProxyService iNavigationProxyService = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class);
                if (iNavigationProxyService != null && (audienceGameContext2 = iNavigationProxyService.getAudienceGameContext()) != null) {
                    currentGameId = audienceGameContext2.getCurrentGameId();
                } else {
                    currentGameId = null;
                }
                INavigationProxyService iNavigationProxyService2 = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class);
                if (iNavigationProxyService2 != null && (audienceGameContext = iNavigationProxyService2.getAudienceGameContext()) != null) {
                    currentGameName = audienceGameContext.getCurrentGameName();
                } else {
                    currentGameName = null;
                }
                if (currentGameId != null && currentGameName != null) {
                    map.put("game_id", currentGameId.toString());
                    map.put("game_name", currentGameName);
                }
                map.put("connection_type", ((IMiddlewareBaseInteractService) ServiceManager.LJIIJ(IMiddlewareBaseInteractService.class)).getLinkConnectionType());
                InterfaceC1694406dX linkServiceExternal = ((INavigationProxyService) ServiceManager.LJIIJ(INavigationProxyService.class)).getLinkServiceExternal();
                if (linkServiceExternal == null || (linkAnchorCount = linkServiceExternal.getLinkAnchorCount()) == null) {
                    linkAnchorCount = "";
                }
                map.put("anchor_cnt", linkAnchorCount);
                InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, this.a.getDataCenter());
                if (interfaceC1591810rPsLJFF == null || (interfaceC1162204ZtLJI = interfaceC1591810rPsLJFF.LJI()) == null || !interfaceC1162204ZtLJI.getValue().booleanValue()) {
                    interfaceC1591810rPsLJFF = null;
                }
                map.put("if_clear_mode", ProfileManager.VERSION);
                if (interfaceC1591810rPsLJFF == null) {
                    map.put("if_clear_mode", "0");
                }
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                C274780Aj3 c274780Aj3 = new C274780Aj3();
                c274780Aj3.LIZ = "live_interact";
                c274780Aj3.LIZIZ = "live_detail";
                middlewareLiveLoggerInst.sendLog("livesdk_follow", map, LiveShareLog.class, new FollowLog("live", owner.getIdString(), 1), c274780Aj3, IRoom.class, RecommendSourceLog.class, LiveAdLog.inst(), LiveEndPageLog.class);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.l.r.nav.use1.mvi4.use73", "log17owanfol", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
