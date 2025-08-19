package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.ProfileAwemeExtKt;
import com.ss.ugc.aweme.CoverTopLeftCorner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DYC, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DYC extends AbstractC2261701DXp {
    @Override // X.AbstractC2261701DXp
    public final boolean LIZLLL(Aweme aweme, boolean z) {
        CoverTopLeftCorner coverTopLeftCornerLIZIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (z || ProfileAwemeExtKt.LIZIZ(aweme, true) == null || (coverTopLeftCornerLIZIZ = ProfileAwemeExtKt.LIZIZ(aweme, true)) == null || coverTopLeftCornerLIZIZ.getResidentType() != 1) {
            return false;
        }
        return true;
    }
}
