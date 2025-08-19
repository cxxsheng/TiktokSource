package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DashVideoInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20123913hq {
    public static final /* synthetic */ int LIZ = 0;

    static {
        MapsKt__MapsKt.hashMapOf(TuplesKt.to("360p", "标清 360P"), TuplesKt.to("480p", "标清 480P"), TuplesKt.to("720p", "高清 720P"), TuplesKt.to("1080p", "高清 1080P"));
    }

    public static String LIZ(Aweme aweme) {
        String videoModelStrDirectly;
        String aid;
        String videoModelStrDirectly2;
        String strOptString;
        Video video;
        DashVideoInfo dashVideoInfo;
        Video video2;
        Video video3;
        DashVideoInfo dashVideoInfo2;
        String videoId;
        Video video4;
        String aid2 = null;
        if (aweme != null && (video4 = aweme.getVideo()) != null) {
            videoModelStrDirectly = video4.getVideoModelStrDirectly();
        } else {
            videoModelStrDirectly = null;
        }
        if (videoModelStrDirectly == null) {
            if (aweme != null && (video3 = aweme.getVideo()) != null && (dashVideoInfo2 = video3.getDashVideoInfo()) != null && (videoId = dashVideoInfo2.getVideoId()) != null) {
                return videoId;
            }
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            if (aid2 == null) {
                return "";
            }
            return aid2;
        }
        try {
            if (aweme != null && (video2 = aweme.getVideo()) != null) {
                videoModelStrDirectly2 = video2.getVideoModelStrDirectly();
            } else {
                videoModelStrDirectly2 = null;
            }
            Intrinsics.checkNotNull(videoModelStrDirectly2);
            strOptString = new JSONObject(videoModelStrDirectly2).optString("video_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro20.dat.lvc", "glonviid", "java/lang/Exception", ProfileManager.VERSION);
            if (aweme != null && (aid = aweme.getAid()) != null) {
                return aid;
            }
        }
        if (strOptString == null) {
            if (aweme != null && (video = aweme.getVideo()) != null && (dashVideoInfo = video.getDashVideoInfo()) != null) {
                strOptString = dashVideoInfo.getVideoId();
            } else {
                strOptString = null;
            }
            if (strOptString == null) {
                if (aweme != null) {
                    aid2 = aweme.getAid();
                }
                if (aid2 == null) {
                    return "";
                }
                return aid2;
            }
        }
        return strOptString;
    }
}
