package X;

import com.bytedance.android.livesdk.log.model.LinkCrossRoomLog;
import com.bytedance.android.livesdk.log.model.ReportPkParamLog;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07en, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1957007en extends AbstractC1816306xC<ReportPkParamLog> {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, Object obj) {
        LinkCrossRoomLog linkCrossRoomLog;
        ReportPkParamLog reportPkParamLog = (ReportPkParamLog) obj;
        super.filter(map, reportPkParamLog);
        if (reportPkParamLog != null && (linkCrossRoomLog = reportPkParamLog.getLinkCrossRoomLog()) != null && map != null) {
            map.put("pk_id", String.valueOf(linkCrossRoomLog.LJ));
            String str = linkCrossRoomLog.LIZLLL;
            Intrinsics.checkNotNullExpressionValue(str, "getConnectionType(...)");
            map.put("connection_type", str);
        }
    }
}
