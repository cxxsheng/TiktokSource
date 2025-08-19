package X;

import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.abscontainer.arch.core.starter.PageInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DpW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355230DpW extends C355810DqS implements InterfaceC354650Doa, InterfaceC356160Dr1, InterfaceC356520Drb {
    public final C356300DrF LJ;
    public final Map<String, Object> LJFF;
    public final String LJI;
    public final String LJII;

    public C355230DpW() {
        throw null;
    }

    @Override // X.InterfaceC356520Drb
    public final String LIZ() {
        return this.LJII;
    }

    @Override // X.InterfaceC356160Dr1
    public final Map<String, Object> getApiParams() {
        return this.LJFF;
    }

    @Override // X.InterfaceC354650Doa
    public final String getProductID() {
        return this.LJI;
    }

    public C355230DpW(C356440DrT btmInfo, PageInfo pageInfo, C356300DrF uiProps, C356330DrI yataProps, C356050Dqq sliceProps, String productID, String skuSessionID) {
        String strValueOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
        Intrinsics.checkNotNullParameter(uiProps, "uiProps");
        Intrinsics.checkNotNullParameter(yataProps, "yataProps");
        Intrinsics.checkNotNullParameter(sliceProps, "sliceProps");
        Intrinsics.checkNotNullParameter(productID, "productID");
        Intrinsics.checkNotNullParameter(skuSessionID, "skuSessionID");
        super(pageInfo, btmInfo, sliceProps, yataProps);
        this.LJ = uiProps;
        this.LJFF = linkedHashMap;
        this.LJI = productID;
        this.LJII = skuSessionID;
        linkedHashMap.put("b_type_new", Integer.valueOf(C355660DqD.LIZ()));
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isSaas()) {
            strValueOf = String.valueOf(C355660DqD.LIZ);
        } else {
            strValueOf = "3";
        }
        linkedHashMap.put("sub_b_type", strValueOf);
        String queryParam = pageInfo.getSchemaModel().getQueryParam("shape");
        linkedHashMap.put("buy_render_shape", queryParam == null ? "" : queryParam);
        if (eCAppInfoService.isSaas()) {
            String strLIZIZ = C355660DqD.LIZIZ();
            linkedHashMap.put("webcast_appid", strLIZIZ != null ? strLIZIZ : "");
        }
    }
}
