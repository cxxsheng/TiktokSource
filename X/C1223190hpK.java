package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.env.api.AccessKeyType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0hpK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1223190hpK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AccessKeyType.values().length];
        try {
            iArr[AccessKeyType.ONLINE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.dy.ex.SearchLynxCardTemplateDowngradeConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AccessKeyType.INHOUSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.dy.ex.SearchLynxCardTemplateDowngradeConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AccessKeyType.BOE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.dy.ex.SearchLynxCardTemplateDowngradeConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
