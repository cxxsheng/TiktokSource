package X;

import com.bytedance.android.livesdk.log.model.CompleteLog;
import java.util.Map;

/* renamed from: X.0B4a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286330B4a extends AbstractC1816306xC<CompleteLog> {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map<String, String> map) {
        super.filter(map);
        map.put("_param_live_platform", "live");
    }
}
