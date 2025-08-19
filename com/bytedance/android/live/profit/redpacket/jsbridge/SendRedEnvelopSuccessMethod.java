package com.bytedance.android.live.profit.redpacket.jsbridge;

import X.C1486680ogJ;
import X.C17PT;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public class SendRedEnvelopSuccessMethod extends BaseStatelessMethod<Params, Object> {

    public static final class Params {

        @SerializedName("delay_time")
        public String delayTime;

        @SerializedName("envelope_diamond")
        public String envelopeDiamond;

        @SerializedName("envelope_id")
        public String envelopeId;

        @SerializedName("envelope_type")
        public String envelopeType;

        @SerializedName("left_diamond")
        public String leftDiamond;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public Object invoke(Params params, CallContext callContext) {
        try {
            ((IRechargeService) ServiceManager.getService(IRechargeService.class)).rechargeCenter().setAvailableDiamonds(Integer.parseInt(params.leftDiamond));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.red.j.sen56", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("SendRedEnvelopSuccessMe", e);
        }
        ((C17PT) C1486680ogJ.LIZ(C17PT.class)).markAsOutOfDate(true);
        return null;
    }
}
