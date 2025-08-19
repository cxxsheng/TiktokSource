package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.repository.api.CommonDataState;

/* renamed from: X.0lEo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1354310lEo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CommonDataState.values().length];
        try {
            iArr[CommonDataState.DOWNLOAD_SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.inf3.v.in.ba.BaseInfoStickerStateViewModel$requestSelectSticker$d$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommonDataState.DOWNLOAD_FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.t.inf3.v.in.ba.BaseInfoStickerStateViewModel$requestSelectSticker$d$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
