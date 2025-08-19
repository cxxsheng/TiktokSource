package com.bytedance.android.live.user;

import X.AnonymousClass0638;
import X.C04OP;
import X.C063P;
import X.C07A5;
import X.C07AE;
import X.C07AJ;
import X.C1430760nE7;
import X.C1560105wy;
import X.C1633706Lc;
import X.C1647920ssN;
import X.C1783506ru;
import X.C1783606rv;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.user.api.IUserServiceV2;
import com.bytedance.android.live.user.api.event.UpdateUserReason;
import com.bytedance.android.live.user.monitor.DataType;
import com.bytedance.android.live.user.monitor.EndType;
import com.bytedance.android.live.user.monitor.UserMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveLoginEvent;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS17S0310000_3;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class UserServiceWidget extends MiddlewareRoomRecyclableWidget implements Observer<KVData>, OnMessageListener {
    public final CompositeDisposable a = new CompositeDisposable();
    public IMessageManager b;
    public C1560105wy c;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final User Kg() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            return (User) dataCenter.get("data_user_in_room");
        }
        return null;
    }

    public final UserMonitor Lg() {
        UserContext userContextJg = Jg();
        if (userContextJg != null) {
            return userContextJg.Zk1();
        }
        return null;
    }

    public final Room getRoom() {
        Room room;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || (room = DataCenterExtensionsKt.room(dataCenter)) == null) {
            return DataCenterExtensionsKt.LIZ;
        }
        return room;
    }

    public final String Ig() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            return "";
        }
        return currentUserIdStr;
    }

    public final boolean th() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            return iMiddlewareUserCenterUser.isLogin();
        }
        return false;
    }

    public final UserContext Jg() {
        C07A5 userContext;
        boolean z;
        Room room = getRoom();
        Intrinsics.checkNotNullParameter(room, "room");
        IUserServiceV2 iUserServiceV2 = (IUserServiceV2) ServiceManager.getService(IUserServiceV2.class);
        if (iUserServiceV2 != null) {
            userContext = iUserServiceV2.getUserContext(room.getRoomId());
        } else {
            userContext = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get IUserContext, Room, isNull = ");
        if (userContext == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALogger.i("UserCtx", StringBuilderCache.release(sb));
        if (userContext == null) {
            return null;
        }
        return C07AE.LIZ(userContext);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        IMessageManager iMessageManager;
        if (Lg() != null) {
            UserMonitor.LIZ("UserServiceWidget onUnload");
        }
        C1633706Lc.LIZLLL(this);
        C063P.LIZLLL(getComponentContext(), C07A5.class);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        IMessageManager iMessageManager2 = this.b;
        if (iMessageManager2 != null) {
            iMessageManager2.removeMessageListener(this);
        }
        C1560105wy c1560105wy = this.c;
        if (c1560105wy != null && (iMessageManager = this.b) != null) {
            iMessageManager.removeMessageListener(c1560105wy);
        }
        this.c = null;
        this.b = null;
        this.a.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        if (Lg() != null) {
            UserMonitor.LIZ("UserServiceWidget onInit");
        }
    }

    public final void onEvent(C1647920ssN event) {
        C07AJ c07ajLIZLLL;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Lg() != null) {
            UserMonitor.LIZ("call onEvent(RechargeDialogPaySuccessEvent)");
        }
        int i = event.LIZ;
        User userKg = Kg();
        if (userKg != null) {
            userKg.setPayScores(userKg.getPayScores() + i);
            userKg.setNeverRecharge(false);
            UserContext userContextJg = Jg();
            if (userContextJg != null) {
                UpdateUserReason updateUserReason = UpdateUserReason.RECHARGE_PAY_SUCCESS;
                UserMonitor userMonitorLg = Lg();
                if (userMonitorLg != null) {
                    c07ajLIZLLL = userMonitorLg.LIZLLL(updateUserReason, getRoom());
                } else {
                    c07ajLIZLLL = null;
                }
                userContextJg.al1(userKg, updateUserReason, c07ajLIZLLL, false);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            C07AJ c07ajLIZLLL = null;
            if (iHashCode != -1836833765) {
                if (iHashCode == 506917167 && key.equals("data_login_event")) {
                    LiveLoginEvent liveLoginEvent = (LiveLoginEvent) kVData.getData();
                    UserMonitor userMonitorLg = Lg();
                    if (userMonitorLg != null) {
                        c07ajLIZLLL = userMonitorLg.LIZLLL(UpdateUserReason.ON_USER_LOGIN, getRoom());
                    }
                    if (liveLoginEvent != null && liveLoginEvent.success) {
                        if (c07ajLIZLLL != null) {
                            c07ajLIZLLL.LIZIZ(DataType.IsLogin, Boolean.TRUE);
                        }
                        if (Lg() != null) {
                            UserMonitor.LIZ("call onUserLogin");
                        }
                        xh(UpdateUserReason.ON_USER_LOGIN, c07ajLIZLLL, false);
                        return;
                    }
                    if (c07ajLIZLLL == null) {
                        return;
                    }
                    c07ajLIZLLL.LIZIZ(DataType.IsLogin, Boolean.FALSE);
                    c07ajLIZLLL.LIZ(EndType.NoLogin);
                    return;
                }
                return;
            }
            if (!key.equals("cmd_widget_loaded")) {
                return;
            }
            UserMonitor userMonitorLg2 = Lg();
            if (userMonitorLg2 != null) {
                c07ajLIZLLL = userMonitorLg2.LIZLLL(UpdateUserReason.ENTER_ROOM_UPDATE, getRoom());
            }
            Object data = kVData.getData();
            if ((data instanceof C04OP) && ((C04OP) data).LIZ) {
                if (c07ajLIZLLL == null) {
                    return;
                }
                c07ajLIZLLL.LIZ(EndType.IsFromCameraChange);
            } else {
                if (th()) {
                    if (c07ajLIZLLL != null) {
                        c07ajLIZLLL.LIZIZ(DataType.IsLogin, Boolean.TRUE);
                    }
                    if (Lg() != null) {
                        UserMonitor.LIZ("call onWidgetLoaded");
                    }
                    xh(UpdateUserReason.ENTER_ROOM_UPDATE, c07ajLIZLLL, false);
                    return;
                }
                if (c07ajLIZLLL == null) {
                    return;
                }
                c07ajLIZLLL.LIZIZ(DataType.IsLogin, Boolean.FALSE);
                c07ajLIZLLL.LIZ.getClass();
                UserMonitor.LIZ("user is not login");
                c07ajLIZLLL.LIZ(EndType.NoLogin);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        IMessageManager iMessageManager;
        UserContext userContextJg;
        C1633706Lc.LIZJ(this);
        if (Lg() != null) {
            UserMonitor.LIZ("UserServiceWidget onLoad");
        }
        DataCenter dataCenter = this.dataCenter;
        C1560105wy c1560105wy = null;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager");
        } else {
            iMessageManager = null;
        }
        this.b = iMessageManager;
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("cmd_widget_loaded", this);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.observe("data_login_event", this);
        }
        IMessageManager iMessageManager2 = this.b;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.USER_STATS.getWsMethod(), this);
        }
        IMessageManager iMessageManager3 = this.b;
        if (iMessageManager3 != null) {
            String wsMethod = MessageType.MEMBER.getWsMethod();
            Intrinsics.checkNotNullExpressionValue(wsMethod, "<get-wsMethod>(...)");
            final Set setEmptySet = SetsKt__SetsKt.emptySet();
            final Set of = SetsKt__SetsJVMKt.setOf(wsMethod);
            AnonymousClass0638 anonymousClass0638 = new AnonymousClass0638(setEmptySet, of) { // from class: X.05wy
                @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                public final void onMessage(IMessage iMessage) {
                    OnMessageListener onMessageListener = this;
                    if (onMessageListener != null) {
                        onMessageListener.onMessage(iMessage);
                    }
                }
            };
            c1560105wy = anonymousClass0638;
            if (iMessageManager3 instanceof IReplayMessageManager) {
                IReplayMessageManager iReplayMessageManager = (IReplayMessageManager) iMessageManager3;
                c1560105wy = anonymousClass0638;
                if (iReplayMessageManager != null) {
                    iReplayMessageManager.LJI(anonymousClass0638);
                    c1560105wy = anonymousClass0638;
                }
            }
        }
        this.c = c1560105wy;
        IMessageManager iMessageManager4 = this.b;
        if (iMessageManager4 != null) {
            iMessageManager4.addMessageListener(MessageType.ADMIN_PRIVILEGE_CHANGE.getWsMethod(), this);
        }
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1647920ssN.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 70)), this.a);
        if (C063P.LIZIZ(getComponentContext()) && (userContextJg = Jg()) != null) {
            C063P.LIZJ(getComponentContext(), C07A5.class, userContextJg);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:335:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:336:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0156  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r25) {
        /*
            Method dump skipped, instructions count: 1498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.user.UserServiceWidget.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    public final void wh(boolean z, C07AJ c07aj) {
        int i;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IBaseUser currentUser;
        IUserAttr userAttr;
        if (Lg() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call onUserBanStateChanged, isBan=");
            sb.append(z);
            UserMonitor.LIZ(StringBuilderCache.release(sb));
        }
        if (c07aj != null) {
            c07aj.LIZIZ(DataType.MsgIsBan, Boolean.valueOf(z));
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) != null && currentUser.getUserAttr() != null && (userAttr = currentUser.getUserAttr()) != null) {
            userAttr.setMuted(z);
        }
        User userKg = Kg();
        if (userKg == null) {
            xh(UpdateUserReason.BAN_STATE_CHANGE, c07aj, false);
            return;
        }
        if (userKg.getUserAttr() == null) {
            userKg.setUserAttr(new UserAttr());
        }
        userKg.getUserAttr().setMuted(z);
        if (z) {
            i = R.string.__res_0x7f11a496;
        } else {
            i = R.string.__res_0x7f11a493;
        }
        ToastUtil.centerToast(i);
        UserContext userContextJg = Jg();
        if (userContextJg != null) {
            userContextJg.al1(userKg, UpdateUserReason.BAN_STATE_CHANGE, c07aj, false);
        }
    }

    public final void vh(boolean z, C07AJ c07aj) {
        Map<String, String> mapMutableMapOf;
        String str;
        List<Integer> list;
        String str2;
        if (Lg() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call onAdminPromptChange, prompt=");
            sb.append(z);
            UserMonitor.LIZ(StringBuilderCache.release(sb));
        }
        if (c07aj != null) {
            c07aj.LIZIZ(DataType.MsgIsPrompt, Boolean.valueOf(z));
        }
        User userKg = Kg();
        if (userKg == null) {
            xh(UpdateUserReason.ADMIN_PROMPT_CHANGE, c07aj, false);
            return;
        }
        MiddlewareRoomContext middlewareRoomContext = getMiddlewareRoomContext();
        if (middlewareRoomContext == null) {
            mapMutableMapOf = new LinkedHashMap<>();
        } else {
            String ownerUserIdString = middlewareRoomContext.getRoom().getValue().getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("anchor_id", ownerUserIdString);
            String idStr = middlewareRoomContext.getRoom().getValue().getIdStr();
            if (idStr == null) {
                idStr = "";
            }
            pairArr[1] = TuplesKt.to("room_id", idStr);
            mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            String idString = userKg.getIdString();
            if (idString != null && !Intrinsics.areEqual(ownerUserIdString, idString)) {
                UserAttr userAttr = userKg.getUserAttr();
                if (userAttr != null && (list = userAttr.adminPrivileges) != null && list.contains(3)) {
                    str = "manager";
                } else {
                    str = "audience";
                }
                mapMutableMapOf.put("prompter_type", str);
                mapMutableMapOf.put("user_id", idString);
                mapMutableMapOf.put("to_user_id", idString);
            }
        }
        if (z) {
            str2 = "add";
        } else {
            str2 = "delete";
        }
        mapMutableMapOf.put("action_type", str2);
        MiddlewareLiveLogger.inst().sendLogAsync("livesdk_prompter_privilege_message_show", mapMutableMapOf, new Object[0]);
        if (userKg.getUserAttr() == null) {
            userKg.setUserAttr(new UserAttr());
        }
        List arrayList = userKg.getUserAttr().adminPrivileges;
        if (arrayList == null) {
            arrayList = new ArrayList();
            userKg.getUserAttr().adminPrivileges = arrayList;
        }
        if (z) {
            if (!arrayList.contains(2)) {
                arrayList.add(2);
            }
        } else if (arrayList.contains(2)) {
            arrayList.removeAll(Collections.singletonList(2));
        }
        UserContext userContextJg = Jg();
        if (userContextJg != null) {
            userContextJg.al1(userKg, UpdateUserReason.ADMIN_PROMPT_CHANGE, c07aj, false);
        }
    }

    public final void uh(boolean z, C07AJ c07aj, String str) {
        IMiddlewareRoomService iMiddlewareRoomService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        if (Lg() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call onAdminChanged, admin = ");
            sb.append(z);
            UserMonitor.LIZ(StringBuilderCache.release(sb));
        }
        if (c07aj != null) {
            c07aj.LIZIZ(DataType.MsgIsAdmin, Boolean.valueOf(z));
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            iMiddlewareUserCenterUser.setRoomAttrsAdminFlag(z ? 1 : 0);
        }
        User userKg = Kg();
        if (userKg == null) {
            xh(UpdateUserReason.ADMIN_CHANGE, c07aj, false);
            return;
        }
        C1783506ru.d.getClass();
        if (C1783606rv.LIZ()) {
            if ((!TextUtils.isEmpty(str)) && str != null) {
                ToastUtil.centerToast(str);
            }
            xh(UpdateUserReason.ADMIN_CHANGE, c07aj, false);
            ManageRoomButtonHelper.LIZ.getClass();
            ManageRoomButtonHelper.LIZIZ();
            return;
        }
        if (userKg.getUserAttr() == null) {
            userKg.setUserAttr(new UserAttr());
        }
        userKg.getUserAttr().setAdmin(z);
        UserContext userContextJg = Jg();
        if (userContextJg != null) {
            userContextJg.al1(userKg, UpdateUserReason.ADMIN_CHANGE, c07aj, false);
        }
        if ((!TextUtils.isEmpty(str)) && str != null) {
            ToastUtil.centerToast(str);
        }
        if (z && (iMiddlewareRoomService = (IMiddlewareRoomService) ServiceManager.getService(IMiddlewareRoomService.class)) != null) {
            iMiddlewareRoomService.showRecordTipDialog();
        }
    }

    public final void xh(UpdateUserReason updateUserReason, C07AJ c07aj, boolean z) {
        String secUid;
        String idStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Single<C1430760nE7<IBaseUser, UserExtra>> singleQueryUserWithParamsMap;
        Single<C1430760nE7<IBaseUser, UserExtra>> singleSubscribeOn;
        Single<C1430760nE7<IBaseUser, UserExtra>> singleObserveOn;
        Single<R> map;
        Disposable disposableSubscribe;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser3;
        IBaseUser currentUser;
        if (Lg() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queryUserForAttr, reason = ");
            sb.append(updateUserReason);
            UserMonitor.LIZ(StringBuilderCache.release(sb));
        }
        if (c07aj != null) {
            DataType dataType = DataType.Request;
            Intrinsics.checkNotNullParameter(dataType, "dataType");
            c07aj.LIZIZ(dataType, "placeholder");
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        Room room = DataCenterExtensionsKt.room(dataCenter);
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("target_uid", Ig());
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        String str = "";
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser3 = iMiddlewareUserService.user()) == null || (currentUser = iMiddlewareUserCenterUser3.getCurrentUser()) == null || (secUid = currentUser.getSecUid()) == null) {
            secUid = "";
        }
        map2.put("sec_target_uid", secUid);
        map2.put("packed_level", "2");
        map2.put("request_from", "admin");
        map2.put("source", ProfileManager.VERSION);
        map2.put("current_room_id", String.valueOf(room.getId()));
        User owner = room.getOwner();
        String secUserId = null;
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
            IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService2.user()) != null) {
                secUserId = iMiddlewareUserCenterUser2.getSecUserId(idStr);
            }
            map2.put("sec_anchor_id", secUserId);
        }
        map2.put("client_call_from", updateUserReason.getReason());
        IMiddlewareUserService iMiddlewareUserService3 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService3 != null && (iMiddlewareUserCenterUser = iMiddlewareUserService3.user()) != null && (singleQueryUserWithParamsMap = iMiddlewareUserCenterUser.queryUserWithParamsMap(map2)) != null && (singleSubscribeOn = singleQueryUserWithParamsMap.subscribeOn(Schedulers.io())) != null && (singleObserveOn = singleSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (map = singleObserveOn.map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(67), 9))) != 0 && (disposableSubscribe = map.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS17S0310000_3(c07aj, this, updateUserReason, z, 0), 71), new AConsumerS91S0100000_3((Function1) new ALambdaS226S0300000_3(c07aj, this, updateUserReason, 5), 71))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
        }
    }
}
