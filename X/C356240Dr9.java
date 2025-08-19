package X;

import X.C355810DqS;
import X.InterfaceC354840Dot;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.shopping.api.host.CertResult;
import com.bytedance.android.shopping.api.host.CertStatus;
import com.bytedance.android.shopping.api.host.ICertResultCallback;
import com.bytedance.android.shopping.api.host.IECCertService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dr9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C356240Dr9<STATE extends InterfaceC354840Dot, PROPS extends C355810DqS> extends AbstractC354900Doz<STATE, PROPS> {
    public final String LIZIZ;

    @Override // X.AbstractC354900Doz
    public final String LIZLLL() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C356240Dr9(C355550Dq2<STATE, PROPS> containerContext) {
        super(containerContext);
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        this.LIZIZ = "selfDouyinVerify";
    }

    @Override // X.AbstractC354900Doz
    public final void LJ(final C354880Dox eventData) {
        Map<String, ? extends Object> mapEmptyMap;
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        Map<String, Object> mapLIZ = eventData.LIZ();
        Object obj = null;
        if (mapLIZ != null) {
            obj = mapLIZ.get("sdk_params");
        }
        if (!(obj instanceof Map) || (mapEmptyMap = (Map) obj) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        IECCertService certService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getCertService();
        if (certService != null) {
            certService.startCertFlow(this.LIZ.LJFF.getContainerContext(), mapEmptyMap, new ICertResultCallback() { // from class: X.0DrA
                @Override // com.bytedance.android.shopping.api.host.ICertResultCallback
                public final void onCertResult(CertResult certResult) {
                    CertStatus status;
                    CertStatus status2 = null;
                    if (certResult != null) {
                        status2 = certResult.getStatus();
                    }
                    if (status2 != null) {
                        CertStatus status3 = certResult.getStatus();
                        if (status3 == null || status3.getCertStatus() != 0) {
                            eventData.LIZLLL().LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("verify_status", 3)), this.LIZIZ);
                            eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
                            return;
                        }
                    } else {
                        if (certResult != null) {
                        }
                        eventData.LIZLLL().LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("verify_status", 0)), this.LIZIZ);
                        eventData.LIZIZ(new C354910Dp0(20, "实名认证失败，其他场景", null, false, true));
                    }
                    CertStatus status4 = certResult.getStatus();
                    if (status4 != null && Integer.valueOf(status4.getManualStatus()) != null && (certResult == null || (status = certResult.getStatus()) == null || status.getManualStatus() != 0)) {
                        eventData.LIZLLL().LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("verify_status", 1)), this.LIZIZ);
                        eventData.LIZIZ(new C354910Dp0(20, "实名认证失败，为审核状态", null, false, true));
                        return;
                    }
                    eventData.LIZLLL().LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("verify_status", 0)), this.LIZIZ);
                    eventData.LIZIZ(new C354910Dp0(20, "实名认证失败，其他场景", null, false, true));
                }
            });
        }
    }
}
