package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUploadManager;

/* renamed from: X.0UMO, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UMO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RedPacketUploadManager.UploadType.values().length];
        try {
            iArr[RedPacketUploadManager.UploadType.TYPE_IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.ut.RedPacketUploadManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RedPacketUploadManager.UploadType.TYPE_VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fun.red.ut.RedPacketUploadManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
