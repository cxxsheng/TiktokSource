package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;

/* renamed from: X.0UJN, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UJN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[INetworkModule.RequestType.values().length];
        try {
            iArr[INetworkModule.RequestType.REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.con.mix1.MixNetworkModule$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[INetworkModule.RequestType.LOAD_MORE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis1.con.mix1.MixNetworkModule$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
