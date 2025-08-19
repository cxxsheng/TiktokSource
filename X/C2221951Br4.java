package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1Br4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221951Br4 {
    public static void LIZ(IDuxToastOperation iDuxToastOperation) {
        if (iDuxToastOperation == null) {
            return;
        }
        try {
            if (iDuxToastOperation instanceof PopupToast) {
                ((PopupToast) iDuxToastOperation).LIZLLL.dismiss();
            } else {
                iDuxToastOperation.dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.pos.com3.my.pos17", "disloa", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
