package X;

import com.bytedance.android.livesdk.log.model.LogConstants;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;

/* renamed from: X.17Nk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21061717Nk extends AbstractC1816306xC<C1HH6> {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, Object obj) {
        super.filter(map, obj);
        if (obj != null) {
            map.put("gift_type", null);
            map.put("gift_id", null);
            map.put("money", String.valueOf(0));
            map.put("combo_cnt", ProfileManager.VERSION);
            map.put("group_cnt", ProfileManager.VERSION);
            if (LogConstants.TYPE_SEND_TO_GUEST == 0) {
                map.put("guest_id", String.valueOf(0L));
            }
        }
    }
}
