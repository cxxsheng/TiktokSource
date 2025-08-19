package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.IndicatorAlignPositionWithLyric;

/* renamed from: X.1AuP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2198541AuP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IndicatorAlignPositionWithLyric.values().length];
        try {
            iArr[IndicatorAlignPositionWithLyric.CENTER_VERTICAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.lyr1.lon6.indicatorlyrics.ind1.IndicatorLiveDataController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IndicatorAlignPositionWithLyric.TOP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min7.vie3.lyr1.lon6.indicatorlyrics.ind1.IndicatorLiveDataController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
