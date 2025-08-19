package X;

import android.content.Context;
import android.util.TypedValue;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C675000QSx {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ(float f, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (UIUtils.dip2Px(context, 4.0f) / TypedValue.applyDimension(2, 28.0f, context.getResources().getDisplayMetrics())) * f;
    }
}
