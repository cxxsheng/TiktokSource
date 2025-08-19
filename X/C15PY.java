package X;

import android.content.Context;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15PY, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15PY {
    public static int LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ((ScreenUtils.getScreenWidth(context) - (C357840Dtj.LIZIZ(16) * 2)) - (C357840Dtj.LIZIZ(8) * 2)) / 3;
    }
}
