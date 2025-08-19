package X;

import com.bytedance.android.shopping.anchorv4.data.FindSameSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Cj6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public /* synthetic */ class C325770Cj6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FindSameSource.values().length];
        try {
            iArr[FindSameSource.DIALOG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.con19.pag.BaseProductDetailPage$subscribeViewModelAsync$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FindSameSource.HEAD_VH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc1.con19.pag.BaseProductDetailPage$subscribeViewModelAsync$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FindSameSource.HEAD_INDICATOR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.sh.anc1.con19.pag.BaseProductDetailPage$subscribeViewModelAsync$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
