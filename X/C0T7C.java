package X;

import com.bytedance.android.xr.interaction.model.XRStickerMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0T7C, reason: invalid class name */
/* loaded from: classes11.dex */
public /* synthetic */ class C0T7C {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XRStickerMessage.values().length];
        try {
            iArr[XRStickerMessage.MSG_DOWNLOAD_FAIL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.int1.cha5.pro13.StickerSelectProcessor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
