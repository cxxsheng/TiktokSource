package X;

import com.bytedance.android.live.core.setting.v2.cache.ICacheManger$Operation;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0aP5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C937840aP5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ICacheManger$Operation.values().length];
        try {
            iArr[ICacheManger$Operation.PLUS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.set.v2.sto1.LocalUpdateManger$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ICacheManger$Operation.MINUS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.co.set.v2.sto1.LocalUpdateManger$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
