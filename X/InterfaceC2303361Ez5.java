package X;

import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* renamed from: X.1Ez5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public interface InterfaceC2303361Ez5 {
    void appendPageParams(PageFinder pageFinder, String str, BcmParams bcmParams);

    void appendUnitParams(PageFinder pageFinder, String str, BcmParams bcmParams);

    void configBusiness(String str, C2303171Eym c2303171Eym);

    BcmRawChain getBcmChainByBtmModel(BtmModel btmModel, List<String> list, int i, boolean z);

    BcmRawChain getBcmChainByFinder(PageFinder pageFinder, List<String> list, int i, boolean z);

    BcmRawChain getBcmChainByToken(String str, List<String> list, int i, boolean z);

    List<Object> getBcmParamValues(String str, String str2);

    void init();

    @Deprecated(message = "DO NOT USE", replaceWith = @ReplaceWith(expression = "registerBcmParamsChecker", imports = {}))
    void registerExtraChecker(InterfaceC2302101Ex3 interfaceC2302101Ex3);

    boolean registerPageParamsProvider(PageFinder pageFinder, InterfaceC1175480gaN interfaceC1175480gaN);

    void setBcmPageParams(PageFinder pageFinder, BcmParams bcmParams, boolean z);

    boolean setBcmParams(PageFinder pageFinder, Map<String, ? extends Object> map);

    boolean setBcmParamsV2(PageFinder pageFinder, Map<String, ? extends Object> map);

    void setPageEventParams(PageFinder pageFinder, Map<String, ? extends Object> map);

    void setPageParams(PageFinder pageFinder, String str, BcmParams bcmParams);

    void setUnitParams(PageFinder pageFinder, String str, BcmParams bcmParams);

    void setUnitParamsV2(PageFinder pageFinder, Map<String, ? extends Object> map);
}
