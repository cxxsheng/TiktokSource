package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;

/* renamed from: X.0UJM, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UJM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[INetworkModule.RequestType.values().length];
        try {
            iArr[INetworkModule.RequestType.REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.con.ModuleFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[INetworkModule.RequestType.LOAD_MORE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.fee1.mod1.con.ModuleFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
