package X;

import com.ss.android.ugc.aweme.common.FamiliarFeedServiceImpl;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E7b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2280281E7b {
    public static boolean LIZ(String diggBtnType) {
        Intrinsics.checkNotNullParameter(diggBtnType, "diggBtnType");
        if (Intrinsics.areEqual(diggBtnType, "common")) {
            return false;
        }
        IFamiliarFeedService iFamiliarFeedServiceLIZ = FamiliarFeedServiceImpl.LIZ();
        if (diggBtnType.length() == 0 || !iFamiliarFeedServiceLIZ.checkIsResourcePrepared(diggBtnType) || !new File(iFamiliarFeedServiceLIZ.getDiggResourcePath(diggBtnType, "like_with_dislike_lottie.json")).exists()) {
            return false;
        }
        return true;
    }
}
