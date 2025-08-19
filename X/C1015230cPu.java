package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.poi.toolkit.btm.btm_checker.interfaces.CheckType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0cPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C1015230cPu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CheckType.values().length];
        try {
            iArr[CheckType.COVER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.p.too3.bt.btm_checker.BtmCheckResultUpload$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CheckType.VALID.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.p.too3.bt.btm_checker.BtmCheckResultUpload$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
