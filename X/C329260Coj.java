package X;

import com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantGravity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Coj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public /* synthetic */ class C329260Coj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PendantGravity.values().length];
        try {
            iArr[PendantGravity.BOTTOM_START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.flo7.pen2.PendantContainerComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PendantGravity.TOP_RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc1.flo7.pen2.PendantContainerComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PendantGravity.BOTTOM_END.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.sh.anc1.flo7.pen2.PendantContainerComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PendantGravity.TOP_LEFT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.sh.anc1.flo7.pen2.PendantContainerComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
