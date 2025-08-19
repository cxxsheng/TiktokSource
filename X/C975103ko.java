package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03ko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C975103ko {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }
}
