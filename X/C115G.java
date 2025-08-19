package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;

/* renamed from: X.115G, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class C115G {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SceneType.values().length];
        try {
            iArr[SceneType.FOLLOWER_LIST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto1.uti.LocalBasicUserStorage$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
