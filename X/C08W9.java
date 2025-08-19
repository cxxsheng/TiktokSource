package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.ReadSendStateKey;

/* renamed from: X.08W9, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C08W9 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ReadSendStateKey.values().length];
        try {
            iArr[ReadSendStateKey.PENDING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.sta12.sendstatus.op.UploadReadSendStatusUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ReadSendStateKey.SENDING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.msgcell.com.sta12.sendstatus.op.UploadReadSendStatusUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ReadSendStateKey.SEND_FAIL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.bu.cha.msgcell.com.sta12.sendstatus.op.UploadReadSendStatusUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
