package X;

import com.bytedance.android.livesdk.log.model.ClickSourceLog;
import java.util.Map;

/* renamed from: X.0avJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957820avJ extends AbstractC1816306xC<ClickSourceLog> {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, Object obj) {
        String clickUserPosition;
        ClickSourceLog clickSourceLog = (ClickSourceLog) obj;
        super.filter(map, clickSourceLog);
        if (clickSourceLog != null && (clickUserPosition = clickSourceLog.getClickUserPosition()) != null && map != null) {
            map.put("click_user_position", clickUserPosition);
        }
    }
}
