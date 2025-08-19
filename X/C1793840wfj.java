package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModel;
import com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModelBuilder;

/* renamed from: X.0wfj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1793840wfj {
    public final LivePlayerModel LIZ;

    public C1793840wfj(AbstractC1793830wfi abstractC1793830wfi, ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        try {
            this.LIZ = new LivePlayerModelBuilder(apiInvokeInfo.getJsonParams().toJson()).data();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.cp.apt.api.min15.ha.abs108", "<i", "java/lang/Exception", ProfileManager.VERSION);
            abstractC1793830wfi.handleInnerException(e);
        }
    }
}
