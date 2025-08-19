package X;

import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SjK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733590SjK {
    public static final boolean LIZ(TextTemplateStickerModel textTemplateStickerModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(textTemplateStickerModel, "<this>");
        String subtitlesId = textTemplateStickerModel.getSubtitlesId();
        if (subtitlesId != null && subtitlesId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static final boolean LIZIZ(TextTemplateStickerModel textTemplateStickerModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(textTemplateStickerModel, "<this>");
        String subtitlesTemplateId = textTemplateStickerModel.getSubtitlesTemplateId();
        if (subtitlesTemplateId != null && subtitlesTemplateId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static final boolean LIZJ(TextTemplateStickerModel textTemplateStickerModel) {
        Intrinsics.checkNotNullParameter(textTemplateStickerModel, "<this>");
        String subtitlesTemplateId = textTemplateStickerModel.getSubtitlesTemplateId();
        if (subtitlesTemplateId != null && subtitlesTemplateId.length() > 0 && textTemplateStickerModel.getSubtitlesId() == null) {
            return true;
        }
        return false;
    }
}
