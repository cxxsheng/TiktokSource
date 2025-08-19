package X;

import com.bytedance.android.ec.common.api.domainselect.IDomainSelect;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.anchorv4.data.api.AnchorV4Api;

/* renamed from: X.0CyA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335110CyA {
    public static final /* synthetic */ C335110CyA LIZ = new C335110CyA();
    public static final AnchorV4Api LIZIZ;

    static {
        String strSelectedHost;
        ECNetworkService eCNetworkService = ECNetworkService.INSTANCE;
        IDomainSelect iDomainSelect = (IDomainSelect) ECSdk.INSTANCE.getService(IDomainSelect.class);
        if (iDomainSelect == null || (strSelectedHost = iDomainSelect.selectedHost()) == null) {
            strSelectedHost = "https://ecom.snssdk.com";
        }
        LIZIZ = (AnchorV4Api) eCNetworkService.create(strSelectedHost, AnchorV4Api.class);
    }
}
