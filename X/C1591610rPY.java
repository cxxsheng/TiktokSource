package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rPY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591610rPY {
    @JvmStatic
    public static final boolean LIZJ() {
        Boolean value = new SettingKey<Boolean>() { // from class: X.082T
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    public static boolean LIZ() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoomAuthStatus roomAuthStatus;
        if (!((Boolean) InteractivityOpt.LIZJ(C1591620rPZ.LIZ)).booleanValue()) {
            return false;
        }
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        Boolean boolIsAnchor = null;
        if (iRoomContextService != null) {
            roomDataContext = iRoomContextService.getRoomDataContext(null, 0L);
            if (roomDataContext != null) {
                boolIsAnchor = roomDataContext.isAnchor();
            }
        } else {
            roomDataContext = null;
        }
        if (Intrinsics.areEqual(boolIsAnchor, Boolean.TRUE) || roomDataContext == null || (room = roomDataContext.getRoom()) == null || (value = room.getValue()) == null || (roomAuthStatus = value.getRoomAuthStatus()) == null || !roomAuthStatus.isEnableFirstFetchHistory()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        IRoomContextService iRoomContextService;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoomAuthStatus roomAuthStatus;
        if (!C1591620rPZ.LIZ.getValue().booleanValue() || (iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null || Intrinsics.areEqual(roomDataContext.isAnchor(), Boolean.TRUE) || roomDataContext == null || (room = roomDataContext.getRoom()) == null || (value = room.getValue()) == null || (roomAuthStatus = value.getRoomAuthStatus()) == null || !roomAuthStatus.isEnableLoadMoreHistory()) {
            return false;
        }
        return true;
    }

    public static int LIZLLL() {
        IRoomContextService iRoomContextService;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<IDynamicStrategyContext> interfaceC1702406epDb;
        IDynamicStrategyContext value;
        PropertyOwner<C1594080rTX> propertyOwnerZK0;
        C1594080rTX c1594080rTX;
        Lazy lazy = PublicScreenABHelper.LIZ;
        String value2 = C1591630rPa.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        if (TextUtils.isEmpty(value2) || (iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null || (interfaceC1702406epDb = roomDataContext.db()) == null || (value = interfaceC1702406epDb.getValue()) == null || (propertyOwnerZK0 = value.ZK0("public_screen_load_history_strategy")) == null || (c1594080rTX = propertyOwnerZK0.c) == null) {
            return 7;
        }
        return c1594080rTX.LIZIZ(7);
    }
}
