package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886800z5f {
    public static C1886780z5d LIZ() {
        return new C1886780z5d("", "", "", "", "");
    }

    public static C1886780z5d LIZIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        String creationId = creationData.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        return new C1886780z5d(creationId, CreationReviewerExtKt.LJJIL(creationData), CreationReviewerExtKt.LJJIJLIJ(creationData), creationData.getEditReportModel().getShootWay(), creationData.getEditReportModel().getEnterFrom());
    }
}
