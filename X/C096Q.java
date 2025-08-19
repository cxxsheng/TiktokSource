package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import com.bytedance.locallife.dito.core.BaseDitoView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.096Q, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C096Q {
    public static final void LIZIZ(BaseDitoView<?> baseDitoView) {
        Intrinsics.checkNotNullParameter(baseDitoView, "<this>");
        int i = C1907580zdB.LIZIZ;
        baseDitoView.setTag(C1907580zdB.LIZIZ, Boolean.TRUE);
    }

    public static final Activity LIZ(BaseDitoView<?> baseDitoView) {
        Context baseContext;
        ContextWrapper contextWrapper;
        Activity activity;
        Intrinsics.checkNotNullParameter(baseDitoView, "<this>");
        Context context = baseDitoView.getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            Context context2 = baseDitoView.getContext();
            if ((context2 instanceof ContextThemeWrapper) && (contextWrapper = (ContextWrapper) context2) != null) {
                baseContext = contextWrapper.getBaseContext();
            } else {
                baseContext = null;
            }
            if (!(baseContext instanceof Activity)) {
                return null;
            }
            return (Activity) baseContext;
        }
        return activity;
    }
}
