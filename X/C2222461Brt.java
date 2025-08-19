package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.reader.model.custom_view.general.GeneralElement;

/* renamed from: X.1Brt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public /* synthetic */ class C2222461Brt {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GeneralElement.Type.values().length];
        try {
            iArr[GeneralElement.Type.LYNX_VIEW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.pag.v2.con4.ChapterContentReaderPage$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
