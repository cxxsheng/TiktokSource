package com.bytedance.android.livesdk.ktvapi.util;

import X.C0Q6W;
import X.C309360Bxj;
import X.InterfaceC1162204Zt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvCommonSettingHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(144));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(143));

    public static boolean LIZIZ() {
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            return true;
        }
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        String anchorAbValue = null;
        if (currentRoom != null) {
            anchorAbValue = currentRoom.getAnchorAbValue("video_real_time_chorus");
        }
        return Intrinsics.areEqual(anchorAbValue, ProfileManager.VERSION);
    }

    public static boolean LIZ(Map map) {
        String str;
        IRoom value;
        if (!((Boolean) C0Q6W.LLIZ.getValue(null, C0Q6W.LIZ[128])).booleanValue()) {
            if (map == null) {
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null && (value = room.getValue()) != null) {
                    map = value.getAnchorABMap();
                } else {
                    map = null;
                }
            }
            if (map == null || (str = (String) map.get("ktv_new_mv")) == null || Integer.parseInt(str) <= 0) {
                return false;
            }
        }
        return true;
    }
}
