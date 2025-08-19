package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.CleanTiming;

/* renamed from: X.0tBF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1659620tBF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CleanTiming.values().length];
        try {
            iArr[CleanTiming.GONE_WHEN_SETTLING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.cle5.CleanModeComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CleanTiming.GONE_WHEN_ANIM_END.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.con6.cle5.CleanModeComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
