package com.bytedance.android.live.room.navi.userinfo_p.utils;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RoomUserInfoUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(48));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(47));
    public static final Long LIZJ = new SettingKey<Long>() { // from class: X.04Ti
    }.getValue();

    public static int LIZIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Number) value).intValue();
    }

    @JvmStatic
    public static final boolean LIZ(DataCenter dataCenter) {
        if (LIZJ(dataCenter) && LIZIZ() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(DataCenter dataCenter) {
        Room room;
        String strIsEcomCart = null;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
            strIsEcomCart = room.isEcomCart();
        }
        if (!Intrinsics.areEqual(strIsEcomCart, ProfileManager.VERSION) || DataCenterExtensionsKt.isAnchor(dataCenter, false)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZLLL(DataCenter dataCenter) {
        if (!DataCenterExtensionsKt.isBroadcastVideo(dataCenter) && !DataCenterExtensionsKt.isBroadcastScreenRecord(dataCenter) && !DataCenterExtensionsKt.isBroadcastAudio(dataCenter) && !DataCenterExtensionsKt.isBroadcastMedia(dataCenter)) {
            return false;
        }
        return true;
    }
}
