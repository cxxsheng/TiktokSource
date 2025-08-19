package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0g7X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1157600g7X {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Scenes.values().length];
        try {
            iArr[Scenes.Card.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.web.AnnieXWebKit$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
