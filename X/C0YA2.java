package X;

import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.VideoSearchResultShowVideoTag;
import com.ss.android.ugc.aweme.discover.model.VideoTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0YA2, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YA2 {
    public static final boolean LIZ;

    static {
        boolean booleanValue;
        Lazy lazy = VideoSearchResultShowVideoTag.LIZ;
        if (SearchAbPreloadExp.LIZIZ) {
            booleanValue = ((Boolean) VideoSearchResultShowVideoTag.LIZ.getValue()).booleanValue();
        } else {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "video_search_show_tag", 31744, false);
        }
        LIZ = booleanValue;
    }

    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        String title;
        Video video;
        VideoTag videoTag;
        if (!C1975207hj.LIZ(aweme)) {
            if (aweme != null && (video = aweme.getVideo()) != null && (videoTag = video.getVideoTag()) != null) {
                title = videoTag.getTitle();
            } else {
                title = null;
            }
            if (!TextUtils.isEmpty(title)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(Aweme aweme) {
        String title;
        Video video;
        VideoTag videoTag;
        if (LIZ && !C1975207hj.LIZ(aweme)) {
            if (aweme != null && (video = aweme.getVideo()) != null && (videoTag = video.getVideoTag()) != null) {
                title = videoTag.getTitle();
            } else {
                title = null;
            }
            if (!TextUtils.isEmpty(title)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final String LIZJ(Aweme aweme) {
        Video video;
        CooperationInfoStruct cooperationInfoStruct;
        List<CoCreatorStruct> list;
        String strLJIILIIL;
        List<VideoTag> videoTags;
        VideoTag videoTag;
        VideoTag videoTag2;
        if (!C1975207hj.LIZ(aweme) && aweme != null) {
            Video video2 = aweme.getVideo();
            if ((video2 == null || (videoTag2 = video2.getVideoTag()) == null || (strLJIILIIL = videoTag2.getTitle()) == null) && ((video = aweme.getVideo()) == null || (videoTags = video.getVideoTags()) == null || (videoTag = (VideoTag) CollectionsKt___CollectionsKt.firstOrNull((List) videoTags)) == null || (strLJIILIIL = videoTag.getTitle()) == null)) {
                if (aweme != null && aweme.cooperationInfo != null && (cooperationInfoStruct = aweme.cooperationInfo) != null && (list = cooperationInfoStruct.coCreators) != null && !list.isEmpty()) {
                    Lazy lazy = SearchTools.LIZ;
                    strLJIILIIL = SearchTools.LJIILIIL(R.string.__res_0x7f11788e);
                    if (strLJIILIIL == null) {
                    }
                }
            }
            return strLJIILIIL;
        }
        return "";
    }
}
