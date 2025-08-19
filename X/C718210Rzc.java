package X;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rzc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718210Rzc {
    public static final BaseShortVideoContext LIZ(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            return ((EditModelPublishData) publishData).getEditModel();
        }
        if (publishData instanceof CreationDataPublishData) {
            return ((CreationDataPublishData) publishData).getCreationData();
        }
        throw new IllegalStateException();
    }

    public static final boolean LIZIZ(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            ((EditModelPublishData) publishData).getEditModel();
            return false;
        }
        if (publishData instanceof CreationDataPublishData) {
            ((CreationDataPublishData) publishData).getCreationData();
            return true;
        }
        throw new IllegalStateException();
    }

    public static final boolean LIZJ(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            ((EditModelPublishData) publishData).getEditModel();
            return false;
        }
        if (publishData instanceof CreationDataPublishData) {
            return CreationReviewerExtKt.LLLZ(((CreationDataPublishData) publishData).getCreationData());
        }
        throw new IllegalStateException();
    }
}
