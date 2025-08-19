package X;

import com.bytedance.android.live.ai.impl.services.asr.IASRModelManager$ModelStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Zte, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C918350Zte {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IASRModelManager$ModelStatus.values().length];
        LIZ = iArr;
        try {
            iArr[IASRModelManager$ModelStatus.UPDATING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.asr.AnchorAsrService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IASRModelManager$ModelStatus.VALID.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.rec4.asr.AnchorAsrService$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
