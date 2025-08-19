package com.bytedance.android.btm.impl.pageshow;

import X.C1F0B;
import X.C1F0R;
import X.C2303321Ez1;
import X.C2304101F0r;
import com.bytedance.android.btm.api.BtmThreadExecutor;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.EventModelV3;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.pageshow.EnterPageLog;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.startnode.StartNodeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class EnterPageLog {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final PageInfo pageInfo, final ResumeFuncOrigin resumeFuncOrigin) {
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJJIJIIJI() == 1) {
            C1F0B.LIZ.put(pageInfo.getPageShowId(), pageInfo);
        }
        BtmThreadExecutor.DefaultImpls.submitCPUTask$default(C2304101F0r.LJ, new Runnable() { // from class: com.bytedance.android.btm.impl.pageshow.EnterPageLog$sendEnterPageEvent$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str;
                JSONArray jSONArray;
                int length;
                PageShowLog pageShowLog = PageShowLog.LIZLLL;
                PageInfo pageInfo2 = pageInfo;
                pageShowLog.getClass();
                JSONObject jSONObjectLJI = PageShowLog.LJI(pageInfo2);
                ResumeFuncOrigin resumeFuncOrigin2 = resumeFuncOrigin;
                if (Intrinsics.areEqual(pageInfo.getFirstShow(), Boolean.TRUE)) {
                    if (resumeFuncOrigin2 == ResumeFuncOrigin.HybridRegister) {
                        str = "h5_init";
                    } else {
                        str = "init";
                    }
                } else {
                    str = "default";
                }
                jSONObjectLJI.putOpt("type", str);
                ALogger.INSTANCE.btmEvent("enterPage", false, new ALambdaS881S0100000_50(jSONObjectLJI, 50));
                if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIIJ() == 0) {
                    C2303321Ez1.LJFF.LIZ().onEventV3(new EventModelV3("btm_enter_page", jSONObjectLJI));
                }
                PageInfo pageInfo3 = pageInfo;
                try {
                    if (jSONObjectLJI.optInt("first_show") == 1) {
                        int iOptInt = jSONObjectLJI.optInt("from_unknown");
                        JSONObject jSONObjectOptJSONObject = jSONObjectLJI.optJSONObject("from_unknown_info");
                        if (jSONObjectOptJSONObject != null) {
                            jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObjectOptJSONObject, "pages_name");
                            if (jSONArray != null) {
                                length = jSONArray.length();
                            }
                            EnterPageParamsChecker.LIZ(pageInfo3, iOptInt, jSONArray, length);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        }
                        jSONArray = null;
                        length = 0;
                        EnterPageParamsChecker.LIZ(pageInfo3, iOptInt, jSONArray, length);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pageshow.EnterPageParamsChecker", "chp", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }, false, 2, null);
    }

    public static void LIZIZ(PageInfo pageInfo, final ResumeFuncOrigin resumeFuncOrigin) {
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btm("EnterPageLog_show", false, new ALambdaS564S0200000_39(resumeFuncOrigin, pageInfo, 9));
        String pageBtm = pageInfo.getPageBtm();
        if (pageBtm != null && pageBtm.length() != 0) {
            if (pageInfo.getHasSendEnterPage()) {
                aLogger.btm("EnterPageLog_show", false, AFLambdaS348S0000000_50.get$arr$(159));
                return;
            }
            pageInfo.setHasSendEnterPage(true);
            final PageInfo pageInfoCopy = pageInfo.copy();
            BtmSetting btmSetting = BtmSetting.LIZLLL;
            if (btmSetting.LIZIZ().LIZIZ().LJJIJIIJI() == 2) {
                C1F0B.LIZ.put(pageInfoCopy.getPageShowId(), pageInfoCopy);
            }
            StartNodeInfo startNodeInfo = StartNodeManager.LIZ;
            if (startNodeInfo != null && !startNodeInfo.getExpire() && ((StartNodeManager.LIZJ == null || StartNodeManager.LIZLLL == null) && btmSetting.LIZIZ().LIZJ().LJIIZILJ())) {
                aLogger.btm("EnterPageLog_show", false, AFLambdaS348S0000000_50.get$arr$(BalanceExecutionNormalLow.ID));
                StartNodeManager.LJII.add(new C1F0R() { // from class: X.1F03
                    @Override // X.C1F0R
                    public final void LIZ() {
                        EnterPageLog.LIZ(pageInfoCopy, resumeFuncOrigin);
                        StartNodeManager.LJII.remove(this);
                    }
                });
                return;
            }
            LIZ(pageInfoCopy, resumeFuncOrigin);
        }
    }
}
