package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdkapi.business.ILiveRenQiBaoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.06v8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1803506v8 {
    public static void LIZIZ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return;
        }
        C1673506aA.LJFF().LJ(ToolbarButton.REN_QI_BAO.extended());
        dataCenter.lambda$put$1("data_ren_qi_bao_button_dismiss", Boolean.TRUE);
    }

    public static void LIZ(int i, String entranceType, String errorStatus, String errorMessage) {
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Intrinsics.checkNotNullParameter(errorStatus, "errorStatus");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("entrance_type", entranceType);
            if (i == 0) {
                jSONObject.put("error_status", errorStatus);
                jSONObject.put(PushMessageHelper.ERROR_MESSAGE, errorMessage);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.too41", "ren2qibaomo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ((ILiveRenQiBaoService) ServiceManager.LJIIJ(ILiveRenQiBaoService.class)).renQiBaoMonitor("renqibao_live_entry", i, jSONObject);
    }
}
