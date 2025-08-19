package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.AIProfilePortraitTargetScene;

/* renamed from: X.0GOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C419130GOu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AIProfilePortraitTargetScene.values().length];
        try {
            iArr[AIProfilePortraitTargetScene.HOMEPAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.pr.com3.AIProfilePortraitRootComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIProfilePortraitTargetScene.LORA_HISTORY_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser1.aic.pr.com3.AIProfilePortraitRootComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
