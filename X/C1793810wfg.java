package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.api.VideoModelWrapBuilder;

/* renamed from: X.0wfg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1793810wfg {
    public final VideoModelWrap LIZ;

    public C1793810wfg(AbstractC1793820wfh abstractC1793820wfh, ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        try {
            this.LIZ = new VideoModelWrapBuilder(apiInvokeInfo.getJsonParams().toJson()).data();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.cp.apt.api.min15.ha.abs112", "<i", "java/lang/Exception", ProfileManager.VERSION);
            abstractC1793820wfh.handleInnerException(e);
        }
    }
}
