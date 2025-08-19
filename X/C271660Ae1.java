package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;

/* renamed from: X.0Ae1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271660Ae1 {
    public static void LIZ(C1161304Zk c1161304Zk, String str, long j, String str2) {
        Bundle bundle;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter == null || filter.getMap() == null || filter.getMap().get("enter_method") == null || (bundle = c1161304Zk.LJIILJJIL) == null) {
            return;
        }
        if (!UserIdCompat.CC.isValidUid(str)) {
            str = UserIdCompat.CC.readUidStrFromBundle(bundle, "live.intent.extra.USER_ID");
        }
        String string = bundle.getString("livesdk_live_push_status", "");
        if (j == 0) {
            j = bundle.getLong("live.intent.extra.ROOM_ID", 0L);
        }
        if (filter.getMap().get("enter_method") != null && TextUtils.equals(filter.getMap().get("enter_method").toString(), "push")) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Mob.Extra extraObtain = Mob.Extra.obtain();
            extraObtain.put("anchor_id", str);
            extraObtain.put("anchor_status", str2);
            extraObtain.put("room_id", String.valueOf(j));
            extraObtain.put("push_lookup_status", string);
            iLiveLoggerLIZLLL.sendLog("livesdk_push_error", extraObtain.map(), new Object[0]);
        }
    }
}
