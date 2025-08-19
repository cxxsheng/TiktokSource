package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.privacy.model.PrivacyActionType;

/* renamed from: X.15wH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public /* synthetic */ class C20723015wH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PrivacyActionType.values().length];
        try {
            iArr[PrivacyActionType.DOWNLOAD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.mo.PrivacyActionType$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PrivacyActionType.DUET.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pri.mo.PrivacyActionType$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
