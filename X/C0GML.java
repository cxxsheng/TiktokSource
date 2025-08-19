package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;

/* renamed from: X.0GML, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GML {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AIGCUgcFusionToolsData.Flow.values().length];
        try {
            iArr[AIGCUgcFusionToolsData.Flow.TO_REF_ALBUM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.creation_jumper.AIGCUgcFusionAlbumJumper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
