package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.data.LayoutTypology;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0zc8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1906930zc8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LayoutTypology.values().length];
        try {
            iArr[LayoutTypology.BODY_AS_POPUP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.ly.DitoLynxNativeModule$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LayoutTypology.FULL_PAGE_AS_POPUP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.dit.ly.DitoLynxNativeModule$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
