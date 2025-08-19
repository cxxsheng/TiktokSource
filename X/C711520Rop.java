package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;

/* renamed from: X.0Rop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711520Rop {
    public static C1133420fUX LIZ(Context context) {
        if (context instanceof FragmentActivity) {
            Activity activity = (Activity) context;
            if (!activity.isFinishing() && !activity.isDestroyed()) {
                try {
                    ViewModel viewModel = ViewModelProviders.of((FragmentActivity) context).get((Class<ViewModel>) C1133420fUX.class);
                    ((C1133420fUX) viewModel).al1((FragmentActivity) context);
                    return (C1133420fUX) viewModel;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pla13.pen1.pla123", "g", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e("PlayletPendantVM", "get err, ctx=" + context + ", t=" + th);
                    return null;
                }
            }
            return null;
        }
        return null;
    }
}
