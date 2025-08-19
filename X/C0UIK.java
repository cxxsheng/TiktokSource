package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.repetition.data.FTCacheLevel;

/* renamed from: X.0UIK, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FTCacheLevel.values().length];
        try {
            iArr[FTCacheLevel.ONLY_MEMORY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.rep8.dat.VideoRecordDataSource$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
