package X;

import com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0nrb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1455240nrb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IRevBroadcastService.BroadcastBizKey.values().length];
        try {
            iArr[IRevBroadcastService.BroadcastBizKey.MONITOR_RANK_ENTRANCE_CREATE_CARD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.bro.RevBroadcastServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
