package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T54, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T54 {
    public static final boolean LIZIZ(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        return publishData.getFromData().isFromNotes();
    }

    public static final boolean LIZJ(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        return publishData.getFromData().isFromNotesWithoutSkip();
    }

    public static final boolean LIZLLL(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        return publishData.getBusinessType() instanceof C0T52;
    }

    public static final boolean LJ(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        return publishData.getBusinessType() instanceof C0T4G;
    }

    public static final boolean LJFF(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        return publishData.getBusinessType() instanceof C0T53;
    }

    public static final C0T4E LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        int i = C0T7N.LIZ[CreationReviewerExtKt.LJJIJL(creationData).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return new C0T4G(false);
                }
                throw new NoWhenBranchMatchedException();
            }
            return new C0T52(false);
        }
        return new C0T53(false);
    }
}
