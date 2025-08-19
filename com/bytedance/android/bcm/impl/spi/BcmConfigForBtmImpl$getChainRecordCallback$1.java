package com.bytedance.android.bcm.impl.spi;

import X.C14W9;
import X.InterfaceC2303041EyZ;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.impl.BcmRecorder;
import com.bytedance.android.bcm.impl.BcmServiceImpl;
import com.bytedance.android.bcm.impl.model.BcmPageInfo;
import com.bytedance.android.bcm.impl.monitor.BcmApiCallMonitor;
import com.bytedance.android.bcm.impl.paramcheck.BcmParamsChecker;
import com.bytedance.android.bcm.impl.paramcheck.BcmRuleStore;
import com.bytedance.android.bcm.impl.paramcheck.UnitCheckItem;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS134S1000000_41;
import kotlin.jvm.internal.ALambdaS217S1100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class BcmConfigForBtmImpl$getChainRecordCallback$1 implements InterfaceC2303041EyZ {
    @Override // X.InterfaceC2303041EyZ
    public final void LIZ(String str, PageInfo pageInfo, BcmParams bcmParams, Object obj) {
        Map<String, BcmParams> unitParams;
        String simpleName;
        if (bcmParams != null && (pageInfo instanceof BcmPageInfo)) {
            BcmApiCallMonitor.LIZ(bcmParams, null, "createJumpSourceBtmToken", "ecom_entrance");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ecom_entrance", bcmParams);
            BtmSetting btmSetting = BtmSetting.LIZLLL;
            if (btmSetting.LIZIZ().LIZJ().LJFF().LIZ() == 1) {
                BcmRuleStore bcmRuleStore = BcmParamsChecker.LIZ;
                BcmParams bcmParamsCopy = bcmParams.copy();
                if (obj != null) {
                    simpleName = obj.getClass().getSimpleName();
                } else {
                    simpleName = "page is null";
                }
                Intrinsics.checkExpressionValueIsNotNull(simpleName, "if(page != null) page::c…eName else \"page is null\"");
                BcmParamsChecker.LIZ(new UnitCheckItem(str, simpleName, bcmParamsCopy));
            }
            BcmServiceImpl.INSTANCE.checkBcmBizAndKey(pageInfo, "ecom_entrance", bcmParams, "createJumpSourceBtmToken", str);
            if (btmSetting.LIZIZ().LIZLLL().LJIJI() == 1 && (unitParams = ((BcmPageInfo) pageInfo).getUnitParams()) != null) {
                unitParams.put("ecom_entrance", bcmParams.copy());
            }
            C14W9 c14w9 = new C14W9(((BcmPageInfo) pageInfo).getPageParams(), linkedHashMap);
            boolean z = BcmRecorder.LIZ;
            BcmRecorder.LJFF(str, c14w9);
            return;
        }
        boolean z2 = BcmRecorder.LIZ;
        C14W9 c14w9LJ = BcmRecorder.LJ(str);
        if (c14w9LJ != null) {
            ALogger.INSTANCE.bcm("BcmServiceImpl", false, new ALambdaS217S1100000_41(str, c14w9LJ, 0));
        } else {
            if (pageInfo instanceof BcmPageInfo) {
                C14W9 c14w9Snapshot = ((BcmPageInfo) pageInfo).snapshot();
                BcmRecorder.LJFF(str, c14w9Snapshot);
                ALogger.INSTANCE.bcm("BcmServiceImpl", false, new ALambdaS217S1100000_41(str, c14w9Snapshot, 1));
                return;
            }
            ALogger.INSTANCE.bcm("BcmServiceImpl", false, new ALambdaS134S1000000_41(str, 0));
        }
    }
}
