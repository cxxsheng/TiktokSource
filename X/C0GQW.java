package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;

/* renamed from: X.0GQW, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GQW {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[AIGCUgcFusionToolsData.ContentType.values().length];
        try {
            iArr[AIGCUgcFusionToolsData.ContentType.Medias.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.fus.AIGCUgcFusionToolsDataComponent$inspirationDataRepo$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCUgcFusionToolsData.ContentType.Portrait.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser1.aic.fus.AIGCUgcFusionToolsDataComponent$inspirationDataRepo$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[AIGCUgcFusionToolsPagePresetData.DataType.values().length];
        try {
            iArr2[AIGCUgcFusionToolsPagePresetData.DataType.SHOOT_SAME.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ser1.aic.fus.AIGCUgcFusionToolsDataComponent$inspirationDataRepo$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[AIGCUgcFusionToolsPagePresetData.DataType.EMPTY.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ser1.aic.fus.AIGCUgcFusionToolsDataComponent$inspirationDataRepo$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
