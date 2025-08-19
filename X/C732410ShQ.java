package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ShQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732410ShQ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (C0TMS.LJIIZILJ(creationData)) {
            return false;
        }
        if ((CreationReviewerExtKt.LLLFF(creationData) || CreationReviewerExtKt.LLLFFI(creationData)) && CreationReviewerExtKt.y(creationData)) {
            return false;
        }
        return true;
    }
}
