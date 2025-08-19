package X;

import com.bytedance.android.gamecp.base.gamedetail.ItemViewLayoutStyle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11jZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C19625011jZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ItemViewLayoutStyle.values().length];
        try {
            iArr[ItemViewLayoutStyle.InRowSingleButton.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.dow51.GameDownloadButtonItemWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ItemViewLayoutStyle.InRowTwoButton.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.gam2.com3.dow51.GameDownloadButtonItemWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
