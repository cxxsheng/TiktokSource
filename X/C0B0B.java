package X;

import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import java.util.Map;

/* renamed from: X.0B0B, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B0B extends AbstractC1816306xC<RecommendSourceLog> {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map<String, String> map) {
        super.filter(map);
    }

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void setData(Object obj) {
        RecommendSourceLog recommendSourceLog = (RecommendSourceLog) obj;
        if (recommendSourceLog != null) {
            Map<String, String> map = this.LIZ;
            if (StringUtils.equal(recommendSourceLog.source, "pop_card")) {
                map.put("is_popcard", ProfileManager.VERSION);
            } else {
                map.remove("is_popcard");
            }
        }
    }
}
