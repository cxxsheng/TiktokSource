package X;

import Y.AConsumerS269S0200000_3;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.utils.RxErrorConsumer;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.ConstantKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.07HW, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07HW extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final C951570alE b = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE c = C1606420rnR.LIZ(this, CollectionsKt__CollectionsKt.emptyList(), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZ(this, CollectionsKt__CollectionsKt.emptyList(), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE e = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE f = ConstantKt.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(328));
    public final C951570alE g = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));

    public final InterfaceC1162704Zy<C1881607Il> al1() {
        return (InterfaceC1162704Zy) this.b.LIZ(this, h[0]);
    }

    public final InterfaceC1162204Zt<List<LiveRoomPermission>> bl1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, h[1]);
    }

    public final InterfaceC1702306eo<Integer> cl1() {
        return (InterfaceC1702306eo) this.f.LIZ(this, h[4]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C07HW.class, "adminUserOperating", "getAdminUserOperating()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C07HW.class, "adminUserOperatingPermissions", "getAdminUserOperatingPermissions()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C07HW.class, "admins", "getAdmins()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C07HW.class, "adminPrivilegeExtra", "getAdminPrivilegeExtra()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C07HW.class, "maxSpecialPermissionAdmins", "getMaxSpecialPermissionAdmins()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C07HW.class, "adminManagePresenter", "getAdminManagePresenter()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl6);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public final void Zk1() {
        Long lValueOf;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        C1881607Il value3 = al1().getValue();
        C04YG c04yg = RoomContext.R9;
        String ownerUserIdString = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value2 = room2.getValue()) != null) {
            lValueOf = Long.valueOf(value2.getRoomId());
        } else {
            lValueOf = null;
        }
        if (value3 != null && lValueOf != null) {
            HashMap<String, String> map = new HashMap<>();
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            }
            map.put("anchor_id", String.valueOf(ownerUserIdString));
            map.put("target_uid", value3.LIZ.getIdString());
            map.put("sec_target_uid", value3.LIZ.getSecUid());
            map.put("packed_level", "2");
            map.put("current_room_id", lValueOf.toString());
            ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).queryUserWithParamsMap(map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS269S0200000_3(this, value3, 3), RxErrorConsumer.INSTANCE);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("querying null, ");
        sb.append(lValueOf);
        ALogger.w("LiveRoomPermission", StringBuilderCache.release(sb));
    }
}
