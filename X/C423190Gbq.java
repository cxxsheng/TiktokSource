package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.EventType;

/* renamed from: X.0Gbq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C423190Gbq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EventType.values().length];
        try {
            iArr[EventType.LOAD_MORE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.cut.de.MvDetailViewPagerAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
