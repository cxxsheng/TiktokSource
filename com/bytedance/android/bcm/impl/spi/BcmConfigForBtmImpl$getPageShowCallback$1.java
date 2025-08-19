package com.bytedance.android.bcm.impl.spi;

import X.C14W9;
import X.C2300331EuC;
import X.C2303121Eyh;
import X.C2303171Eym;
import X.InterfaceC2303221Eyr;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.bcm.impl.BcmBusinessManager;
import com.bytedance.android.bcm.impl.BcmRecorder;
import com.bytedance.android.bcm.impl.chain.BcmChainProvider;
import com.bytedance.android.bcm.impl.chain.ChainUtilsKt;
import com.bytedance.android.bcm.impl.model.BcmPageInfo;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS215S1100000_39;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BcmConfigForBtmImpl$getPageShowCallback$1 implements InterfaceC2303221Eyr {
    @Override // X.InterfaceC2303221Eyr
    public final void LIZ(PageInfo pageInfo, JSONObject jSONObject) throws JSONException {
        Object objCreateFailure;
        Map<String, ? extends BcmParams> map;
        String btmPre = pageInfo.getBtmPre();
        ALogger.INSTANCE.bcm("BcmServiceImpl", false, new ALambdaS215S1100000_39(pageInfo, btmPre, 0));
        C2303121Eyh c2303121EyhLJJIIZI = BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIIZI();
        boolean z = true;
        if (c2303121EyhLJJIIZI.LIZJ() == 1) {
            String pageBtm = pageInfo.getPageBtm();
            if (c2303121EyhLJJIIZI.LJ() != 1) {
                z = false;
            }
            if (ChainUtilsKt.LIZIZ(pageBtm, z, c2303121EyhLJJIIZI.LIZ(), c2303121EyhLJJIIZI.LIZIZ())) {
                BcmRawChain bcmRawChainLIZJ = BcmChainProvider.LIZ.LIZJ(pageInfo, C2300331EuC.LIZ, c2303121EyhLJJIIZI.LIZLLL(), null, true);
                ChainUtilsKt.LIZ(bcmRawChainLIZJ);
                jSONObject.put("bcm_chain", bcmRawChainLIZJ.toJSON());
            }
        }
        if (!(pageInfo instanceof BcmPageInfo)) {
            return;
        }
        try {
            BcmParams bcmParams = new BcmParams();
            Map<String, BcmParams> pageParams = ((BcmPageInfo) pageInfo).getPageParams();
            if (pageParams != null) {
                for (Map.Entry<String, BcmParams> entry : pageParams.entrySet()) {
                    Lazy lazy = BcmBusinessManager.LIZ;
                    C2303171Eym c2303171Eym = (C2303171Eym) ((Map) BcmBusinessManager.LIZ.getValue()).get(entry.getKey());
                    if (c2303171Eym != null && c2303171Eym.LIZ) {
                        bcmParams.merge(entry.getValue());
                    }
                }
            }
            jSONObject.putOpt("btm_page_params", bcmParams.toJSON());
            boolean z2 = BcmRecorder.LIZ;
            C14W9 c14w9LJ = BcmRecorder.LJ(btmPre);
            BcmParams bcmParams2 = new BcmParams();
            if (c14w9LJ != null && (map = c14w9LJ.LIZIZ) != null) {
                for (Map.Entry<String, ? extends BcmParams> entry2 : map.entrySet()) {
                    Lazy lazy2 = BcmBusinessManager.LIZ;
                    C2303171Eym c2303171Eym2 = (C2303171Eym) ((Map) BcmBusinessManager.LIZ.getValue()).get(entry2.getKey());
                    if (c2303171Eym2 != null && c2303171Eym2.LIZ) {
                        bcmParams2.merge(entry2.getValue());
                    }
                }
            }
            jSONObject.putOpt("btm_pre_unit_params", bcmParams2.toJSON());
            Map<String, Object> eventParams = ((BcmPageInfo) pageInfo).getEventParams();
            if (eventParams != null) {
                for (Map.Entry<String, Object> entry3 : eventParams.entrySet()) {
                    jSONObject.put(entry3.getKey(), entry3.getValue());
                }
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bc.im.spi.BcmConfigForBtmImpl$getPageShowCallback$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALogger.INSTANCE.bcm("BcmServiceImpl", false, new ALambdaS833S0100000_2(thM1869exceptionOrNullimpl, 2));
        }
    }
}
