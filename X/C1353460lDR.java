package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lDR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1353460lDR {
    public static final /* synthetic */ int LIZ = 0;

    public static View LIZ(Activity activity, int i, Function0 defaultInflate) {
        View viewLJIIIIZZ;
        Intrinsics.checkNotNullParameter(defaultInflate, "defaultInflate");
        if (activity != null) {
            try {
                Nita nita = Nita.INSTANCE;
                ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(defaultInflate, (Function0<Unit>) 124);
                nita.getClass();
                viewLJIIIIZZ = Nita.LJIIIIZZ(i, activity, "RelationSelectActivity", aLambdaS843S0100000_12);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.com8.leg17", "grel1selacprev", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog iMLog = IMLog.LIZ;
            }
        } else {
            viewLJIIIIZZ = null;
        }
        if (viewLJIIIIZZ == null) {
            return (View) defaultInflate.invoke();
        }
        return viewLJIIIIZZ;
    }
}
