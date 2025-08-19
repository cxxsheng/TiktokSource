package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;

/* renamed from: X.0GMB, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GMB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AIGCUgcFusionToolsData.ContentType.values().length];
        try {
            iArr[AIGCUgcFusionToolsData.ContentType.Medias.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.creation_jumper.AIGCUgcFusionToEditPageJumper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIGCUgcFusionToolsData.ContentType.Portrait.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.creation_jumper.AIGCUgcFusionToEditPageJumper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
