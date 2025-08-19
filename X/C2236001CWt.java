package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.aienhance.view.KSAdjustBar;

/* renamed from: X.1CWt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public /* synthetic */ class C2236001CWt {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[KSAdjustBar.BarStyle.values().length];
        try {
            iArr[KSAdjustBar.BarStyle.ONE_WAY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.aie3.v.KSAdjustBar$Circle$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KSAdjustBar.BarStyle.TWO_WAY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.aie3.v.KSAdjustBar$Circle$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KSAdjustBar.BarStyle.TWO_WAY_COLORFUL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.aie3.v.KSAdjustBar$Circle$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
