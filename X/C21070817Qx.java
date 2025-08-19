package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.backend.BackendSwitchConfig;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Qx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21070817Qx {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static boolean LIZ(String business) {
        String ownerUserIdString;
        BackendSwitchConfig value;
        IRoom room;
        Intrinsics.checkNotNullParameter(business, "business");
        String currentUserId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        if (!TextUtils.equals(currentUserId, ownerUserIdString) && (value = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue()) != null) {
            switch (business.hashCode()) {
                case -1482948886:
                    if (business.equals("groupUser")) {
                        return value.getGroupUserBackendEnable();
                    }
                    break;
                case -1354491421:
                    if (business.equals("luckybox") && value.getLuckyboxBackendEnable() && C671060QDt.LIZIZ().getLuckyBoxType() == 0) {
                        return true;
                    }
                    break;
                case 3625706:
                    if (business.equals("vote")) {
                        return value.getVoteBackendEnable();
                    }
                    break;
                case 95849015:
                    if (business.equals("dress")) {
                        return value.getDressBackendEnable();
                    }
                    break;
                case 354670409:
                    if (business.equals("lottery")) {
                        return value.getLotteryBackendEnable();
                    }
                    break;
                case 498005562:
                    if (business.equals("taskCenter")) {
                        return value.getTaskCenterBackendEnable();
                    }
                    break;
            }
        }
        return false;
    }
}
