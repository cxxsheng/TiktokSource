package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C541550L5q {
    public static float LIZ;
    public static float LIZIZ;

    public static float LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        float f = LIZ;
        if (0.0f == f) {
            float screenWidth = ScreenUtils.getScreenWidth(context) - UIUtils.dip2Px(context, 110.0f);
            LIZ = screenWidth;
            return screenWidth;
        }
        return f;
    }
}
