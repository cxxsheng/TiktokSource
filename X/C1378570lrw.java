package X;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lrw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378570lrw {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getResources().getConfiguration().getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }
}
