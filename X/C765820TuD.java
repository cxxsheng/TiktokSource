package X;

import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.AspectRatio;
import com.ss.ugc.aweme.creative.CoverClipParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TuD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C765820TuD {
    public static final AspectRatio LIZ(CoverClipParams coverClipParams) {
        Intrinsics.checkNotNullParameter(coverClipParams, "<this>");
        if (coverClipParams.getPreviewAspectRatio() == 2) {
            return AspectRatio.Ratio3_4.INSTANCE;
        }
        return AspectRatio.Ratio16_10.INSTANCE;
    }
}
