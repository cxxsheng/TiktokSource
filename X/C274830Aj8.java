package X;

import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.service.XTabRoomCacheService;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Aj8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274830Aj8 {
    public static final Boolean LIZ = new SSettingKey<Boolean>() { // from class: X.0Aj9
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();

    @JvmStatic
    public static final void LIZ(Bundle bundle) {
        Bundle enterLiveExtra;
        String string;
        if (LIZ.booleanValue()) {
            if (bundle != null) {
                enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
            } else {
                enterLiveExtra = null;
            }
            String str = "";
            if (enterLiveExtra != null && (string = enterLiveExtra.getString("live.intent.extra.sub_tab_unique_label", "")) != null) {
                str = string;
            }
            boolean z = false;
            if (enterLiveExtra != null) {
                z = enterLiveExtra.getBoolean("live.intent.extra.IS_FROM_XTAB", false);
            }
            if (XTabRoomCacheService.LJIILLIIL(str) && z) {
                XTabRoomCacheService.INSTANCE.getClass();
                XTabRoomCacheService.LJIILL(str).positionChange();
                return;
            } else {
                XTabRoomCacheService.INSTANCE.positionChange();
                return;
            }
        }
        XTabRoomCacheService.INSTANCE.positionChange();
    }
}
