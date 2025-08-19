package X;

import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P0U, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0P0U {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Config.MixStreamType.values().length];
        try {
            iArr[Config.MixStreamType.SERVER_MIX.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.get9.MultiLinkHybLinkMediaGetRoute$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Config.MixStreamType.CLIENT_MIX.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.man.dy.get9.MultiLinkHybLinkMediaGetRoute$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Config.MixStreamType.RTC_CLIENT_MIX.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.man.dy.get9.MultiLinkHybLinkMediaGetRoute$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
