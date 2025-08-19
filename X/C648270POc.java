package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0POc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648270POc {
    public static Activity LIZ(View view) {
        ViewGroup viewGroup;
        Context baseContext;
        View childAt;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getParent() != null && !(view.getParent() instanceof View)) {
            try {
                if (view instanceof ViewGroup) {
                    viewGroup = (ViewGroup) view;
                } else {
                    viewGroup = null;
                }
                if (viewGroup == null || (childAt = viewGroup.getChildAt(0)) == null) {
                    baseContext = null;
                } else {
                    baseContext = childAt.getContext();
                }
                while (baseContext instanceof ContextWrapper) {
                    if (baseContext instanceof Activity) {
                        return (Activity) baseContext;
                    }
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.du.wi.con2.dux13", "finacbdec2v", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
