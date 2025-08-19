package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R0f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C693020R0f {
    public static final float LIZ(Context activity, float f) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (f * activity.getResources().getDisplayMetrics().density) + 0.5f;
    }
}
