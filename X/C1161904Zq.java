package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ugc.glue.monitor.UGCMonitor;

/* renamed from: X.04Zq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1161904Zq {
    public static String LIZ(LiveMode liveMode) {
        if (liveMode == null) {
            return UGCMonitor.TYPE_VIDEO;
        }
        switch (C04P7.LIZ[liveMode.ordinal()]) {
            case 1:
                return "media";
            case 2:
                return "official";
            case 3:
                return "game";
            case 4:
                return "audio";
            case 5:
                return "third_party";
            case 6:
                return "acquaintance";
            default:
                return UGCMonitor.TYPE_VIDEO;
        }
    }
}
