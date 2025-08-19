package X;

import com.bytedance.android.ec.model.response.RitTagUI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Nsi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C612010Nsi {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RitTagUI.RitTagUIItem.SplitItem.SplitStyle.values().length];
        try {
            iArr[RitTagUI.RitTagUIItem.SplitItem.SplitStyle.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.w.rittag.viewimpl.RitTagSplitView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RitTagUI.RitTagUIItem.SplitItem.SplitStyle.STROKE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.w.rittag.viewimpl.RitTagSplitView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RitTagUI.RitTagUIItem.SplitItem.SplitStyle.DASH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.sh.w.rittag.viewimpl.RitTagSplitView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RitTagUI.RitTagUIItem.SplitItem.SplitStyle.DOT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.sh.w.rittag.viewimpl.RitTagSplitView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
