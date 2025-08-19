package X;

import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DAC, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DAC {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(AnchorV3Param anchorV3Param) {
        Boolean boolValueOf;
        String enterMethod = null;
        if (anchorV3Param != null) {
            boolValueOf = Boolean.valueOf(anchorV3Param.isFullScreen());
            enterMethod = anchorV3Param.getEnterMethod();
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && !Intrinsics.areEqual(enterMethod, "click_comment_tag") && anchorV3Param != null) {
            return anchorV3Param.getEnableInflowList();
        }
        return false;
    }
}
