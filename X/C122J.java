package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS535S0200000_10;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.122J, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C122J {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Activity activity) {
        Resources resources;
        Configuration configuration;
        if (activity != null && (resources = activity.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
            return true;
        }
        return false;
    }

    public static void LIZJ(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "<this>");
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS535S0200000_10(dialog, (Dialog) null, (Function1<? super Exception, Unit>) 4));
    }

    public static void LIZIZ(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "<this>");
        try {
            dialog.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.ut.uiu", "safeDismissDialog$gamecp_cloudgame_impl_release", "java/lang/Exception", ProfileManager.VERSION);
            C197347123a.LIZ("UIUtilsExtension", "Dialog.dismiss, error = " + e);
        }
    }
}
