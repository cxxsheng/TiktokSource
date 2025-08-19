package X;

import com.ss.android.ugc.aweme.property.EditPageSupportSlipGenericTemplateForMultiImage;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilm;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MultiPhotoEditOneClickFilmUiUnify;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0UD1, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UD1 {
    @JvmStatic
    public static final boolean LIZ(CreationData creationData) {
        if (creationData == null || CreationReviewerExtKt.LIZIZ(creationData) || CreationReviewerExtKt.LLLILZJ(creationData)) {
            return false;
        }
        if (!MixMaterialEditOneClickFilm.LIZ(creationData) && (!((Boolean) MultiPhotoEditOneClickFilmUiUnify.LIZ.getValue()).booleanValue() || !EditPageSupportSlipGenericTemplateForMultiImage.LIZ(creationData))) {
            return false;
        }
        return true;
    }
}
