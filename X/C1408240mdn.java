package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mdn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1408240mdn {
    public final Map<String, String> LIZ;

    public final void LIZ() {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Intrinsics.checkNotNullParameter(this, "event");
        Map<String, String> map = this.LIZ;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        ((HashMap) map).put("user_id", currentUserIdStr);
        C2359291HGy.LIZLLL().sendLog("livesdk_game_common_event", this.LIZ, Room.class);
    }

    public C1408240mdn(C1408250mdo builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder.LIZ;
    }
}
