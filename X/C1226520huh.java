package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0huh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1226520huh {
    public static final /* synthetic */ int LIZ = 0;

    public static Activity LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        while (!(context instanceof Activity)) {
            if (context instanceof ContextWrapper) {
                context = ((ContextWrapper) context).getBaseContext();
                Intrinsics.checkNotNullExpressionValue(context, "iter.baseContext");
            } else {
                return null;
            }
        }
        return (Activity) context;
    }
}
