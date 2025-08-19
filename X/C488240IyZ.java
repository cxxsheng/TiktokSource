package X;

import android.app.Activity;
import android.app.Dialog;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.IJoinCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.FollowService;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.callback.FollowResult;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.MediaGetModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.follow.MicroGameFollowDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IyZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488240IyZ {
    public boolean LIZ = true;
    public final FollowResult LIZIZ;

    public C488240IyZ(FollowResult followResult) {
        this.LIZIZ = followResult;
    }

    public final void LIZ(int i, String str) {
        FollowResult followResult = this.LIZIZ;
        if (followResult == null) {
            return;
        }
        followResult.callBackResult(i, str);
    }

    public final Dialog LIZIZ(Activity activity, String str) {
        if (activity == null) {
            return null;
        }
        final Dialog loadingDialog = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getLoadingDialog(activity, str);
        BdpPool.postMain(1000L, new Runnable() { // from class: X.0Iyf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.b.LIZ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(loadingDialog);
                }
            }
        });
        return loadingDialog;
    }

    public final void LIZJ(final Activity activity, final BdpAppContext bdpAppContext) {
        if (!NetUtil.isNetworkAvailable(activity)) {
            LIZ(3, "no network");
            return;
        }
        Chain<Object> chainCreate = Chain.create();
        chainCreate.runOnMain();
        Chain chainJoin = chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, Object>() { // from class: X.0Iyc
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                C488240IyZ c488240IyZ = this.LIZIZ;
                c488240IyZ.LIZ = true;
                flow.put("dialogKey", c488240IyZ.LIZIZ(activity, ResUtils.getString(R.string.__res_0x7f115ae0)));
                return null;
            }
        }).join((IJoinCall<N, N>) new IJoinCall() { // from class: X.0IfN
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public final Chain call(Object obj, Flow flow) {
                return new C476210IfA(bdpAppContext).requestMediaGet();
            }
        });
        chainJoin.runOnMain();
        Chain map = chainJoin.map(new ICnCall<NetResult<MediaGetModel>, NetResult<MediaGetModel>>() { // from class: X.0IyY
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final NetResult<MediaGetModel> call(NetResult<MediaGetModel> netResult, Flow flow) {
                this.LIZ.LIZ = false;
                Dialog dialog = (Dialog) flow.get("dialogKey");
                if (dialog != null && dialog.isShowing()) {
                    BdpPool.postMain(new RunnableC488320Iyh(dialog));
                }
                return netResult;
            }
        });
        map.runOnCPU();
        map.map(new ICnCall<NetResult<MediaGetModel>, Object>() { // from class: X.0IyU
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(NetResult<MediaGetModel> netResult, Flow flow) {
                String strOptString;
                NetResult<MediaGetModel> netResult2 = netResult;
                MediaGetModel mediaGetModel = netResult2.data;
                if (mediaGetModel != null) {
                    JSONObject jSONObject = mediaGetModel.data;
                    final C488340Iyj c488340Iyj = new C488340Iyj();
                    c488340Iyj.LIZ = jSONObject.optString("avatar_url");
                    c488340Iyj.LIZIZ = jSONObject.optString("name");
                    c488340Iyj.LIZJ = jSONObject.optString(MiPushMessage.KEY_DESC);
                    jSONObject.optString("user_decoration");
                    String strOptString2 = jSONObject.optString("user_auth_info");
                    this.LIZJ.getClass();
                    if (!TextUtils.isEmpty(strOptString2)) {
                        try {
                            strOptString = new JSONObject(strOptString2).optString("auth_type");
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.fo.fol40", "gaut1ty", "org/json/JSONException", ProfileManager.VERSION);
                            AppBrandLogger.eWithThrowable("FollowMethodImpl", "error", e);
                        }
                    } else {
                        strOptString = "";
                    }
                    c488340Iyj.LIZLLL = strOptString;
                    final C488240IyZ c488240IyZ = this.LIZJ;
                    final BdpAppContext bdpAppContext2 = bdpAppContext;
                    final Activity activity2 = activity;
                    c488240IyZ.getClass();
                    if (activity2 == null) {
                        AppBrandLogger.d("FollowMethodImpl", "activity == null || callBack == null || userInfo == null");
                        return null;
                    }
                    AppBrandLogger.d("FollowMethodImpl", "getCurrentFollowStateAndShowDialog");
                    Chain<NetResult<Boolean>> chainCheckFollowState = ((FollowService) bdpAppContext2.getService(FollowService.class)).checkFollowState();
                    chainCheckFollowState.runOnMain();
                    chainCheckFollowState.map((ICnCall<NetResult<Boolean>, N>) new ICnCall<NetResult<Boolean>, Object>() { // from class: X.0IyW
                        @Override // com.bytedance.bdp.appbase.chain.ICnCall
                        public final Object call(NetResult<Boolean> netResult3, Flow flow2) {
                            boolean zBooleanValue;
                            C488240IyZ c488240IyZ2 = c488240IyZ;
                            BdpAppContext bdpAppContext3 = bdpAppContext2;
                            Activity activity3 = activity2;
                            C488340Iyj c488340Iyj2 = c488340Iyj;
                            Boolean bool = netResult3.data;
                            if (bool == null) {
                                zBooleanValue = false;
                            } else {
                                zBooleanValue = bool.booleanValue();
                            }
                            c488240IyZ2.getClass();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(new MicroGameFollowDialog(activity3, bdpAppContext3, c488340Iyj2, zBooleanValue, new C488200IyV(c488240IyZ2, bdpAppContext3, activity3)));
                            new C473260IaP("mp_follow_show", bdpAppContext3, null, null).LIZ();
                            return null;
                        }
                    }).start();
                    return null;
                }
                ErrorInfo errorInfo = netResult2.errInfo;
                int i = errorInfo.errCode;
                if (i == DefLocalErrorCode.netNotAvailableError.code) {
                    this.LIZJ.LIZ(3, "no network");
                    return null;
                }
                if (i == DefLocalErrorCode.resultParseError.code) {
                    this.LIZJ.LIZ(2, "response json parse error");
                    return null;
                }
                if (errorInfo.isServerErrCode) {
                    AppBrandLogger.d("FollowMethodImpl", "getUserInfo error not 0");
                    C488240IyZ c488240IyZ2 = this.LIZJ;
                    ErrorInfo errorInfo2 = netResult2.errInfo;
                    c488240IyZ2.LIZ(errorInfo2.errCode + 20, errorInfo2.msg);
                    return null;
                }
                AppBrandLogger.d("FollowMethodImpl", "getUserInfo response null");
                this.LIZJ.LIZ(2, "response null");
                return null;
            }
        }).start();
    }
}
