package X;

import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;

/* renamed from: X.0t6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656890t6q {
    public static final C1656890t6q LIZ = new C1656890t6q();

    public final long LIZIZ(Aweme aweme) {
        PhotosService photosService = PhotosService.LIZIZ;
        long jLJIIJ = photosService.LJIIJ(aweme) + photosService.getSlidesPhotoScrollAnimationDuration(aweme, 700L);
        if (photosService.LJIJ(aweme, true)) {
            return jLJIIJ * LIZ(this, aweme);
        }
        return jLJIIJ;
    }

    public static int LIZ(C1656890t6q c1656890t6q, Aweme aweme) {
        List<ImageUrlStruct> list;
        Integer numValueOf;
        c1656890t6q.getClass();
        if (aweme != null && (list = aweme.images) != null && (numValueOf = Integer.valueOf(list.size())) != null && numValueOf.intValue() != 0) {
            return numValueOf.intValue();
        }
        return 1;
    }
}
