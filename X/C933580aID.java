package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.xtab.newtab.preload.LiveTabChannelNitaViewInfo;

/* renamed from: X.0aID, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C933580aID {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveTabChannelNitaViewInfo.values().length];
        try {
            iArr[LiveTabChannelNitaViewInfo.LIVE_TAB_FEED_CHANNEL_FRAGMENT_LAYOUT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.pre1.LiveTabChannelNitaViewInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveTabChannelNitaViewInfo.LIVE_TAB_FEED_SUB_CHANNEL_FRAGMENT_LAYOUT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xt.new10.pre1.LiveTabChannelNitaViewInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
