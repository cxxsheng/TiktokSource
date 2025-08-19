package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08wI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2320308wI {
    public static final void LIZIZ(BaseDitoView<?> baseDitoView) {
        Intrinsics.checkNotNullParameter(baseDitoView, "<this>");
        int i = C1907590zdC.LIZIZ;
        baseDitoView.setTag(C1907590zdC.LIZIZ, Boolean.TRUE);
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
