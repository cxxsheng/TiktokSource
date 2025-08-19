package X;

import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.model.TokenModel;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.ecom.bcm.track.api.p007const.AppendScene;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Dh1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349960Dh1 {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ(String str, String pageType, JSONObject jSONObject) {
        AppendScene appendScene;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        TokenModel tokenModel = new TokenModel(str);
        if (Intrinsics.areEqual(pageType, "ultimateBuyNow")) {
            appendScene = AppendScene.UltimateBuy;
        } else {
            appendScene = AppendScene.UnKnown;
        }
        return EcomBcmTracker.appendEntranceInfoWhenBuyNow(tokenModel, jSONObject, appendScene);
    }

    public static String LIZIZ(PageFinder pageFinder, String btm, Map map, int i, boolean z) {
        JSONObject json;
        Intrinsics.checkNotNullParameter(btm, "btm");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmModel btmModel = new BtmModel();
        btmModel.setBtm(btm);
        btmModel.setBcm(BcmParams.Companion.fromMap(map));
        if (pageFinder != null) {
            btmModel.setPageFinder(pageFinder);
        }
        BcmRawChain bcmChainByBtmModel = btmSDK.getBcmChainByBtmModel(btmModel, i, z);
        if (bcmChainByBtmModel != null && (json = bcmChainByBtmModel.toJSON()) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
        }
        return null;
    }
}
