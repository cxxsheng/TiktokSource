package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.contactpicker.ActionButtonState;

/* renamed from: X.0FDr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C390760FDr {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ActionButtonState.values().length];
        try {
            iArr[ActionButtonState.ENABLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.contactpicker.ContactPickerViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
