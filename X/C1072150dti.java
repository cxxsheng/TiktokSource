package X;

import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072150dti {
    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        PhotosService photosService = PhotosService.LIZIZ;
        if (photosService.LJJJ().isSlides(aweme)) {
            boolean z = C145700aK.LIZ;
            if (!C145700aK.LIZ) {
                return false;
            }
        }
        if (photosService.LJJJ().getDynamicCount(aweme) > 0) {
            boolean z2 = C145700aK.LIZ;
            if (!C145700aK.LIZ) {
                return false;
            }
        }
        if (aweme.isStory()) {
            return false;
        }
        return true;
    }
}
