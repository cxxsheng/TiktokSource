package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.general.RouteType;

/* renamed from: X.1Cj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public /* synthetic */ class C2242461Cj3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RouteType.values().length];
        try {
            iArr[RouteType.CELL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.tra18.gen.InteractiveGeneralLikeTransmit$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RouteType.COVER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.soc.v.tra18.gen.InteractiveGeneralLikeTransmit$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
