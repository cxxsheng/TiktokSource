package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.03nO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C991103nO {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme) {
        Video video;
        UrlModel originCover;
        List<String> urlList;
        Video video2;
        UrlModel cover;
        List<String> urlList2;
        List<ImageUrlStruct> list;
        ImageUrlStruct imageUrlStruct;
        List<String> list2;
        if (C21629519e6.LJIL(aweme)) {
            if (aweme != null && (list = aweme.images) != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (list2 = imageUrlStruct.urlList) != null) {
                return (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
            }
            return null;
        }
        if (C21629519e6.LJIJ(aweme)) {
            if (aweme != null && (video2 = aweme.getVideo()) != null && (cover = video2.getCover()) != null && (urlList2 = cover.getUrlList()) != null) {
                return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2);
            }
            return null;
        }
        if (aweme != null && (video = aweme.getVideo()) != null && (originCover = video.getOriginCover()) != null && (urlList = originCover.getUrlList()) != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        return null;
    }
}
