package X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XDr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849400XDr extends BitmapDrawable {
    public final String LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C849400XDr(Bitmap bitmap, String tag) {
        super(bitmap);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.LIZ = tag;
    }
}
