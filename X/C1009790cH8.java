package X;

import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0cH8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009790cH8 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z, final boolean z2) {
        if (z) {
            ThreadUtils.LIZJ(300L, new Runnable() { // from class: X.0cH7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (z2 && BaseMainPageExperimentHelper.LIZ()) {
                        EventBusWrapper.post(new C20222813xn());
                    } else {
                        EventBusWrapper.post(new C20222813xn("FAMILIAR"));
                    }
                }
            });
        } else if (z2 && BaseMainPageExperimentHelper.LIZ()) {
            EventBusWrapper.post(new C20222813xn());
        } else {
            EventBusWrapper.post(new C20222813xn("FAMILIAR"));
        }
    }
}
