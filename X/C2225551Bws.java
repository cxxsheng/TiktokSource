package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.random.RandomWrap;
import com.tt.miniapp.random.RandomWrapBuilder;

/* renamed from: X.1Bws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2225551Bws {
    public final RandomWrap LIZ;

    public C2225551Bws(AbstractC2225541Bwr abstractC2225541Bwr, ApiInvokeInfo apiInvokeInfo) {
        apiInvokeInfo.getApiName();
        try {
            this.LIZ = new RandomWrapBuilder(apiInvokeInfo.getJsonParams().toJson()).data();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.cp.apt.api.min15.ha.abs69", "<i", "java/lang/Exception", ProfileManager.VERSION);
            abstractC2225541Bwr.handleInnerException(e);
        }
    }
}
