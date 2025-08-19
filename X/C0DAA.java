package X;

import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DAA, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DAA {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(AnchorV3Param anchorV3Param) {
        Integer innerLandingImageSearch;
        Boolean boolValueOf;
        String enterMethod = null;
        if (anchorV3Param != null) {
            innerLandingImageSearch = anchorV3Param.getInnerLandingImageSearch();
            boolValueOf = Boolean.valueOf(anchorV3Param.isFullScreen());
            enterMethod = anchorV3Param.getEnterMethod();
        } else {
            innerLandingImageSearch = null;
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) || Intrinsics.areEqual(enterMethod, "click_comment_tag") || innerLandingImageSearch == null || innerLandingImageSearch.intValue() <= 0) {
            return false;
        }
        return true;
    }
}
