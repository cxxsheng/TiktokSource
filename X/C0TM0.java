package X;

import com.ss.android.ugc.aweme.pixelplastic.util.TemplateType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TM0, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TM0 {
    public static final boolean LIZIZ(int i) {
        if (TemplateType.Xingtu.getIndex() != i && TemplateType.Vimo.getIndex() != i && TemplateType.PixelPlastic.getIndex() != i) {
            return false;
        }
        return true;
    }

    public static final int LIZ(SlideGenericTemplateModel slideGenericTemplateModel) {
        Intrinsics.checkNotNullParameter(slideGenericTemplateModel, "<this>");
        Long type = slideGenericTemplateModel.getType();
        if (type != null && ((int) type.longValue()) == TemplateType.PixelPlastic.getIndex()) {
            return 14;
        }
        Long type2 = slideGenericTemplateModel.getType();
        if (type2 != null && ((int) type2.longValue()) == TemplateType.PixelImageTemplate.getIndex()) {
            return 14;
        }
        return 2;
    }
}
