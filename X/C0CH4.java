package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.UserType;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CH4, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CH4 implements InterfaceC2359281HGx {
    public static final C0CH4 a = new C0CH4();

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) {
        String currentUserIdStr;
        String str;
        String str2;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        int iHashCode = eventName.hashCode();
        if (iHashCode != -425257212) {
            if (iHashCode != 90939617) {
                if (iHashCode != 1252764889 || !eventName.equals("livesdk_anchor_lottery_click")) {
                    return;
                }
            } else if (!eventName.equals("livesdk_click_lottery")) {
                return;
            }
        } else if (!eventName.equals("livesdk_lottery_show")) {
            return;
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        params.put("play_mode", C295200Bat.LIZ());
        UserType userTypeTryGetTargetUserType = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).tryGetTargetUserType(currentUserIdStr);
        if (userTypeTryGetTargetUserType != null) {
            int i = C0CH3.LIZ[userTypeTryGetTargetUserType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 && i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str2 = "user";
                } else {
                    str2 = "guest";
                }
            } else {
                str2 = "anchor";
            }
            params.put("user_type", str2);
        }
        if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isAudienceSingEnableSwitchOn()) {
            str = "on";
        } else {
            str = "off";
        }
        params.put("order_status", str);
    }
}
