package X;

import android.content.Context;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039110d2Q {
    public static void LIZ(ImageView imageView, int i, int i2, CommentColorMode colorMode) {
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        if (imageView != null) {
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setImageDrawable(CommentColorUtil.tintDrawable(context, i, i2, colorMode));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }
}
