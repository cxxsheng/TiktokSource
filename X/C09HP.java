package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.RecommendVideoScene;

/* renamed from: X.09HP, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C09HP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RecommendVideoScene.values().length];
        try {
            iArr[RecommendVideoScene.PAD_THEATER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.blo.RecommendVideoBlock$CompatFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
