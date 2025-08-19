package X;

import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybLinkCallScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0PC4, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0PC4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MultiLinkHybLinkCallScene.values().length];
        try {
            iArr[MultiLinkHybLinkCallScene.MediaControl.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.com3.api.mul3.dynamiclink.IMultiLinkHybLinkChangeAction$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MultiLinkHybLinkCallScene.LinkControl.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.com3.api.mul3.dynamiclink.IMultiLinkHybLinkChangeAction$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MultiLinkHybLinkCallScene.GuestLinkControl.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.com3.api.mul3.dynamiclink.IMultiLinkHybLinkChangeAction$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
