package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UuI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791350UuI {
    public static final VideoItemParams LIZ(C791740Uuv c791740Uuv) {
        Intrinsics.checkNotNullParameter(c791740Uuv, "<this>");
        C791450UuS c791450UuS = c791740Uuv.b;
        if (c791450UuS != null) {
            return c791450UuS.LIZ;
        }
        return null;
    }

    public static final VideoItemParams LIZIZ(QModel qModel) {
        Intrinsics.checkNotNullParameter(qModel, "<this>");
        if (qModel instanceof C791740Uuv) {
            C791450UuS c791450UuS = ((C791740Uuv) qModel).b;
            if (c791450UuS == null) {
                return null;
            }
            return c791450UuS.LIZ;
        }
        if (!(qModel instanceof VideoItemParams)) {
            return null;
        }
        return (VideoItemParams) qModel;
    }
}
