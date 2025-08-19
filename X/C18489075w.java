package X;

import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import java.util.Map;

/* renamed from: X.075w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18489075w extends AbstractC1816306xC<VSRoomLog> {
    public VSRoomLog LIZIZ;

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void setData(Object obj) {
        VSRoomLog vSRoomLog = (VSRoomLog) obj;
        this.LIZIZ = vSRoomLog;
        if (vSRoomLog != null) {
            putAll(vSRoomLog.LIZIZ());
        }
    }

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, Object obj) {
        VSRoomLog vSRoomLog = (VSRoomLog) obj;
        super.filter(map, vSRoomLog);
        map.putAll(vSRoomLog.LIZIZ());
    }
}
