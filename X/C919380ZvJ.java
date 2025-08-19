package X;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import org.json.JSONObject;

/* renamed from: X.0ZvJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919380ZvJ {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(ILivePlayerClient iLivePlayerClient) {
        JSONObject firstFrameBlockInfo;
        String str;
        if (iLivePlayerClient == null || (firstFrameBlockInfo = iLivePlayerClient.getFirstFrameBlockInfo()) == null) {
            return null;
        }
        long jOptLong = firstFrameBlockInfo.optLong("start_play_time", -1L);
        long jOptLong2 = firstFrameBlockInfo.optLong("sdk_dns_analysis_end", -1L);
        long jOptLong3 = firstFrameBlockInfo.optLong("player_dns_analysis_end", -1L);
        long jOptLong4 = firstFrameBlockInfo.optLong("tcp_connect_end", -1L);
        long jOptLong5 = firstFrameBlockInfo.optLong("tcp_first_package_end", -1L);
        long jOptLong6 = firstFrameBlockInfo.optLong("first_video_package_end", -1L);
        long jOptLong7 = firstFrameBlockInfo.optLong("first_video_frame_decode_end", -1L);
        long jOptLong8 = firstFrameBlockInfo.optLong("first_frame_render_end", -1L);
        if (jOptLong > 0) {
            str = "sdk_dns_analysis";
        } else {
            str = "idle";
        }
        if (jOptLong2 > 0) {
            str = "player_dns_analysis";
        }
        if (jOptLong3 > 0) {
            str = "tcp_connect";
        }
        if (jOptLong4 > 0) {
            str = "tcp_first_package";
        }
        if (jOptLong5 > 0) {
            str = "first_video_package";
        }
        if (jOptLong6 > 0) {
            str = "first_video_decode";
        }
        if (jOptLong7 > 0) {
            str = "first_frame_render";
        }
        if (jOptLong8 > 0) {
            return "first_frame_ready";
        }
        return str;
    }
}
