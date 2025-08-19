package X;

import android.content.Context;
import android.content.MutableContextWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668470Q3u {
    public static Context LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C668970Q5s.LJJIL().LIZ() && !(context instanceof MutableContextWrapper)) {
            return new MutableContextWrapper(context);
        }
        return context;
    }
}
