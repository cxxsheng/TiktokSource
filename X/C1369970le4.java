package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.OpenVideoTab;

/* renamed from: X.0le4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1369970le4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OpenVideoTab.values().length];
        try {
            iArr[OpenVideoTab.NOT_SELECTED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.car30.ProductionVideoScene$initViewPager$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
