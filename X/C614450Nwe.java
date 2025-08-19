package X;

import com.bytedance.android.ec.store.search.history.HistoryChip;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Nwe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C614450Nwe {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HistoryChip.Style.values().length];
        try {
            iArr[HistoryChip.Style.ICON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sto.sea.hi.HistoryChip$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HistoryChip.Style.TEXT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.sto.sea.hi.HistoryChip$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
