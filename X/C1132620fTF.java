package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.pendant.feed_vv_style.FeedVVType;

/* renamed from: X.0fTF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1132620fTF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedVVType.values().length];
        try {
            iArr[FeedVVType.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.luckybird.pen1.co.dat.sou.PendantDataSourceForDylite$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedVVType.NORMAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.luckybird.pen1.co.dat.sou.PendantDataSourceForDylite$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
