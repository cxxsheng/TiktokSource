package X;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116760f3f extends AbstractC1116910f3u {
    public final String LJ;
    public final String LJFF;

    public C1116760f3f() {
        this(0, 63, null, null, null, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1116760f3f(int i, int i2, Bitmap bitmap, String title, String subTitle, String showPicUrl) {
        String showPicPath;
        i = (i2 & 1) != 0 ? -1 : i;
        title = (i2 & 2) != 0 ? "" : title;
        subTitle = (i2 & 4) != 0 ? "" : subTitle;
        if ((i2 & 8) != 0) {
            showPicPath = "";
        } else {
            showPicPath = null;
        }
        showPicUrl = (i2 & 16) != 0 ? "" : showPicUrl;
        bitmap = (i2 & 32) != 0 ? null : bitmap;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(showPicPath, "showPicPath");
        Intrinsics.checkNotNullParameter(showPicUrl, "showPicUrl");
        super(showPicPath, showPicUrl, i, bitmap);
        this.LJ = title;
        this.LJFF = subTitle;
    }
}
