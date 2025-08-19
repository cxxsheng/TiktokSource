package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("fix_template_new_text_style_bug")
/* renamed from: X.00pF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C238200pF {
    public static final boolean LIZ;

    static {
        boolean booleanValue = true;
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "fix_template_new_text_style_bug", 31744, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.pac.man.ope19.st.fet.FixTemplateNewTextStyleBug", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
