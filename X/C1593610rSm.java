package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rSm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593610rSm {
    public static final Integer[] LIZ = {3, 4};
    public static final Integer[] LIZIZ = {1, 4};

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZIZ() > 0) {
            return true;
        }
        return false;
    }

    public static int LIZIZ() {
        boolean zAreEqual;
        boolean zAreEqual2;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        InterfaceC1591810rPs roomDataContext = null;
        if (iRoomContextService != null) {
            roomDataContext = iRoomContextService.getRoomDataContext(null, 0L);
        }
        if (roomDataContext != null) {
            zAreEqual = Intrinsics.areEqual(roomDataContext.isAnchor(), Boolean.TRUE);
            zAreEqual2 = Intrinsics.areEqual(roomDataContext.Fa(), Boolean.TRUE);
        } else {
            zAreEqual = false;
            zAreEqual2 = false;
        }
        if (zAreEqual) {
            if (zAreEqual2) {
                Integer value = new SettingKey<Integer>() { // from class: X.0rSp
                }.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value.intValue();
            }
            Integer value2 = new SettingKey<Integer>() { // from class: X.0rSn
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            return value2.intValue();
        }
        if (zAreEqual2) {
            Integer value3 = new SettingKey<Integer>() { // from class: X.0rSq
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            return value3.intValue();
        }
        Integer value4 = new SettingKey<Integer>() { // from class: X.0rSo
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        return value4.intValue();
    }
}
