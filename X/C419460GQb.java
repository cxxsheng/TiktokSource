package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;

/* renamed from: X.0GQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C419460GQb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AIGCUgcFusionToolsData.ContentType.values().length];
        try {
            iArr[AIGCUgcFusionToolsData.ContentType.Medias.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.mo.AIGCUgcFusionToolsPagePresetData$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCUgcFusionToolsData.ContentType.Portrait.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser1.aic.mo.AIGCUgcFusionToolsPagePresetData$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
