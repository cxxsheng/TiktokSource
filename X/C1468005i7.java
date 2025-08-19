package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05i7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1468005i7 {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }
}
