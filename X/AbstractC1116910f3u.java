package X;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1116910f3u {
    public final int LIZ;
    public final Bitmap LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public AbstractC1116910f3u() {
        this("", "", -1, null);
    }

    public AbstractC1116910f3u(String showPicPath, String showPicUrl, int i, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(showPicPath, "showPicPath");
        Intrinsics.checkNotNullParameter(showPicUrl, "showPicUrl");
        this.LIZ = i;
        this.LIZIZ = bitmap;
        this.LIZJ = showPicPath;
        this.LIZLLL = showPicUrl;
    }
}
