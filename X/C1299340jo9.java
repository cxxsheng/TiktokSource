package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;

/* renamed from: X.0jo9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1299340jo9 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AuthJsbType.values().length];
        try {
            iArr[AuthJsbType.AUTH_TEMPLATE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.vie1.AuthLevelViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
