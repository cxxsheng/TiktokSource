package X;

import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TeL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755980TeL {
    public static String LIZ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        String absolutePath = C2268221DjV.LIZ().LJJIIJ().LJI(creationId, DraftResourceType.AI_ENHANCE).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }
}
