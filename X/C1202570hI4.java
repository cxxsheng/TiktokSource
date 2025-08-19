package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBubbleInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryVideoBubbleInfo;
import com.ss.android.ugc.aweme.search.component.ui.event.Type;
import com.ss.android.ugc.aweme.utils.StringExtKt;

/* renamed from: X.0hI4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202570hI4 {
    public static final Type LIZ(AiQueryBubbleInfo aiQueryBubbleInfo) {
        AiQueryVideoBubbleInfo videoInfo;
        AiQueryVideoBubbleInfo videoInfo2;
        String videoId = null;
        if (aiQueryBubbleInfo != null) {
            if (aiQueryBubbleInfo.getImageInfo() != null) {
                return Type.Image;
            }
            if (aiQueryBubbleInfo != null && (videoInfo2 = aiQueryBubbleInfo.getVideoInfo()) != null) {
                videoId = videoInfo2.getVideoId();
            }
        }
        if (StringExtKt.isNotNullOrEmpty(videoId) && aiQueryBubbleInfo != null && (videoInfo = aiQueryBubbleInfo.getVideoInfo()) != null && videoInfo.getVideoCoverInfo() != null) {
            return Type.Video;
        }
        return Type.Text;
    }
}
