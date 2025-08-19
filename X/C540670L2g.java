package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C540670L2g {
    public static final boolean LIZ(String origin, String target) {
        Bitmap bitmapLIZ;
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(target, "target");
        if (!C1898770zOy.LIZ(origin, false).exists() || (bitmapLIZ = C540660L2f.LIZ(origin, ExtractFrameConfig.LIZ)) == null) {
            return false;
        }
        C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZ, C1898770zOy.LIZ(target, false));
        bitmapLIZ.recycle();
        return true;
    }
}
