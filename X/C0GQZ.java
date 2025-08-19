package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;

/* renamed from: X.0GQZ, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GQZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AIGCUgcFusionToolsData.ContentType.values().length];
        try {
            iArr[AIGCUgcFusionToolsData.ContentType.Medias.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.fus.AIGCUgcFusionToolsDataComponent$initObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCUgcFusionToolsData.ContentType.Portrait.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser1.aic.fus.AIGCUgcFusionToolsDataComponent$initObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
