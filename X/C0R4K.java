package X;

import com.ss.android.ugc.aweme.shortvideo.RetakeVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;

/* renamed from: X.0R4K, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R4K {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(ShortVideoContext shortVideoContext) {
        if (shortVideoContext == null) {
            return false;
        }
        RetakeVideoContext retakeVideoContext = shortVideoContext.b.C;
        if (retakeVideoContext != null && retakeVideoContext.h) {
            return true;
        }
        C0RE4.LJJI(shortVideoContext);
        return true;
    }
}
