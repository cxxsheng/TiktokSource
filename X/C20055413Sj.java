package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;

/* renamed from: X.13Sj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20055413Sj {
    public static final LimitSizeLinkedHashMap LIZ;
    public static final LimitSizeLinkedHashMap LIZIZ;
    public static final LimitSizeLinkedHashMap LIZJ;
    public static final LimitSizeLinkedHashMap LIZLLL;

    static {
        int iIntValue = PlayerSettingCenter.getModelConvertCacheSize().intValue();
        LIZ = new LimitSizeLinkedHashMap(iIntValue);
        int i = iIntValue * 3;
        LIZIZ = new LimitSizeLinkedHashMap(i);
        LIZJ = new LimitSizeLinkedHashMap(iIntValue);
        LIZLLL = new LimitSizeLinkedHashMap(i);
    }

    public static boolean LIZIZ(VideoUrlModel videoUrlModel, SimVideoUrlModel simVideoUrlModel) {
        if (videoUrlModel == null || simVideoUrlModel == null || TextUtils.isEmpty(videoUrlModel.getSourceId()) || !TextUtils.equals(videoUrlModel.getSourceId(), simVideoUrlModel.getSourceId())) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(Video video, SimVideo simVideo) {
        String sourceId;
        if (video != null && simVideo != null) {
            try {
                String sourceId2 = null;
                if (video.getProperPlayAddr() == null) {
                    sourceId = null;
                } else {
                    sourceId = video.getProperPlayAddr().getSourceId();
                }
                if (simVideo.getProperPlayAddr() != null) {
                    sourceId2 = simVideo.getProperPlayAddr().getSourceId();
                }
                if (!TextUtils.isEmpty(sourceId) && !TextUtils.isEmpty(video.getSourceId()) && TextUtils.equals(sourceId, sourceId2)) {
                    if (TextUtils.equals(video.getSourceId(), simVideo.getSourceId())) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.vid7.mod9", "issamsoid", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
