package X;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.marketing.impl.listener.UGPopupListener;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0evV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1111700evV extends UGPopupListener {
    public static final C1111700evV h = new C1111700evV();

    @Override // com.ss.android.ugc.aweme.marketing.impl.listener.UGPopupListener
    public final void LIZ() {
    }

    public static void LJI(Bundle bundle) {
        if (bundle != null) {
            String string = bundle.getString("extra_params");
            String strOptString = null;
            if (string != null) {
                try {
                    if (string.length() != 0) {
                        strOptString = new JSONObject(string).optString("callback_id");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mar.im.ext1.StringExtensionsKt", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (C1111710evW.LIZ(strOptString)) {
                h.LIZLLL(strOptString);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.marketing.impl.listener.UGPopupListener, X.InterfaceC1110430etS
    public final void LIZIZ(C1110350etK sceneInfo, String failType) {
        Activity topActivity;
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(failType, "failType");
        super.LIZIZ(sceneInfo, failType);
        if (Intrinsics.areEqual(sceneInfo.LIZLLL.getEnterFrom(), "ecom_live_room")) {
            ExecutorService executorService = C1113120exn.LIZ;
            AppWidgetKey key = AppWidgetKey.SHOPPING_APP_WIDGET;
            Intrinsics.checkNotNullParameter(key, "key");
            AppWidgetUtils.LIZ.getClass();
            AppWidgetUtils.LIZIZ().getClass();
            if (InstallStatusUtil.LJIIIIZZ(key) && (topActivity = ActivityStack.getTopActivity()) != null) {
                UIUtils.displayToast(topActivity, "您已添加过该组件");
            }
        }
    }
}
