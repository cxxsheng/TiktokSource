package X;

import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0OWH, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OWH {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0034 -> B:15:0x0014). Please report as a decompilation issue!!! */
    @JvmStatic
    public static final int LIZ(String str, String str2) {
        int iLiveListPanelHeight;
        C0OWG c0owgLJLIIIL = ControllerCenter.LJIIIIZZ(str, str2).LJLIIIL();
        if (c0owgLJLIIIL != null && c0owgLJLIIIL.isDialogShowing()) {
            iLiveListPanelHeight = c0owgLJLIIIL.zQ();
        } else {
            try {
                boolean z = EntryController.T1;
                if (ControllerCenter.LJ(str, str2).LJJLIIIIJ() == 1) {
                    iLiveListPanelHeight = EComABUtils.liveListPanelHeightInstant();
                } else {
                    iLiveListPanelHeight = EComABUtils.liveListPanelHeight();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro23.ba.pro194", "getPanelHeightRatio", "java/lang/Exception", ProfileManager.VERSION);
                iLiveListPanelHeight = EComABUtils.liveListPanelHeight();
            }
        }
        return RangesKt___RangesKt.coerceIn(iLiveListPanelHeight, 0, 100);
    }
}
