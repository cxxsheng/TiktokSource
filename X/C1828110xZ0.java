package X;

import com.bytedance.android.xr.ringtone.ui.select.XrRingTonePageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xZ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1828110xZ0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XrRingTonePageType.values().length];
        try {
            iArr[XrRingTonePageType.SEARCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.ringtone.ui.sel2.pag.XrRingToneSearchPage$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
