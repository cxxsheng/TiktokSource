package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("minigame_scene_preload_process")
/* renamed from: X.0IS4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IS4 {

    @Group(isDefault = true, value = "最近7天使用")
    public static final C0IS5 LIZ;
    public static final C0IS5 LIZIZ;

    static {
        C0IS5 c0is5 = new C0IS5(null, null, null, 7);
        LIZ = c0is5;
        try {
            C0IS5 c0is52 = (C0IS5) ABManager.getInstance().getValueSafely(true, "minigame_scene_preload_process", 31744, C0IS5.class, c0is5);
            if (c0is52 != null) {
                c0is5 = c0is52;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.MiniGameScenePreloadProcessAB", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c0is5 = LIZ;
        }
        LIZIZ = c0is5;
    }
}
