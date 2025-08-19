package X;

import Y.AObjectS36S0000000_28;
import android.widget.TextView;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0rK9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588260rK9 {
    public static C1587540rIz LIZ(DataCenter dataCenter) {
        boolean z;
        C1587540rIz c1587540rIzLIZ = C1590890rOO.LIZ();
        c1587540rIzLIZ.LIZ = InteractivityOpt.LIZIZ(R.color.__res_0x7f062348, new AObjectS36S0000000_28(2));
        IMiddlewareBaseInteractService iMiddlewareBaseInteractService = (IMiddlewareBaseInteractService) ServiceManager.getService(IMiddlewareBaseInteractService.class);
        boolean z2 = false;
        if (dataCenter != null && ((Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (iMiddlewareBaseInteractService != null && iMiddlewareBaseInteractService.isAudienceLinkEngineOn()) {
            z2 = true;
        }
        if (z || z2) {
            c1587540rIzLIZ.LJIIJ = true;
        }
        return c1587540rIzLIZ;
    }

    public static void LIZIZ(TextView textView, IMemberMessage.IEffectConfigBean iEffectConfigBean, DataCenter dataCenter) {
        IText text;
        String defaultPattern;
        if (textView != null && (text = iEffectConfigBean.getText()) != null && (defaultPattern = text.getDefaultPattern()) != null) {
            textView.setText(C1596160rWt.LJI(defaultPattern, text, LIZ(dataCenter)).LIZ);
        }
    }
}
