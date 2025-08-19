package X;

import com.bytedance.android.ec.common.api.domainselect.IDomainSelect;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.anchorv4.data.api.ImageOCRApi;

/* renamed from: X.0D3M, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D3M {
    public static final /* synthetic */ C0D3M LIZ = new C0D3M();
    public static ImageOCRApi LIZIZ;

    static {
        String strSelectedHost;
        ECNetworkService eCNetworkService = ECNetworkService.INSTANCE;
        IDomainSelect iDomainSelect = (IDomainSelect) ECSdk.INSTANCE.getService(IDomainSelect.class);
        if (iDomainSelect != null) {
            strSelectedHost = iDomainSelect.selectedHost();
        } else {
            strSelectedHost = null;
        }
        LIZIZ = (ImageOCRApi) eCNetworkService.create(strSelectedHost, ImageOCRApi.class);
    }
}
