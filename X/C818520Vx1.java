package X;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vx1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818520Vx1 {
    public static final FragmentActivity LIZ(Context context) {
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "context.baseContext");
            return LIZ(baseContext);
        }
        return null;
    }
}
