package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qo0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568330qo0 extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "openAdPage";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Fragment fragmentLIZLLL;
        C1673830tYA<Object> c1673830tYA;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context contextLIZLLL = LIZLLL();
        if (contextLIZLLL == null) {
            iReturn.onFailed(1, "has not initialized context");
            return;
        }
        String strOptString = params.optString("web_url");
        String strOptString2 = params.optString("web_title");
        String strOptString3 = params.optString("lynx_url");
        String strOptString4 = params.optString("open_url");
        try {
            objCreateFailure = (WeChatMiniAppInfo) GsonUtil.fromJson(params.optString("wechat_mp_info"), WeChatMiniAppInfo.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.bri.lok3", "h", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        WeChatMiniAppInfo weChatMiniAppInfo = (WeChatMiniAppInfo) objCreateFailure;
        String strOptString5 = params.optString("mp_url");
        try {
            objCreateFailure2 = (C1566330qkm) GsonUtil.fromJson(params.optString("log_data"), C1566330qkm.class);
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.f.lok.bri.lok3", "h", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = null;
        }
        if (AdOpenUtilsService.LIZ().LJJIJIIJIL(contextLIZLLL, LIZJ(), weChatMiniAppInfo, strOptString4, strOptString5, strOptString3, strOptString, 38, (C1566330qkm) objCreateFailure2, 1, params.optJSONObject("arrange_method_weights"), strOptString2)) {
            if (CommonAdDataBaseUtils.LJJJZ(LIZJ())) {
                C1567810qnA c1567810qnA = this.LIZ;
                if (c1567810qnA != null) {
                    fragmentLIZLLL = c1567810qnA.LIZLLL();
                } else {
                    fragmentLIZLLL = null;
                }
                C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(fragmentLIZLLL, 6);
                if (c1673740tY1LIZ != null && (c1673830tYA = c1673740tY1LIZ.o) != null) {
                    c1673830tYA.setValue(null);
                }
            }
            iReturn.onSuccess("success");
            return;
        }
        iReturn.onFailed(1, "cannot open any page");
    }
}
