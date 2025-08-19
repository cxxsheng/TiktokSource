package X;

import com.bytedance.bdp.app.miniapp.business.security.Policy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Idb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public /* synthetic */ class C475240Idb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Policy.ImgTask.values().length];
        try {
            iArr[Policy.ImgTask.qrcode.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bu.sec.SecurityImageTaskManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
