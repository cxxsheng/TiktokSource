package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchContentType;

/* renamed from: X.0gLK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1166150gLK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ECSearchContentType.values().length];
        try {
            iArr[ECSearchContentType.SUG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.sug1.ECSearchSugFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
