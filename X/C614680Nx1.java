package X;

import com.bytedance.android.ec.window.base.search.history.ECWindowHistoryChip;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Nx1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C614680Nx1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ECWindowHistoryChip.Style.values().length];
        try {
            iArr[ECWindowHistoryChip.Style.ICON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.sea.hi.ECWindowHistoryChip$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ECWindowHistoryChip.Style.TEXT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.wi.ba.sea.hi.ECWindowHistoryChip$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
