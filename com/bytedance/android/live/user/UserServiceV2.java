package com.bytedance.android.live.user;

import X.C04YF;
import X.C06FY;
import X.C079X;
import X.C07A5;
import X.C07AE;
import X.C07AJ;
import X.C07AK;
import X.C07AO;
import X.C07AU;
import X.C1430760nE7;
import X.C1627510sLS;
import X.C183P;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.user.UserServiceWidget;
import com.bytedance.android.live.user.api.IUserServiceV2;
import com.bytedance.android.live.user.api.UserSetting;
import com.bytedance.android.live.user.api.event.UpdateUserReason;
import com.bytedance.android.live.user.monitor.DataType;
import com.bytedance.android.live.user.processer.UserCacheHolder;
import com.bytedance.android.live.user.processer.UserRequester;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class UserServiceV2 implements IUserServiceV2 {
    public static final C07AO Companion = new Object() { // from class: X.07AO
    };
    public final C07AU userCacheHolder;
    public final C07AK userRequester;

    private final Observable<? extends IBaseUser> observeCurrentUser() {
        return this.userCacheHolder.observeCurrentUser();
    }

    @Override // com.bytedance.android.live.user.api.IUserServiceV2
    public LayerDescriptor<? extends LayerContext> getUserServiceWidgetDescriptor() {
        ALogger.i("UserServiceV2", "call getUserServiceWidgetDescriptor");
        return new C06FY<MiddlewareBaseLayerContext>() { // from class: X.06Ee
            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return UserServiceWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return UserSetting.LIZIZ();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double anchorPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 0.1d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double audienceLandscapePriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 0.1d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double audiencePortraitPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 0.1d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                layerContext2.getElementList().getClass();
                return MiddlewareBaseLayerContext.MiddlewareElements.LLJJJIL;
            }
        };
    }

    public UserServiceV2() {
        UserCacheHolder userCacheHolder = new UserCacheHolder();
        this.userCacheHolder = userCacheHolder;
        this.userRequester = new UserRequester(userCacheHolder);
        ALogger.i("UserServiceV2", "UserServiceV2 register");
        ServiceManager.registerService(IUserServiceV2.class, this);
    }

    @Override // com.bytedance.android.live.user.api.IUserServiceV2
    public IRoom getRoomFromStaticRoomContext() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null || (room = roomDataContext.getRoom()) == null) {
            return null;
        }
        return room.getValue();
    }

    private final String getSecUserId(String str) {
        return this.userCacheHolder.getSecUserId(str);
    }

    private final Observable<? extends IBaseUser> observeUser(String str) {
        return this.userCacheHolder.observeUser(str);
    }

    private final Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithId(String str) {
        return this.userRequester.LLILZ(str);
    }

    private final Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithIdExt(String str) {
        return this.userRequester.queryUserWithIdExt(str);
    }

    private final Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithParamsMap(HashMap<String, ? extends String> map) {
        return this.userRequester.queryUserWithParamsMap(map);
    }

    private final Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithParamsMapExt(HashMap<String, ? extends String> map) {
        return this.userRequester.queryUserWithParamsMapExt(map);
    }

    @Override // com.bytedance.android.live.user.api.IUserServiceV2
    public C07A5 getUserContext(long j) {
        InterfaceC1702406ep<C07A5> interfaceC1702406epEn1;
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(j, null);
        if (middlewareRoomContextLIZ == null || (interfaceC1702406epEn1 = middlewareRoomContextLIZ.en1()) == null) {
            return null;
        }
        return interfaceC1702406epEn1.getValue();
    }

    @Override // com.bytedance.android.live.user.api.IUserServiceV2
    public C07A5 getUserContext(DataCenter dataCenter) {
        InterfaceC1702406ep<C07A5> interfaceC1702406epEn1;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
        if (middlewareRoomContextLIZ != null && (interfaceC1702406epEn1 = middlewareRoomContextLIZ.en1()) != null) {
            return interfaceC1702406epEn1.getValue();
        }
        return null;
    }

    private final Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithParamsMapWithHeaders(HashMap<String, ? extends String> map, Map<String, String> map2) {
        return this.userRequester.LIZ(map, map2);
    }

    private final Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithSecUid(String str, String str2) {
        return this.userRequester.LLILZIL(str, str2);
    }

    @Override // com.bytedance.android.live.user.api.IUserServiceV2
    public C07A5 createUserContext(DataCenter dataCenter, C1627510sLS roomContext) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        ALogger.i("UserServiceV2", "call createUserContext ");
        C07AK userRequester = this.userRequester;
        Intrinsics.checkNotNullParameter(userRequester, "userRequester");
        return new UserContext(dataCenter, (MiddlewareRoomContext) roomContext, userRequester);
    }

    @Override // com.bytedance.android.live.user.api.IUserServiceV2
    public Single<? extends IBaseUser> updateCurrentUser(DataCenter dataCenter, String callFrom) {
        C07A5 c07a5LIZ;
        boolean z;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Single<? extends IBaseUser> singleUpdateCurrentUser;
        String currentUserIdStr;
        String secUid;
        String idStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        Single<C1430760nE7<IBaseUser, UserExtra>> singleLIZIZ;
        Single<R> map;
        Single singleDoOnSuccess;
        Single<? extends IBaseUser> singleDoOnError;
        IMiddlewareUserCenter iMiddlewareUserCenterUser3;
        IMiddlewareUserCenter iMiddlewareUserCenterUser4;
        IBaseUser currentUser;
        IMiddlewareUserCenter iMiddlewareUserCenterUser5;
        Intrinsics.checkNotNullParameter(callFrom, "callFrom");
        String secUserId = null;
        if (dataCenter != null) {
            c07a5LIZ = C079X.LIZ(dataCenter);
        } else {
            Object objLJFF = C183P.LJFF(C07A5.class);
            if (objLJFF instanceof C07A5) {
                c07a5LIZ = (C07A5) objLJFF;
            } else {
                c07a5LIZ = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get IUserContext, Static, isNull = ");
            if (c07a5LIZ == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            ALogger.i("UserCtx", StringBuilderCache.release(sb));
        }
        if (c07a5LIZ != null) {
            UserContext userContextLIZ = C07AE.LIZ(c07a5LIZ);
            if (userContextLIZ != null) {
                C07AJ c07ajLIZLLL = userContextLIZ.Zk1().LIZLLL(UpdateUserReason.BIZ_UPDATE_USER, userContextLIZ.c.getRoom().getValue());
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                String str = "";
                if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser5 = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser5.getCurrentUserIdStr()) == null) {
                    currentUserIdStr = "";
                }
                Room room = DataCenterExtensionsKt.room(userContextLIZ.b);
                Object obj = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.live.user.UserContext$requestAndUpdateUser$requestTag$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                }).second;
                HashMap map2 = new HashMap();
                map2.put("target_uid", currentUserIdStr);
                IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService2 == null || (iMiddlewareUserCenterUser4 = iMiddlewareUserService2.user()) == null || (currentUser = iMiddlewareUserCenterUser4.getCurrentUser()) == null || (secUid = currentUser.getSecUid()) == null) {
                    secUid = "";
                }
                map2.put("sec_target_uid", secUid);
                map2.put("packed_level", "2");
                map2.put("request_from", "admin");
                map2.put("source", ProfileManager.VERSION);
                map2.put("current_room_id", String.valueOf(room.getId()));
                User owner = room.getOwner();
                if (owner != null) {
                    idStr = owner.getIdStr();
                    if (idStr != null) {
                        str = idStr;
                    }
                } else {
                    idStr = null;
                }
                map2.put("anchor_id", str);
                if (idStr != null) {
                    IMiddlewareUserService iMiddlewareUserService3 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                    if (iMiddlewareUserService3 != null && (iMiddlewareUserCenterUser3 = iMiddlewareUserService3.user()) != null) {
                        secUserId = iMiddlewareUserCenterUser3.getSecUserId(idStr);
                    }
                    map2.put("sec_anchor_id", secUserId);
                }
                map2.put("client_call_from", callFrom);
                DataType dataType = DataType.Request;
                Intrinsics.checkNotNullParameter(dataType, "dataType");
                c07ajLIZLLL.LIZIZ(dataType, "placeholder");
                c07ajLIZLLL.LIZIZ(DataType.CallFrom, callFrom);
                IMiddlewareUserService iMiddlewareUserService4 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService4 != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService4.user()) != null && (singleLIZIZ = iMiddlewareUserCenterUser2.LIZIZ(map2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("x-tt-request-tag", obj)))) != null && (map = singleLIZIZ.map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(65), 8))) != 0 && (singleDoOnSuccess = map.doOnSuccess(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(c07ajLIZLLL, userContextLIZ, 22), 69))) != null && (singleDoOnError = singleDoOnSuccess.doOnError(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(c07ajLIZLLL, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 69))) != null) {
                    return singleDoOnError;
                }
            }
            Single<? extends IBaseUser> singleError = Single.error(new Exception("UserContext is null"));
            Intrinsics.checkNotNullExpressionValue(singleError, "error(...)");
            return singleError;
        }
        IMiddlewareUserService iMiddlewareUserService5 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService5 != null && (iMiddlewareUserCenterUser = iMiddlewareUserService5.user()) != null && (singleUpdateCurrentUser = iMiddlewareUserCenterUser.updateCurrentUser()) != null) {
            return singleUpdateCurrentUser;
        }
        Single<? extends IBaseUser> singleError2 = Single.error(new Exception("userService is null"));
        Intrinsics.checkNotNullExpressionValue(singleError2, "error(...)");
        return singleError2;
    }
}
