package X;

import com.bytedance.android.live.broadcast.api.anchorbizpanel.OperateType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.07H6, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C07H6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OperateType.values().length];
        try {
            iArr[OperateType.ENTER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.AnchorBizPanelService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OperateType.EXIT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.AnchorBizPanelService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
