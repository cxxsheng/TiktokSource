package X;

import com.bytedance.android.live.room.api.rank.IAudienceRankType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.063S, reason: invalid class name */
/* loaded from: classes34.dex */
public /* synthetic */ class C063S {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IAudienceRankType.values().length];
        try {
            iArr[IAudienceRankType.LIVE_PORTRAIT_RANK_WIDGET.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.AudienceRankService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAudienceRankType.LIVE_LANDSCAPE_RANK_WIDGET.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.r.AudienceRankService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
