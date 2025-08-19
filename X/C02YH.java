package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.host.IECABHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;

/* renamed from: X.02YH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02YH {
    public static final int LIZ() {
        Object value;
        Object rawValue;
        Object value2;
        IECABHostService iECHostABService;
        Object value3;
        Object value4;
        IECABHostService iECHostABService2;
        Object hostSettings = 1;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
            if (iEShoppingHostService == null || (iECHostABService2 = iEShoppingHostService.getIECHostABService()) == null || (value3 = iECHostABService2.getRawValue("inner_flow_presale_activity")) == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value4 = iShoppingPerfOptService.getValue("inner_flow_presale_activity", hostSettings, true)) == null) {
                        value4 = hostSettings;
                    }
                    value3 = OptSettingManager.getHostSettings("inner_flow_presale_activity", value4, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 == null || (value3 = iShoppingPerfOptService2.getValue("inner_flow_presale_activity", hostSettings, true)) == null) {
                        value3 = hostSettings;
                    }
                }
            }
            rawValue = OptSettingManager.getHostSettings("inner_flow_presale_activity", value3, hostSettings);
        } else {
            IEShoppingHostService iEShoppingHostService2 = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
            if (iEShoppingHostService2 == null || (iECHostABService = iEShoppingHostService2.getIECHostABService()) == null || (rawValue = iECHostABService.getRawValue("inner_flow_presale_activity")) == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService3 == null || (value2 = iShoppingPerfOptService3.getValue("inner_flow_presale_activity", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("inner_flow_presale_activity", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService4 != null && (value = iShoppingPerfOptService4.getValue("inner_flow_presale_activity", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                rawValue = hostSettings;
            }
        }
        return ((Number) rawValue).intValue();
    }
}
