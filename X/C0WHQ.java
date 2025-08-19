package X;

import android.content.Context;
import android.content.res.Resources;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WHQ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WHQ {
    public static final int LIZ(int i, Context context) {
        Resources resources = context.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        return (int) ((resources.getDisplayMetrics().density * i) + 0.5f);
    }
}
