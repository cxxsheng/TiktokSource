package X;

import O.O;
import android.widget.EditText;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rDs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1584370rDs {
    public static final int LIZ = C1621630sBy.LIZJ(15.0f);

    public static void LIZ(EditText editText, CharSequence content, int i, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(content, "content");
        try {
            editText.getEditableText().insert(editText.getSelectionStart(), C1585110rF4.LIZ().LIZJ(content.toString(), i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.fre16.uti.fre22", "inscon2inedte", "java/lang/Exception", ProfileManager.VERSION);
            if (z) {
                str = "recommend";
            } else {
                str = "frequent";
            }
            SafetyGuard.ensureNotReachHere(e, O.C("input ", str, " comment failed"));
        }
    }
}
