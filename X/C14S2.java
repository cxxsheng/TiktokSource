package X;

import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ecom.bcm.track.api.p007const.AppendScene;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.14S2, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14S2 {
    String appendEntranceInfo(IBtmModel iBtmModel, String str, AppendScene appendScene);

    JSONObject appendEntranceInfo(IBtmModel iBtmModel, JSONObject jSONObject, AppendScene appendScene);

    Map<String, Object> appendEventParams(PageFinder pageFinder, Map<String, ? extends Object> map);

    void appendPageParams(PageFinder pageFinder, BcmParams bcmParams);

    String extractRealUrl(String str);

    String getBcmChainForGlobalProps(Map<String, Object> map);

    InterfaceC1292380jcv getBcmChainInvalidChecker();

    String getBcmChainWithStandardContent(IBtmModel iBtmModel);

    String getBcmChainWithStandardContent(PageFinder pageFinder);

    JSONObject getBcmInfoForGlobalProps(Map<String, Object> map);

    String getCompressedBcmChain(String str, Boolean bool, String str2);

    Map<String, String> getExtraLogParamsForSendLogV3(String str, Map<String, String> map, View view);

    void init();

    BcmParams parseBcmParamsFromLink(String str);

    void setPageParams(PageFinder pageFinder, BcmParams bcmParams);

    void setUnitParams(PageFinder pageFinder, BcmParams bcmParams);
}
