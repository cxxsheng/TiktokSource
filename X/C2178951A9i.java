package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;

/* renamed from: X.1A9i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2178951A9i {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IEnterTabPredict.SCENE.values().length];
        try {
            iArr[IEnterTabPredict.SCENE.SCENE_KEY_DOWN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.pr.ProfileHomeTab$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
