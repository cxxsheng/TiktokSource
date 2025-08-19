package X;

import com.ss.android.ugc.aweme.property.EnableLivePhoto;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687710QrW {
    public static final boolean LIZ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        int i = shortVideoContext.x2;
        if (i == 2 || i == 27 || i == 0) {
            if (EnableLivePhoto.LIZ(shortVideoContext.X4, shortVideoContext.getEditReportModel().getShootWay()) && !shortVideoContext.LJLLLL() && !shortVideoContext.b.k && !shortVideoContext.LJJIIJ() && !C701330RWe.LJJJJI(shortVideoContext) && !C701330RWe.LJJIJIIJI(shortVideoContext) && !shortVideoContext.LJJIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
