package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.room.log.IRoomALogHelper;
import com.bytedance.android.livesdk.config.LIVE_ROOM_ENTER_LOG;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zvy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919790Zvy implements IRoomALogHelper {
    public static final C919790Zvy LIZ = new C919790Zvy();
    public static final Boolean LIZIZ = LIVE_ROOM_ENTER_LOG.INSTANCE.getValue();

    @Override // com.bytedance.android.livesdk.chatroom.room.log.IRoomALogHelper
    public final void logRoomTask(ITrackData iTrackData, Map<String, ? extends Object> extra, String sessionId) {
        String spm;
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (!LIZIZ.booleanValue() || iTrackData == null || iTrackData.isIgnored() || (spm = iTrackData.getSpm()) == null || Intrinsics.areEqual(spm, "")) {
            return;
        }
        HashMap map = new HashMap();
        if (!extra.isEmpty()) {
            map.putAll(extra);
        }
        try {
            Map<String, Object> propertyParams = iTrackData.getPropertyParams();
            if (propertyParams != null) {
                map.putAll(propertyParams);
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.log.roo36", "lrota", "java/lang/IllegalStateException", ProfileManager.VERSION);
            ALogger.w("", e);
        }
    }
}
