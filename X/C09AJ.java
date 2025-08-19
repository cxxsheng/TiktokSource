package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.component.ui.input.deepthink.DeepThinkButton;

/* renamed from: X.09AJ, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C09AJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DeepThinkButton.ButtonStyle.values().length];
        try {
            iArr[DeepThinkButton.ButtonStyle.SELECTED_STYLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ui.inp.deepthink.DeepThinkButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DeepThinkButton.ButtonStyle.UNSELECTED_STYLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com3.ui.inp.deepthink.DeepThinkButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
