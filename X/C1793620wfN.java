package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.rtc.model.RtcRoomModel;
import com.tt.miniapp.component.nativeview.rtc.model.RtcRoomModelBuilder;

/* renamed from: X.0wfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1793620wfN {
    public final RtcRoomModel LIZ;

    public C1793620wfN(AbstractC1793650wfQ abstractC1793650wfQ, ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        try {
            this.LIZ = new RtcRoomModelBuilder(apiInvokeInfo.getJsonParams().toJson()).data();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.cp.apt.api.min15.ha.abs85", "<i", "java/lang/Exception", ProfileManager.VERSION);
            abstractC1793650wfQ.handleInnerException(e);
        }
    }
}
