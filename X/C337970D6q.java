package X;

import com.bytedance.android.ec.common.api.domainselect.IDomainSelect;
import com.bytedance.android.ec.common.impl.sku.repository.api.NewSkuApi;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0D6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337970D6q {
    public static final /* synthetic */ C337970D6q LIZ = new C337970D6q();
    public static final NewSkuApi LIZIZ;

    static {
        String strSelectedHost;
        ECNetworkService eCNetworkService = ECNetworkService.INSTANCE;
        IDomainSelect iDomainSelect = (IDomainSelect) ECSdk.INSTANCE.getService(IDomainSelect.class);
        if (iDomainSelect == null || (strSelectedHost = iDomainSelect.selectedHost()) == null || StringsKt__StringsKt.trim((CharSequence) strSelectedHost).toString().length() <= 0) {
            strSelectedHost = "https://aweme.snssdk.com";
        }
        LIZIZ = (NewSkuApi) eCNetworkService.create(strSelectedHost, NewSkuApi.class);
    }
}
