package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezlist.adapter.footer.FooterState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0XGb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C850020XGb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FooterState.values().length];
        try {
            iArr[FooterState.LOAD_STATE_LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ezl.ada.footer.EzFooterViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FooterState.LOAD_STATE_ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.ezl.ada.footer.EzFooterViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FooterState.LOAD_STATE_NORMAL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.ezl.ada.footer.EzFooterViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FooterState.LOAD_STATE_HAS_MORE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.ezl.ada.footer.EzFooterViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FooterState.LOAD_STATE_NO_MORE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.ie.ezl.ada.footer.EzFooterViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
