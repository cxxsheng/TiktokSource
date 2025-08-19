package X;

import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import java.util.Map;

/* renamed from: X.06hv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1721606hv extends AbstractC1815806x7<ReplayEpisodeLog> {
    public ReplayEpisodeLog LIZIZ;

    @Override // X.AbstractC1815806x7, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void setData(Object obj) {
        ReplayEpisodeLog replayEpisodeLog = (ReplayEpisodeLog) obj;
        this.LIZIZ = replayEpisodeLog;
        if (replayEpisodeLog != null) {
            putAll(replayEpisodeLog.LIZ());
        }
    }

    @Override // X.AbstractC1815806x7, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, Object obj) {
        ReplayEpisodeLog replayEpisodeLog = (ReplayEpisodeLog) obj;
        super.filter(map, replayEpisodeLog);
        map.putAll(replayEpisodeLog.LIZ());
    }
}
