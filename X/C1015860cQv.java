package X;

import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS28S2000000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cQv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015860cQv {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view, String str, String btm, String str2) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        if (Intrinsics.areEqual(str, "entrance_ecommerce_gift")) {
            try {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder(btm, Boolean.FALSE);
                btmItemBuilder.withView(view);
                CreativeMonitorExperiment.LJII("gift_video_shoot_click", new ALambdaS28S2000000_23(str2, btmSDK.createBtmId(btmItemBuilder.build()), 3));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.avu1", "sengivisho4cl", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
