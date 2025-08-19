package com.bytedance.android.live.broadcast.api.monitor;

import X.C944660aa5;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import kotlin.jvm.JvmStatic;

/* loaded from: classes25.dex */
public final class LiveStreamCodeMonitor {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(int i) {
        String str;
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_STREAM_STATE_CHANGE, null, null, null);
        c944660aa5LIZJ.LJIILIIL(0);
        switch (i) {
            case 1:
                str = "push_stream_starting";
                break;
            case 2:
                str = "push_stream_started";
                break;
            case 3:
                str = "push_stream_reconnect";
                break;
            case 4:
                str = "push_stream_reconnected";
                break;
            case 5:
                str = "push_stream_end";
                break;
            case 6:
                str = "push_stream_error";
                break;
            case 7:
            default:
                str = "UNKNOWN";
                break;
            case 8:
                str = "push_stream_rtmp_connect";
                break;
        }
        c944660aa5LIZJ.LJIIIIZZ(str, "status_msg");
        c944660aa5LIZJ.LIZJ(String.valueOf(i));
        c944660aa5LIZJ.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LIZ(int i, String str, String str2) {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_CDN_FETCH_SPEED_TEST_INFO, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        if (str == null) {
            str = "";
        }
        c944660aa5LIZJ.LJIIIIZZ(str, "error_msg");
        if (str2 == null) {
            str2 = "";
        }
        c944660aa5LIZJ.LJIIIIZZ(str2, "log_id");
        c944660aa5LIZJ.LIZ().LIZ();
    }
}
