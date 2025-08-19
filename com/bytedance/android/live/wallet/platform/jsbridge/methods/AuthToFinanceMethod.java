package com.bytedance.android.live.wallet.platform.jsbridge.methods;

import O.O;
import X.C1295704vQ;
import X.C1414650mo8;
import X.C1414670moA;
import X.C20878916gK;
import X.C21160317kc;
import X.C21163017l3;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class AuthToFinanceMethod extends BaseStatefulMethod<C1414650mo8, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void onTerminate() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$invoke$0(boolean z) throws JSONException {
        if (z) {
            callBack(0, null);
        } else {
            callBack(2, null);
        }
    }

    private boolean isValid(C1414650mo8 c1414650mo8) {
        if (c1414650mo8 != null && !TextUtils.isEmpty(c1414650mo8.LIZIZ) && !TextUtils.isEmpty(c1414650mo8.LIZ) && !TextUtils.isEmpty(c1414650mo8.LIZJ) && !TextUtils.isEmpty(c1414650mo8.LIZLLL)) {
            return true;
        }
        return false;
    }

    private void callBack(int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", 1);
            jSONObject.put("status_code", i);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str);
            }
            finishWithResult(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.wal.pla.j.met1.aut69", "calbac", "java/lang/Exception", ProfileManager.VERSION);
            C20878916gK.LJ("AuthToFinanceMethod", O.C("jsb call back error occurs  ", e.getMessage()));
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void invoke(C1414650mo8 c1414650mo8, CallContext callContext) throws JSONException {
        if ((callContext.getContext() instanceof Activity) && isValid(c1414650mo8)) {
            C21160317kc.LIZIZ(C21163017l3.LIZIZ()).LJJIJL(C1295704vQ.LIZ(callContext.getContext()), c1414650mo8, new C1414670moA(this));
        } else {
            callBack(3, "参数错误");
        }
    }
}
