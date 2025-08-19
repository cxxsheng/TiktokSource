package X;

import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0W41, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W41 {
    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        VideoAbstract videoAbstract;
        List<VideoAbstractSections> sections;
        boolean z;
        String anchorMessage;
        if (aweme == null || (videoAbstract = aweme.videoAbstract) == null) {
            return false;
        }
        String contentText = videoAbstract.getContentText();
        if ((contentText == null || contentText.length() == 0) && ((sections = videoAbstract.getSections()) == null || sections.isEmpty())) {
            z = false;
        } else {
            z = true;
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null && (anchorMessage = anchorInfo.getAnchorMessage()) != null && anchorMessage.length() != 0) {
            return false;
        }
        return z;
    }
}
