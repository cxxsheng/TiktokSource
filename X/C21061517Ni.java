package X;

import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import java.util.Map;

/* renamed from: X.17Ni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21061517Ni extends AbstractC1816306xC<RemoveStagingFlagLog> {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, Object obj) {
        super.filter(map, obj);
        if (obj != null && map.containsKey("_staging_flag")) {
            map.remove("_staging_flag");
        }
    }
}
