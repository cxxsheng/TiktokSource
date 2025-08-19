package X;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FXH, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FXH {
    /* JADX WARN: Multi-variable type inference failed */
    public static final LifecycleOwner LIZ(Context context, Class<LifecycleOwner> clazz) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (clazz.isInstance(context)) {
            return (LifecycleOwner) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            return LIZ(baseContext, clazz);
        }
        return null;
    }
}
