package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.ab.IABService;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import java.util.HashMap;
import org.json.JSONException;

/* renamed from: X.0g78, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1157350g78 extends XCoreBridgeMethod implements StatefulMethod {
    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return "luckycatRequestSettingsInfo";
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) throws JSONException {
        int intValue = XBaseParamModel.Companion.getIntValue(xReadableMap, "settings_type", 0);
        IABService iABService = ABServiceManager.get(ILuckyDogSettingsService.class);
        if ((intValue & 1) != 0 && (iABService instanceof ILuckyDogSettingsService)) {
            ((ILuckyDogCommonSettingsService) iABService).updateSettingIfNeededFromScene(ILuckyDogCommonSettingsService.Channel.STATIC, "fe_fetch");
        }
        if ((intValue & 2) != 0 && (iABService instanceof ILuckyDogSettingsService)) {
            ((ILuckyDogCommonSettingsService) iABService).updateSettingIfNeededFromScene(ILuckyDogCommonSettingsService.Channel.DYNAMIC, "fe_fetch");
        }
        if ((intValue & 4) != 0 && (iABService instanceof ILuckyDogSettingsService)) {
            ((ILuckyDogCommonSettingsService) iABService).updateSettingIfNeededFromScene(ILuckyDogCommonSettingsService.Channel.POLL, "fe_fetch");
        }
        XCoreBridgeMethod.onSuccess$default(this, callback, new HashMap(), null, 4, null);
    }
}
