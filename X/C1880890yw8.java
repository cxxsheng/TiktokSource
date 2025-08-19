package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.edit.fragment.view.ProfileMultiLineTextView;

/* renamed from: X.0yw8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1880890yw8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ProfileMultiLineTextView.ExplicitLayoutAlignment.values().length];
        try {
            iArr[ProfileMultiLineTextView.ExplicitLayoutAlignment.RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.v.ProfileMultiLineTextView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProfileMultiLineTextView.ExplicitLayoutAlignment.CENTER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.edi.fra.v.ProfileMultiLineTextView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
