package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mate.add.dialog.AddMatePanelType;

/* renamed from: X.05hR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public /* synthetic */ class C1463805hR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AddMatePanelType.values().length];
        try {
            iArr[AddMatePanelType.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.add25.di.AddMatePanelHeader$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AddMatePanelType.REMARK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mat1.add25.di.AddMatePanelHeader$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
