package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxAction;

/* renamed from: X.0Sih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C733200Sih {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BoundingBoxAction.values().length];
        try {
            iArr[BoundingBoxAction.REPLACE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.ru.st.pixeltemplateresourceslot.PixelTemplateResourceSlot$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
