package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vx0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818510Vx0 {
    public static Activity LIZ(Context context) {
        Activity activity;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            return activity;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "context.baseContext");
        return LIZ(baseContext);
    }
}
