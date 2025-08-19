package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.14mF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public /* synthetic */ class C20406014mF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DbType.values().length];
        try {
            iArr[DbType.SPLIT_KV.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.mi.IMManagerServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DbType.SINGLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.i.co.mi.IMManagerServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
