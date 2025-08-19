package X;

import com.bytedance.android.live.revlink.link.domain.anchorimpl.DoubleRematchType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.16hy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public /* synthetic */ class C20889116hy {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DoubleRematchType.values().length];
        try {
            iArr[DoubleRematchType.Anchor.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mul1.w.AnchorCommonService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DoubleRematchType.Guest.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.rev.im.mul1.w.AnchorCommonService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
