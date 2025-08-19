package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.helper;

import X.C04YG;
import X.C07J1;
import X.C1635900sYz;
import X.C1713006gX;
import X.C1783506ru;
import X.C1783606rv;
import X.C289910BHu;
import X.InterfaceC1162204Zt;
import X.InterfaceC1584170rDY;
import X.InterfaceC1635730sYi;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ManageRoomButtonHelper {
    public static final ManageRoomButtonHelper LIZ = new ManageRoomButtonHelper();
    public static final Map<Integer, ToolbarButton> LIZIZ;

    static {
        LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
        LiveRoomPermission liveRoomPermission2 = LiveRoomPermission.LJII;
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(2, ToolbarButton.PROMPT), TuplesKt.to(Integer.valueOf(LiveRoomPermission.LJIILIIL.LIZ), ToolbarButton.WISH_LIST), TuplesKt.to(Integer.valueOf(LiveRoomPermission.LJIILJJIL.LIZ), ToolbarButton.VOTE));
    }

    public static void LIZ() {
        long id;
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCZ0;
        InterfaceC1162204Zt<Room> room;
        Room value;
        String idString = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            id = value.getId();
        } else {
            id = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(idString);
        sb.append(id);
        String strRelease = StringBuilderCache.release(sb);
        PluginProperty<Map<String, String>> pluginProperty = InterfaceC1584170rDY.LJII;
        Map<String, String> mapLIZ = pluginProperty.LIZ();
        if (mapLIZ == null) {
            mapLIZ = new HashMap<>();
        }
        mapLIZ.put(strRelease, "");
        C289910BHu.LJ(pluginProperty, mapLIZ);
        if (C1635900sYz.LJIIIIZZ() != null && (interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ()) != null && (interfaceC1162204ZtCZ0 = interfaceC1635730sYiLJIIIIZZ.CZ0()) != null) {
            interfaceC1162204ZtCZ0.setValue(Boolean.FALSE);
        }
    }

    public static void LIZIZ() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null) {
            return;
        }
        long id = roomContextLIZLLL.getRoom().getValue().getId();
        C1713006gX.LIZLLL().getClass();
        ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).getRoomInfoByScene(id, "admin_privilege").observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(roomContextLIZLLL, 104), 416), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(418), 416));
    }

    public static void LIZJ(DataCenter dataCenter, C07J1 msg) {
        User value;
        List<Integer> listListOf;
        List arrayList;
        Object next;
        InterfaceC1162204Zt<User> user;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.LIZIZ;
        C1783506ru.d.getClass();
        C1783506ru c1783506ruLIZJ = C1783606rv.LIZJ();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (user = roomContextLIZLLL.getUser()) != null) {
            value = user.getValue();
        } else {
            value = null;
        }
        if (c1783506ruLIZJ != null && value != null) {
            if (i == 3) {
                listListOf = msg.LIZJ;
            } else {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(msg.LIZ));
            }
            Intrinsics.checkNotNullExpressionValue(listListOf, "let(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Integer num : listListOf) {
                LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
                Intrinsics.checkNotNull(num);
                LiveRoomPermission liveRoomPermissionLIZ = LiveRoomPermission.Companion.LIZ(num.intValue());
                if (liveRoomPermissionLIZ != null) {
                    arrayList2.add(liveRoomPermissionLIZ);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(Integer.valueOf(((LiveRoomPermission) it.next()).LIZ));
            }
            if (arrayList2.isEmpty()) {
                ALogger.w("LiveRoomPermission", "permission lis null");
                return;
            }
            List<LiveRoomPermission> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) c1783506ruLIZJ.Zk1().getValue());
            UserAttr userAttr = value.getUserAttr();
            if (userAttr == null || (arrayList = userAttr.adminPrivileges) == null) {
                arrayList = new ArrayList();
            }
            if (value.getUserAttr() == null) {
                value.setUserAttr(new UserAttr());
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        arrayList4 = new ArrayList(arrayList2);
                        arrayList5 = new ArrayList(arrayList3);
                        LiveRoomPermission liveRoomPermission2 = LiveRoomPermission.LJIJJ;
                        if (arrayList.contains(Integer.valueOf(liveRoomPermission2.LIZ)) && !arrayList5.contains(Integer.valueOf(liveRoomPermission2.LIZ))) {
                            LIZLLL(liveRoomPermission2.LIZ, arrayList5, arrayList4);
                        }
                        if (new SSettingKey<Boolean>() { // from class: X.079u
                            {
                                Boolean bool = Boolean.TRUE;
                            }
                        }.getValue().booleanValue()) {
                            LiveRoomPermission liveRoomPermission3 = LiveRoomPermission.LJIIIZ;
                            if (mutableList.contains(liveRoomPermission3) && !arrayList2.contains(liveRoomPermission3)) {
                                LIZ();
                            }
                        }
                    }
                } else {
                    arrayList4 = new ArrayList(CollectionsKt___CollectionsKt.subtract(mutableList, arrayList2));
                    arrayList5 = new ArrayList(CollectionsKt___CollectionsKt.subtract(arrayList, arrayList3));
                    LiveRoomPermission liveRoomPermission4 = LiveRoomPermission.LJIJJ;
                    if (arrayList3.contains(Integer.valueOf(liveRoomPermission4.LIZ))) {
                        LIZLLL(liveRoomPermission4.LIZ, arrayList5, arrayList4);
                    }
                    LIZ();
                }
            } else {
                arrayList4 = new ArrayList(CollectionsKt___CollectionsKt.union(mutableList, arrayList2));
                arrayList5 = new ArrayList(CollectionsKt___CollectionsKt.union(arrayList, arrayList3));
            }
            mutableList.clear();
            mutableList.addAll(arrayList4);
            arrayList.clear();
            arrayList.addAll(arrayList5);
            c1783506ruLIZJ.Zk1().setValue(mutableList);
            UserAttr userAttr2 = value.getUserAttr();
            if (userAttr2 != null) {
                userAttr2.adminPrivileges = arrayList;
            }
            if (i == 1 || i == 3) {
                Iterator it2 = arrayList3.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (LIZIZ.keySet().contains(Integer.valueOf(((Number) next).intValue()))) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Integer num2 = (Integer) next;
                if (num2 != null) {
                    Object obj = LIZIZ.get(Integer.valueOf(num2.intValue()));
                    if (obj != null) {
                        dataCenter.lambda$put$1("cmd_show_admin_bubble_in_more", obj);
                    }
                }
            }
            if (arrayList2.contains(LiveRoomPermission.LJIIIZ)) {
                LIZIZ();
                return;
            }
            if (arrayList2.contains(LiveRoomPermission.LJJIFFI)) {
                LIZIZ();
                return;
            }
            ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().LLILZLL(value.getUserAttr());
            dataCenter.lambda$put$1("data_user_in_room", value);
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
            Intrinsics.checkNotNull(roomContextLIZLLL2);
            roomContextLIZLLL2.getUser().setValue(value);
            ALogger.i("LiveRoomPermission", "update to " + CollectionsKt___CollectionsKt.joinToString$default(mutableList, null, null, null, 0, null, AFLambdaS355S0000000_3.get$arr$(419), 31, null));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("null, ctx: ");
        sb.append(c1783506ruLIZJ);
        sb.append(", user: ");
        sb.append(value);
        ALogger.w("LiveRoomPermission", StringBuilderCache.release(sb));
    }

    public static void LIZLLL(int i, List list, List list2) {
        if (i == LiveRoomPermission.LJIJJ.LIZ) {
            LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJIILLIIL;
            list.remove(Integer.valueOf(liveRoomPermission.LIZ));
            list2.remove(liveRoomPermission);
            LiveRoomPermission liveRoomPermission2 = LiveRoomPermission.LJIJ;
            list.remove(Integer.valueOf(liveRoomPermission2.LIZ));
            list2.remove(liveRoomPermission2);
            LiveRoomPermission liveRoomPermission3 = LiveRoomPermission.LJIIZILJ;
            list.remove(Integer.valueOf(liveRoomPermission3.LIZ));
            list2.remove(liveRoomPermission3);
            LiveRoomPermission liveRoomPermission4 = LiveRoomPermission.LJIJI;
            list.remove(Integer.valueOf(liveRoomPermission4.LIZ));
            list2.remove(liveRoomPermission4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(boolean r7, java.util.Set r8, java.util.List r9, com.bytedance.android.livesdkapi.depend.model.live.Room r10) {
        /*
            java.lang.String r0 = "target"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "permissions"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.06RT r3 = X.C1673506aA.LIZJ()
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r4 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.MANAGE
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r1 = r4.extended()
            java.lang.String r0 = "extended(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.06vH r0 = new X.06vH
            r2 = 1
            r0.<init>(r2)
            r3.LIZIZ(r1, r0)
            X.04YG r6 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r0 = 0
            r3 = 3
            r5 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r6, r5, r0, r3)
            if (r0 == 0) goto L70
            X.04Zt r0 = r0.LJJJJZI()
            if (r0 == 0) goto L70
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r3 = r0.booleanValue()
        L3e:
            com.bytedance.android.livesdk.chatroom.LiveRoomPermission r0 = com.bytedance.android.livesdk.chatroom.LiveRoomPermission.LJII
            boolean r0 = com.bytedance.android.livesdk.chatroom.LiveRoomPermission.Companion.LIZLLL(r9)
            if (r0 != 0) goto L58
            if (r7 == 0) goto L6e
            if (r10 == 0) goto L50
            java.lang.String r0 = "admin_optimize_third"
            java.lang.String r5 = r10.getAnchorAbValue(r0)
        L50:
            java.lang.String r0 = "1"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L6e
        L58:
            r0 = 1
        L59:
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LIZLLL(r8, r4, r0)
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r1 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.VOTE
            com.bytedance.android.livesdk.chatroom.LiveRoomPermission r0 = com.bytedance.android.livesdk.chatroom.LiveRoomPermission.LJIILJJIL
            boolean r0 = r9.contains(r0)
            if (r0 == 0) goto L6c
            if (r3 == 0) goto L6c
        L68:
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LIZLLL(r8, r1, r2)
            return
        L6c:
            r2 = 0
            goto L68
        L6e:
            r0 = 0
            goto L59
        L70:
            r3 = 1
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.helper.ManageRoomButtonHelper.LJ(boolean, java.util.Set, java.util.List, com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }
}
