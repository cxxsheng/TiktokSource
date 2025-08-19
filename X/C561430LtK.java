package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.combine.CombineRequestScene;

/* renamed from: X.0LtK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public /* synthetic */ class C561430LtK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CombineRequestScene.values().length];
        try {
            iArr[CombineRequestScene.BUSINESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com14.dat.HomeCombineDataManager$getTriggerType$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CombineRequestScene.ACCOUNT_CHANGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.com14.dat.HomeCombineDataManager$getTriggerType$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
