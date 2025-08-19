package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.init.TaskStyle;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0gD7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1161060gD7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TaskStyle.values().length];
        try {
            iArr[TaskStyle.Sync.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.ini.AbsLoaderTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TaskStyle.Async.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.se.ba.ini.AbsLoaderTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
