package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.proto.MessageStatus;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0MdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public /* synthetic */ class C577060MdR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MessageStatus.values().length];
        try {
            iArr[MessageStatus.AVAILABLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.RefHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MessageStatus.DELETED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.RefHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MessageStatus.RECALLED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.RefHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
