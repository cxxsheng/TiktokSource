package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0VEc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798550VEc {
    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        VideoAbstract videoAbstract;
        List<VideoAbstractSections> sections;
        if (aweme != null && (videoAbstract = aweme.videoAbstract) != null && (sections = videoAbstract.getSections()) != null) {
            return !sections.isEmpty();
        }
        return false;
    }
}
