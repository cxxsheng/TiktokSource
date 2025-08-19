package X;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116740f3d extends AbstractC1116910f3u {
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1116740f3d(String title, String subTitle, String positiveButtonDesc, String negativeButtonDesc, int i, String showPicPath, String showPicUrl, Bitmap bitmap, int i2) {
        title = (i2 & 1) != 0 ? "" : title;
        subTitle = (i2 & 2) != 0 ? "" : subTitle;
        positiveButtonDesc = (i2 & 4) != 0 ? "了解如何设置" : positiveButtonDesc;
        negativeButtonDesc = (i2 & 8) != 0 ? "暂不添加" : negativeButtonDesc;
        i = (i2 & 16) != 0 ? -1 : i;
        showPicPath = (i2 & 32) != 0 ? "" : showPicPath;
        showPicUrl = (i2 & 64) != 0 ? "" : showPicUrl;
        bitmap = (i2 & 128) != 0 ? null : bitmap;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(positiveButtonDesc, "positiveButtonDesc");
        Intrinsics.checkNotNullParameter(negativeButtonDesc, "negativeButtonDesc");
        Intrinsics.checkNotNullParameter(showPicPath, "showPicPath");
        Intrinsics.checkNotNullParameter(showPicUrl, "showPicUrl");
        super(showPicPath, showPicUrl, i, bitmap);
        this.LJ = title;
        this.LJFF = subTitle;
        this.LJI = positiveButtonDesc;
        this.LJII = negativeButtonDesc;
    }
}
