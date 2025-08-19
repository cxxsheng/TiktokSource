package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.animation.ModuleTypeEnum;

/* renamed from: X.19fx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public /* synthetic */ class C21641019fx {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ModuleTypeEnum.values().length];
        try {
            iArr[ModuleTypeEnum.Anchor.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.uti.ani1.AnchorFrameworkAnimationManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ModuleTypeEnum.SubDesc.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.an.fra1.uti.ani1.AnchorFrameworkAnimationManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ModuleTypeEnum.Suffix.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.an.fra1.uti.ani1.AnchorFrameworkAnimationManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
