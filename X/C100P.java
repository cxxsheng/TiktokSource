package X;

import com.bytedance.android.live.revlink.impl.pk.feedview.entrance.PkFeedEntrance;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.100P, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class C100P {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PkFeedEntrance.values().length];
        try {
            iArr[PkFeedEntrance.FullCard.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.fee36.sei.SeiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PkFeedEntrance.SearchCard.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.rev.im.pk.fee36.sei.SeiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PkFeedEntrance.ImCardLive.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.rev.im.pk.fee36.sei.SeiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
