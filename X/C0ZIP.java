package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;

/* renamed from: X.0ZIP, reason: invalid class name */
/* loaded from: classes15.dex */
public /* synthetic */ class C0ZIP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[INetworkModule.LoadState.values().length];
        try {
            iArr[INetworkModule.LoadState.START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.sho1.ShopNetworkModule$onModuleCreate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[INetworkModule.LoadState.SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.fee1.sho1.ShopNetworkModule$onModuleCreate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[INetworkModule.LoadState.FINISH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.d.ui.fee1.sho1.ShopNetworkModule$onModuleCreate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[INetworkModule.LoadState.REFRESH_FINISH.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.d.ui.fee1.sho1.ShopNetworkModule$onModuleCreate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
