package X;

import android.widget.ImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f41, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116980f41 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(RemoteImageView imageView, String str, String str2) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (str != null && str.length() != 0) {
            C1116990f42 c1116990f42 = C1116990f42.LJFF;
            if (c1116990f42.LIZ(str)) {
                imageView.setImageBitmap(c1116990f42.LIZIZ(str));
                return;
            }
        }
        if (str2 != null && str2.length() != 0) {
            C1111090euW.LIZ(str2, new ALambdaS938S0100000_1((ImageView) imageView, 1));
        }
    }
}
