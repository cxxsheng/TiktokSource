package X;

import com.ss.android.ugc.aweme.openplatform.share.ShareSDKFrom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LFE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LFE {
    public static String LIZ(C0LFF shareData) {
        int i;
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        if (shareData.LJIIIZ() != ShareSDKFrom.OPEN_RECORD && (i = shareData.LJIJJLI & 15) != 2) {
            if (i != 1 && (shareData.LJFF & 255) != 4) {
                return "aweme.share";
            }
            return "aweme.forward";
        }
        return "aweme.capture";
    }
}
