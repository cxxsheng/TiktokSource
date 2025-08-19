package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722060SDx {
    public static final EditModelPublishData LIZ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        return new EditModelPublishData(videoPublishEditModel);
    }

    public static CreationDataPublishData LIZIZ(CreationData creationData, CreationData that, ReeditData reeditData, int i) {
        if ((i & 1) != 0) {
            that = creationData;
        }
        if ((i & 2) != 0) {
            reeditData = null;
        }
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(that, "that");
        return new CreationDataPublishData(that, reeditData);
    }
}
