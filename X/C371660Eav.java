package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mate.matelist.search.MateSearchEvent;

/* renamed from: X.0Eav, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C371660Eav {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MateSearchEvent.values().length];
        try {
            iArr[MateSearchEvent.Enter.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.mat32.sea.MateSearchModule$initObserver$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
