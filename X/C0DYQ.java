package X;

import com.bytedance.android.ec.core.utils.FloatWindowScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0DYQ, reason: invalid class name */
/* loaded from: classes53.dex */
public /* synthetic */ class C0DYQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FloatWindowScene.values().length];
        try {
            iArr[FloatWindowScene.SCENE_3D.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ECFloatWindowUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
