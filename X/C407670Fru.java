package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407670Fru {
    public static final UrlModel LIZ(Video video) {
        String str;
        Intrinsics.checkNotNullParameter(video, "video");
        UrlModel optimizedCover = video.getOptimizedCover();
        if (optimizedCover != null && !CollectionUtils.isEmpty(optimizedCover.getUrlList())) {
            List<String> urlList = optimizedCover.getUrlList();
            if (urlList != null) {
                str = urlList.get(0);
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                return video.getOptimizedCover();
            }
        }
        return video.getCover();
    }
}
