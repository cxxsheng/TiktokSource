package X;

import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.common.utility.Logger;

/* renamed from: X.0Ap1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278480Ap1 {
    public static AbstractC272200Aet LIZ;

    public static boolean LIZJ() {
        if (C278500Ap3.LIZ.getValue().LIZ()) {
            return true;
        }
        return false;
    }

    public static void LIZ(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
        if (enterLiveExtra == null) {
            Logger.debug();
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putAll(enterLiveExtra);
        bundle2.remove("live.intent.extra.BACK_PRE_ROOM_EXTRA");
        enterLiveExtra.putBundle("copy_extra", bundle2);
        Logger.debug();
    }

    public static boolean LIZIZ(Bundle bundle) {
        if (LIZJ() || bundle == null) {
            return false;
        }
        if (!bundle.getString("enter_method", "").equals("hourly_rank") && !bundle.getString("enter_method", "").equals("regional_rank")) {
            if (!bundle.getString("enter_method", "").equals("anchor_recommend") && !bundle.getString("enter_method", "").equals("draw_cover") && !C278490Ap2.LIZ.getValue().booleanValue() && !C278530Ap6.LIZ.getValue().LIZ()) {
                return false;
            }
        } else {
            int i = C278530Ap6.LIZ.getValue().LIZJ;
            if (i != 1 && i != 3) {
                return false;
            }
        }
        return true;
    }
}
