package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0u46, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693630u46 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme) {
        boolean z;
        BitRate bitRate;
        UrlModel playAddr;
        String aKVar;
        boolean z2;
        String str;
        BitRate bitRate2;
        BitRate bitRate3;
        if (aweme == null) {
            return "[aweme is null]";
        }
        Video video = aweme.getVideo();
        if (video == null) {
            return "[video is null]";
        }
        boolean z3 = true;
        if (video.hasDashBitrate()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (video.getRawBitRate() != null && (!r0.isEmpty())) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                List<BitRate> rawBitRate = video.getRawBitRate();
                String str2 = null;
                if (rawBitRate != null && (bitRate3 = rawBitRate.get(0)) != null) {
                    str = bitRate3.videoExtra;
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    try {
                        List<BitRate> rawBitRate2 = video.getRawBitRate();
                        if (rawBitRate2 != null && (bitRate2 = rawBitRate2.get(0)) != null) {
                            str2 = bitRate2.videoExtra;
                        }
                        String strOptString = new JSONObject(new JSONObject(new JSONObject(str2).optString("sub_info")).optString("encrypt_info")).optString("spade_a");
                        if (strOptString == null) {
                            return "[dash ak is empty]";
                        }
                        return strOptString;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.ut.pla51", "gacc2k", "java/lang/Exception", ProfileManager.VERSION);
                        return "[dash parse extra exception]";
                    }
                }
                return "[dash video extra is null]";
            }
        }
        if (!Intrinsics.areEqual(video.format, "mp4") && !Intrinsics.areEqual(video.format, "MP4")) {
            return "[not match]";
        }
        if (video.getBitRate() == null || !(!r0.isEmpty())) {
            z3 = false;
        }
        if (z3) {
            List<BitRate> bitRate4 = video.getBitRate();
            if (bitRate4 == null || (bitRate = bitRate4.get(0)) == null || (playAddr = bitRate.getPlayAddr()) == null || (aKVar = playAddr.getaK()) == null) {
                return "[mp4 ak is empty]";
            }
            return aKVar;
        }
        return "[mp4 bitrate is empty]";
    }
}
