package X;

import Y.ARunnableS76S0300000_3;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import t.TimonTransmit;

/* renamed from: X.06Os, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1643106Os {
    public static void LIZ(View view, int[] iArr) {
        if (view != null) {
            try {
                if (iArr.length == 4) {
                    View view2 = (View) view.getParent();
                    TimonTransmit.android_view_View_post(view2, new ARunnableS76S0300000_3(view, view2, iArr, 0));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ut.vie52", "exp12toare", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("MultiLinkViewUtil", "expendTouchArea error", e);
            }
        }
    }
}
