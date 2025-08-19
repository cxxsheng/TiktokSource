package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;

/* renamed from: X.0GMI, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GMI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AIGCUgcFusionToolsData.Flow.values().length];
        try {
            iArr[AIGCUgcFusionToolsData.Flow.TO_ALBUM_THEN_TOOLS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AIGCRecordServiceJumper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCUgcFusionToolsData.Flow.TO_ALBUM_THEN_LOADING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.rec1.aic.AIGCRecordServiceJumper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
