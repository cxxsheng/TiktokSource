package X;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gfq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425670Gfq {
    public static final String LIZ(BaseShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (shortVideoContext instanceof VideoPublishEditModel) {
            return VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) shortVideoContext);
        }
        if (shortVideoContext instanceof CreationData) {
            return CreationReviewerExtKt.LJJIJLIJ((CreationData) shortVideoContext);
        }
        return null;
    }

    public static final String LIZIZ(BaseShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (shortVideoContext instanceof VideoPublishEditModel) {
            return VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) shortVideoContext);
        }
        if (shortVideoContext instanceof CreationData) {
            return CreationReviewerExtKt.LJJIL((CreationData) shortVideoContext);
        }
        return null;
    }
}
