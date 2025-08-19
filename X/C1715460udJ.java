package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.abtest.ImBigFontModeLockAndMemOpt;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0udJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715460udJ {
    public static final Activity LIZIZ() {
        Activity activityLIZJ = C1865790yXm.LIZJ();
        if (activityLIZJ == null) {
            activityLIZJ = C1740710vI2.LJ();
        }
        if (activityLIZJ instanceof FragmentActivity) {
            return ZoomUtils.LJIILJJIL((FragmentActivity) activityLIZJ, C1846950y3O.LIZ);
        }
        return activityLIZJ;
    }

    public static final void LIZ(WeakReference<Context> weakReference, Integer num, final Function1<? super Context, Unit> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Context context = null;
        if (ImInputDrawerExp.LIZ(num)) {
            if (IMViewZoomHelper.LIZJ()) {
                if (weakReference != null) {
                    context = weakReference.get();
                }
                result.invoke(context);
                return;
            } else {
                if (ImBigFontModeLockAndMemOpt.LIZ()) {
                    if (C470940ISb.LIZ()) {
                        result.invoke(LIZIZ());
                        return;
                    } else {
                        C470940ISb.LIZIZ(new Runnable() { // from class: X.0ua9
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                result.invoke(C1715460udJ.LIZIZ());
                            }
                        });
                        return;
                    }
                }
                result.invoke(LIZIZ());
                return;
            }
        }
        if (weakReference != null) {
            context = weakReference.get();
        }
        result.invoke(context);
    }
}
