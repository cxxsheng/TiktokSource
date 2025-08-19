package X;

import com.bytedance.android.ec.common.api.domainselect.IDomainSelect;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.anchorv4.data.api.ImageOCRApi;
import com.bytedance.android.shopping.anchorv4.dto.ImageOCRResponseDTO;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0D3L, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D3L {
    public static final C0D3L LIZ = new C0D3L();

    public static Observable LIZ(List list) {
        String strSelectedHost;
        ImageOCRApi.LIZ.getClass();
        if (C0D3M.LIZIZ == null) {
            ECNetworkService eCNetworkService = ECNetworkService.INSTANCE;
            IDomainSelect iDomainSelect = (IDomainSelect) ECSdk.INSTANCE.getService(IDomainSelect.class);
            if (iDomainSelect != null) {
                strSelectedHost = iDomainSelect.selectedHost();
            } else {
                strSelectedHost = null;
            }
            C0D3M.LIZIZ = (ImageOCRApi) eCNetworkService.create(strSelectedHost, ImageOCRApi.class);
        }
        Observable<ImageOCRResponseDTO> observableSubscribeOn = C0D3M.LIZIZ.requestImageOCR(new JSONArray((Collection) list).toString()).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return SchedulerUtilKt.io2main(observableSubscribeOn);
    }
}
