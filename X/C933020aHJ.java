package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshType;

/* renamed from: X.0aHJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C933020aHJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RefreshType.values().length];
        try {
            iArr[RefreshType.FULL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.reducer.ChangePageUIStateActionKt$ChangePageUIStateReduer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.REVISIT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xt.new10.reducer.ChangePageUIStateActionKt$ChangePageUIStateReduer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshType.TAB.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.xt.new10.reducer.ChangePageUIStateActionKt$ChangePageUIStateReduer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
