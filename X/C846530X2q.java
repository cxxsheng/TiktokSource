package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C846530X2q {
    public final int LIZ(CommentColorMode colorMode) {
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        int i = C846520X2p.LIZ[colorMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return R.drawable.__res_0x7f08088f;
            }
            return R.drawable.__res_0x7f08088e;
        }
        return R.drawable.__res_0x7f08088d;
    }
}
