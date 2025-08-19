package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewDialogStyle;

/* renamed from: X.0if0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public /* synthetic */ class C1255230if0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DynamicPopViewDialogStyle.values().length];
        try {
            iArr[DynamicPopViewDialogStyle.POSITIVE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.pop1.di.AbstractDynamicPopViewBuilder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicPopViewDialogStyle.NEGATIVE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.pop1.di.AbstractDynamicPopViewBuilder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
