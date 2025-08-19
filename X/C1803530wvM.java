package X;

import com.bytedance.bdp.service.plug.map.listener.BdpMapCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wvM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1803530wvM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BdpMapCallback.Fail.values().length];
        try {
            iArr[BdpMapCallback.Fail.MARKER_ID_INVALID.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.com3.map.BdpLynxMap$translateMarker$support$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
