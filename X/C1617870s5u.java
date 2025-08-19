package X;

import com.bytedance.android.livehostapi.business.depend.share.ShareSubScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0s5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1617870s5u {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ShareSubScene.values().length];
        try {
            iArr[ShareSubScene.LiveQuickShot.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.l.sha.channelList$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShareSubScene.LiveQuickRecord.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.re.dou.l.sha.channelList$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
