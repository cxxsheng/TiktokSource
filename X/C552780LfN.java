package X;

import android.graphics.Bitmap;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552780LfN {
    public static final void LIZ(C0LW2 c0lw2, LightenImageRequestBuilder builder) {
        Intrinsics.checkNotNullParameter(c0lw2, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Integer num = c0lw2.LIZ;
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = c0lw2.LIZIZ;
            if (num2 != null) {
                builder.resize(iIntValue, num2.intValue());
            }
        }
        Bitmap.Config config = c0lw2.LIZJ;
        if (config != null) {
            builder.bitmapConfig(config);
        }
        if (c0lw2.LJ > 0) {
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(C427150GiE.LIZ(r0));
            builder.circle(builderNewBuilder.build());
        }
        builder.autoPlayAnimations(true);
        builder.LJJIZ = true;
        Integer num3 = c0lw2.LIZLLL;
        if (num3 != null) {
            builder.placeholder(num3.intValue());
        }
    }
}
