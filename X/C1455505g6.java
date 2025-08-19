package X;

import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.SelectValueBottomDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.05g6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1455505g6 {
    public static void LIZ(List list, FragmentManager fragmentManager, int i, String str, Function1 function1) {
        if (fragmentManager == null) {
            return;
        }
        if (fragmentManager.findFragmentByTag("SelectValueBottomDialog") != null) {
            IMLog.LIZJ("the fragment already has in fm ");
            return;
        }
        try {
            new SelectValueBottomDialog(list, i, function1, str).show(fragmentManager, "SelectValueBottomDialog");
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha4.ui.sel29", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }
}
