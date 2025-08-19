package X;

import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;

/* renamed from: X.0t6D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656500t6D {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ(Aweme aweme) {
        int iIntValue;
        List<ImageUrlStruct> list;
        Integer numValueOf;
        PhotosService photosService = PhotosService.LIZIZ;
        long jLJIIJ = photosService.LJIIJ(aweme) + photosService.getSlidesPhotoScrollAnimationDuration(aweme, 700L);
        if (aweme != null && (list = aweme.images) != null && (numValueOf = Integer.valueOf(list.size())) != null && numValueOf.intValue() != 0) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 1;
        }
        return iIntValue * jLJIIJ;
    }
}
