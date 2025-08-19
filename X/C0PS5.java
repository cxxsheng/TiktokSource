package X;

import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.model.CloseOrderSongDialogSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0PS5, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0PS5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CloseOrderSongDialogSource.values().length];
        try {
            iArr[CloseOrderSongDialogSource.OPEN_TUNING_DIALOG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv5.ui.KtvComponentUIWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
