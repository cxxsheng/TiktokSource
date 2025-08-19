package X;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TMe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749690TMe {
    public static final int LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getPublishMobData().isEditAwemeAfterPublish()) {
            return 11;
        }
        if (CreationReviewerExtKt.j(creationData)) {
            return CameraPositionSearchWaitTime.DEFAULT;
        }
        if (CreationReviewerExtKt.g(creationData) && !CreationReviewerExtKt.LLZZZZ(creationData) && !CreationReviewerExtKt.k0(creationData)) {
            return 0;
        }
        return 10;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x020f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.shortvideo.publish.PublishModel LIZIZ(android.os.Bundle r33) {
        /*
            Method dump skipped, instructions count: 792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C749690TMe.LIZIZ(android.os.Bundle):com.ss.android.ugc.aweme.shortvideo.publish.PublishModel");
    }
}
