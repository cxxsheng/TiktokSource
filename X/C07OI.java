package X;

import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.07OI, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C07OI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PaidSceneViewEntry.values().length];
        try {
            iArr[PaidSceneViewEntry.FEED_PREVIEW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.sce.rep2.SubscribeReplayScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
