package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.detailpage.VisualSearchBarBtn;

/* renamed from: X.0hgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1217710hgU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VisualSearchBarBtn.EntranceType.values().length];
        try {
            iArr[VisualSearchBarBtn.EntranceType.SHOOT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.mai4.det41.VIsualSearchBarBtnFrequencyControl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VisualSearchBarBtn.EntranceType.SCAN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ent.mai4.det41.VIsualSearchBarBtnFrequencyControl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VisualSearchBarBtn.EntranceType.PICTURE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.ent.mai4.det41.VIsualSearchBarBtnFrequencyControl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
