package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0dlw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067330dlw {
    public static final /* synthetic */ int LIZ = 0;

    public static Uri LIZ(Comment comment) {
        try {
            return Uri.parse(LIZIZ(comment));
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.for1.com4.h.for47", "gcom1imuri", "java/lang/NullPointerException", ProfileManager.VERSION);
            C1053000dOp.LJI("forward comment: image url is illegal or null\n" + e.getStackTrace());
            return null;
        }
    }

    public static String LIZIZ(Comment comment) {
        UrlModel animateUrl;
        List<String> urlList;
        List<ImageUrlStruct> list;
        ImageUrlStruct imageUrlStruct;
        List<String> list2;
        List<CommentImageStruct> imageList;
        CommentImageStruct commentImageStruct;
        UrlModel originUrl;
        List<String> urlList2;
        String str;
        if (comment == null || (imageList = comment.getImageList()) == null || (commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.firstOrNull((List) imageList)) == null || (originUrl = commentImageStruct.getOriginUrl()) == null || (urlList2 = originUrl.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2)) == null) {
            if (comment == null) {
                return null;
            }
            Aweme aliasAweme = comment.getAliasAweme();
            if (aliasAweme != null && (list = aliasAweme.images) != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && (list2 = imageUrlStruct.urlList) != null) {
                String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
                if (str2 == null) {
                    if (comment == null) {
                        return null;
                    }
                } else {
                    return str2;
                }
            }
            Emoji emoji = comment.getEmoji();
            if (emoji == null || (animateUrl = emoji.getAnimateUrl()) == null || (urlList = animateUrl.getUrlList()) == null) {
                return null;
            }
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        return str;
    }
}
