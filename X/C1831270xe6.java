package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.experiment.AlbumOneClickFilmSlideEnable;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.experiment.MixMaterialOneClickFilmSlideEnable;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.experiment.MultiPhotoOneClickFilmSlideEnable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xe6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831270xe6 {
    @JvmStatic
    public static final boolean LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (!AlbumOneClickFilmSlideEnable.LIZ(creationData) && !MixMaterialOneClickFilmSlideEnable.LIZ(creationData) && !MultiPhotoOneClickFilmSlideEnable.LIZ(creationData)) {
            return false;
        }
        return true;
    }
}
