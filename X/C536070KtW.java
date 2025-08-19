package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0KtW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536070KtW {
    public static final /* synthetic */ int LIZ = 0;

    public static Activity LIZ(Context context) {
        Context baseContext = context;
        while (true) {
            if (baseContext != null) {
                if (baseContext instanceof Activity) {
                    return (Activity) baseContext;
                }
                if (baseContext instanceof ContextWrapper) {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("find non-ContextWrapper in view: ");
                    sb.append(context);
                    SifLogger.e("SifViewUtils", StringBuilderCache.release(sb), null);
                    break;
                }
            } else {
                break;
            }
        }
        return null;
    }

    public static void LIZIZ(View view, int i) {
        if (view == null || view.getVisibility() == i) {
            return;
        }
        if (i == 0 && view.getAlpha() < Float.MIN_VALUE) {
            view.setAlpha(1.0f);
        }
        view.setVisibility(i);
    }
}
