package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.update.Op;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UIX, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Op.values().length];
        try {
            iArr[Op.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.co.DitoFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
