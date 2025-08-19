package X;

import android.content.Context;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CTt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318500CTt {
    static {
        new C318500CTt();
    }

    @JvmStatic
    public static final String LIZ(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('_');
        sb.append(i2);
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final String LIZIZ(Context context, C0CPF imageDisplayPosition) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageDisplayPosition, "imageDisplayPosition");
        if (Intrinsics.areEqual(imageDisplayPosition, C0CTF.LIZIZ)) {
            return LIZ(DimensUtilKt.dp2Px(context, 32.0f), DimensUtilKt.dp2Px(context, 32.0f));
        }
        if (Intrinsics.areEqual(imageDisplayPosition, C0CTE.LIZIZ)) {
            return LIZ(DimensUtilKt.dp2Px(context, 94.0f), DimensUtilKt.dp2Px(context, 94.0f));
        }
        if (Intrinsics.areEqual(imageDisplayPosition, C318480CTr.LIZIZ)) {
            return LIZ(DimensUtilKt.dp2Px(context, 48.0f), DimensUtilKt.dp2Px(context, 48.0f));
        }
        if (Intrinsics.areEqual(imageDisplayPosition, C318540CTx.LIZIZ)) {
            return LIZ(ScreenUtils.getScreenWidth(context), ScreenUtils.getScreenWidth(context));
        }
        if (Intrinsics.areEqual(imageDisplayPosition, C318520CTv.LIZIZ)) {
            return LIZ(DimensUtilKt.dp2Px(context, 169.0f), DimensUtilKt.dp2Px(context, 169.0f));
        }
        if (Intrinsics.areEqual(imageDisplayPosition, C318530CTw.LIZIZ)) {
            return LIZ(ScreenUtils.getScreenWidth(context), -1);
        }
        if (Intrinsics.areEqual(imageDisplayPosition, C318470CTq.LIZIZ)) {
            return LIZ(DimensUtilKt.dp2Px(context, 173.0f), DimensUtilKt.dp2Px(context, 173.0f));
        }
        if (Intrinsics.areEqual(imageDisplayPosition, C0CT2.LIZIZ)) {
            return LIZ(DimensUtilKt.dp2Px(context, 37.0f), DimensUtilKt.dp2Px(context, 37.0f));
        }
        if (Intrinsics.areEqual(imageDisplayPosition, C0CSX.LIZIZ)) {
            return LIZ(ScreenUtils.getScreenWidth(context) * 3, ScreenUtils.getScreenWidth(context) * 3);
        }
        if (Intrinsics.areEqual(imageDisplayPosition, C318560CTz.LIZIZ)) {
            return LIZ(DimensUtilKt.dp2Px(context, 150.0f), DimensUtilKt.dp2Px(context, 150.0f));
        }
        if (Intrinsics.areEqual(imageDisplayPosition, C318550CTy.LIZIZ)) {
            return LIZ(DimensUtilKt.dp2Px(context, 64.0f), DimensUtilKt.dp2Px(context, 64.0f));
        }
        return null;
    }
}
