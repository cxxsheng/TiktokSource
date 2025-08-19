package X;

import android.net.Uri;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0cbz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022720cbz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme) {
        String str;
        UrlModel coverThumb;
        List<String> urlList;
        UrlModel avatarThumb;
        List<String> urlList2;
        if (aweme == null) {
            return;
        }
        User author = aweme.getAuthor();
        String str2 = null;
        if (author != null && (avatarThumb = author.getAvatarThumb()) != null && (urlList2 = avatarThumb.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2);
        } else {
            str = null;
        }
        LIZIZ(str);
        Music music = aweme.getMusic();
        if (music != null && (coverThumb = music.getCoverThumb()) != null && (urlList = coverThumb.getUrlList()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        LIZIZ(str2);
    }

    public static void LIZIZ(String str) {
        if (str == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.with(ApplicationHolder.getApplication());
        lightenImageRequestBuilderLoad.callerId("offline_mode_avatar_dir");
        lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
        lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
        lightenImageRequestBuilderLoad.LJJJJI = "offline_mode_avatar_dir";
        lightenImageRequestBuilderLoad.LIZIZ();
    }

    public static void LIZJ(Aweme aweme) {
        UrlModel coverThumb;
        List<String> urlList;
        final String str;
        UrlModel avatarThumb;
        List<String> urlList2;
        final String str2;
        if (aweme == null) {
            return;
        }
        User author = aweme.getAuthor();
        if (author != null && (avatarThumb = author.getAvatarThumb()) != null && (urlList2 = avatarThumb.getUrlList()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2)) != null) {
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0cc0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str2));
                    imageRequestBuilderNewBuilderWithSource.setCustomCacheName("offline_mode_avatar_dir");
                    Fresco.getImagePipeline().evictFromDiskCache(imageRequestBuilderNewBuilderWithSource.build());
                }
            });
        }
        Music music = aweme.getMusic();
        if (music != null && (coverThumb = music.getCoverThumb()) != null && (urlList = coverThumb.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0cc0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                    imageRequestBuilderNewBuilderWithSource.setCustomCacheName("offline_mode_avatar_dir");
                    Fresco.getImagePipeline().evictFromDiskCache(imageRequestBuilderNewBuilderWithSource.build());
                }
            });
        }
    }
}
