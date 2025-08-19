package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.view.internal.MultiSelectStrategy;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0LQd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public /* synthetic */ class C546880LQd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MultiSelectStrategy.values().length];
        try {
            iArr[MultiSelectStrategy.ALL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.med4.v.in.ba.BaseMaterialSelectorViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MultiSelectStrategy.VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cre.med4.v.in.ba.BaseMaterialSelectorViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MultiSelectStrategy.IMAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.cre.med4.v.in.ba.BaseMaterialSelectorViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MultiSelectStrategy.NON.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.cre.med4.v.in.ba.BaseMaterialSelectorViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
