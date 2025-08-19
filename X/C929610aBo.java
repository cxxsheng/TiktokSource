package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.collection.CollectionUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0aBo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929610aBo {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    public final boolean LIZ(Map<String, String> map, boolean z, boolean z2) {
        long j;
        Room value;
        User owner;
        C929620aBp value2 = C919040Zul.LIZ.getValue();
        if (value2 == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            j = this.LIZLLL;
        } else {
            j = this.LIZJ;
        }
        long j2 = jCurrentTimeMillis - j;
        if (value2.LIZIZ() != 0 && j2 >= value2.LIZIZ() * 1000) {
            return true;
        }
        String idString = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getIdString();
        if (!CollectionUtils.isEmpty(value2.LIZJ()) && value2.LIZJ().contains(idString)) {
            return true;
        }
        if (!z2) {
            CommonRoomContext commonRoomContext = (CommonRoomContext) C183P.LJFF(RoomContext.class);
            if (commonRoomContext != null && (value = commonRoomContext.getRoom().getValue()) != null && (owner = value.getOwner()) != null) {
                idString = owner.getIdStr();
            } else {
                idString = "0";
            }
        }
        if (!CollectionUtils.isEmpty(value2.LIZ()) && value2.LIZ().contains(idString)) {
            return true;
        }
        if (z) {
            float fLIZJ = C918490Zts.LIZJ(0.0f, (String) ((HashMap) map).get("avg_fps"));
            if (value2.LJI() == 0.0f || fLIZJ >= value2.LJI()) {
                return false;
            }
        } else {
            HashMap map2 = (HashMap) map;
            long jLJFF = C918490Zts.LJFF((String) map2.get("pss_app_usage"));
            if (value2.LJFF() == 0 || jLJFF <= value2.LJFF()) {
                double dLIZIZ = C918490Zts.LIZIZ((String) map2.get("cpu_rate"));
                if (dLIZIZ == 0.0d) {
                    dLIZIZ = C918490Zts.LIZIZ((String) map2.get("cpu_speed")) / 8.0d;
                }
                if (value2.LIZLLL() == 0.0d || dLIZIZ <= value2.LIZLLL()) {
                    float fLIZJ2 = C918490Zts.LIZJ(0.0f, (String) map2.get("gpu_usage"));
                    if (value2.LJ() == 0.0f || fLIZJ2 <= value2.LJ()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
