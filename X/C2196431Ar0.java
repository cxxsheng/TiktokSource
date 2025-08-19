package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.luna.MainTitleTagStyle;

/* renamed from: X.1Ar0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2196431Ar0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MainTitleTagStyle.values().length];
        try {
            iArr[MainTitleTagStyle.VIP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.GuideUseLunaUtils$buildDialogV2Config$20$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MainTitleTagStyle.HIGH_QUALITY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.lun.GuideUseLunaUtils$buildDialogV2Config$20$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
