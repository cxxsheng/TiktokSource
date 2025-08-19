package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.model.LiveSkyLightBizType;

/* renamed from: X.0aF3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C931620aF3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveSkyLightBizType.values().length];
        try {
            iArr[LiveSkyLightBizType.LIVING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.revisitarea.sky.mo.FeedItemWrapper$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveSkyLightBizType.HISTORY_RECORD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xt.new10.revisitarea.sky.mo.FeedItemWrapper$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
