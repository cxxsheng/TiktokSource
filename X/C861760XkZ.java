package X;

import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0XkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861760XkZ {
    @JvmStatic
    public static final String LIZ(Aweme aweme) {
        if (aweme == null) {
            return null;
        }
        if (C21629519e6.LJJLIIJ(aweme)) {
            return "aweme_video";
        }
        if (PhotosService.LIZIZ.LJJJ().isSlides(aweme)) {
            return "image_slides";
        }
        return "aweme_image";
    }
}
