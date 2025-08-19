package X;

import android.content.DialogInterface;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.share.BdpShareCallback;
import com.byted.mgl.merge.service.api.share.BdpShareService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.RequestCompleteSpringFestivalTaskModel;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.experiment.MiniGameHLGConfig;
import com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester;
import com.minigame.merge.miniapphost.game.IGameModuleManagerService;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wz4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1805830wz4 extends AbstractC1805820wz3 {
    public C1806160wzb LJIL;
    public final ShareRequester LJJ;

    public final void LJJI() {
        new C1805910wzC(new C1805990wzK(this), this, this.LJIIIIZZ, new InterfaceC1805810wz2() { // from class: X.0wza
            @Override // X.InterfaceC1805810wz2
            public final void LIZ(String str, String str2) {
            }

            @Override // X.InterfaceC1805810wz2
            public final void onShow(DialogInterface dialogInterface) {
            }

            @Override // X.InterfaceC1805810wz2
            public final void onCancel(DialogInterface dialogInterface) {
                this.LIZ.LJIILL();
            }
        }).LIZIZ(this.LIZ, this.LJIILJJIL, AbstractC1805820wz3.LJIJJ);
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onProcess(BdpShareCallback.ProcessResult processResult) {
        C1806160wzb c1806160wzb;
        if (C1806020wzN.LIZ[processResult.ordinal()] == 1 && (c1806160wzb = this.LJIL) != null) {
            c1806160wzb.LIZIZ = "fail";
        }
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onCancel(String str) {
        if (this.LIZIZ) {
            C482310Ip0.LJJIZ(this.LIZ, LJIIJJI(str), AbstractC1805820wz3.LJIJJ, LJIIIZ(), LJIIJ(), "cancel", "", "", 0);
        } else {
            LJIL("cancel", "", "", false, false);
        }
        LIZIZ();
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        if (shareInfoModel != null) {
            this.LJJ.LJII(shareInfoModel.shareToken);
        }
        ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).registerShareCallback(null);
    }

    @Override // X.AbstractC1805820wz3, com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onSuccess(String str, JSONArray jSONArray) {
        if (this.LIZIZ) {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                try {
                    jSONObject = new JSONObject(str);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.ms.api15", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parse share result json err:");
                    sb.append(e);
                    BdpLogger.e("apiShareMessageDirectly", StringBuilderCache.release(sb));
                }
            }
            C482310Ip0.LJJIZ(this.LIZ, LJIIJJI(str), AbstractC1805820wz3.LJIJJ, LJIIIZ(), LJIIJ(), "success", jSONObject.optString("share_type"), jSONObject.optString("to_user_id"), jSONObject.optInt("share_num"));
            if (!TextUtils.isEmpty(str)) {
                LJIJ(str);
            } else {
                LJ();
            }
        } else if (!TextUtils.isEmpty(str)) {
            LJIJ(str);
        } else {
            LJ();
        }
        ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).registerShareCallback(null);
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onFail(String str, JSONArray jSONArray) {
        String[] strArr;
        String str2 = str;
        int length = 0;
        if (TextUtils.isEmpty(str2)) {
            str2 = String.format("unknown error on method %s stack:%s", "onFail", C0JON.LIZJ(new Throwable(), 1));
        }
        LIZLLL(str2);
        if (this.LIZIZ) {
            if (jSONArray != null && jSONArray.length() != 0) {
                strArr = new String[2];
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                        int iOptInt = jSONObject.optInt("contact_type", -1);
                        if (iOptInt == 0) {
                            int iOptInt2 = jSONObject.optInt("followStatus", 0);
                            if (sb.length() > 0) {
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                            if (iOptInt2 != 1) {
                                if (iOptInt2 == 2) {
                                    sb.append("friends");
                                } else {
                                    sb.append("strangers");
                                }
                            } else if (jSONObject.optInt("followerStatus", 0) == 1) {
                                sb.append("fans");
                            } else {
                                sb.append("follow");
                            }
                            sb2.append(jSONObject.optString("to_user_id", ""));
                        } else if (iOptInt == 1) {
                            if (sb.length() > 0) {
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                            sb.append("chat");
                            sb2.append(jSONObject.optString("to_user_id", ""));
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.ms.api15", "gimuse3ids", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("IMuser json parser error：");
                        sb3.append(e);
                        BdpLogger.e("apiShareMessageDirectly", StringBuilderCache.release(sb3));
                    }
                }
                strArr[0] = sb.toString();
                strArr[1] = sb2.toString();
            } else {
                strArr = new String[]{"", ""};
            }
            BdpAppContext bdpAppContext = this.LIZ;
            String strLJIIJJI = LJIIJJI(null);
            String str3 = AbstractC1805820wz3.LJIJJ;
            String strLJIIIZ = LJIIIZ();
            String strLJIIJ = LJIIJ();
            String str4 = strArr[0];
            String str5 = strArr[1];
            if (jSONArray != null) {
                length = jSONArray.length();
            }
            C482310Ip0.LJJIZ(bdpAppContext, strLJIIJJI, str3, strLJIIIZ, strLJIIJ, "fail", str4, str5, length);
        } else {
            LJIL("fail", "", "", false, false);
        }
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        if (shareInfoModel != null) {
            this.LJJ.LJII(shareInfoModel.shareToken);
        }
        ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).registerShareCallback(null);
    }

    public C1805830wz4(BdpAppContext bdpAppContext, ShareInfoModel shareInfoModel, ExtendDataFetchListener extendDataFetchListener) {
        super(bdpAppContext, shareInfoModel, extendDataFetchListener);
        this.LJJ = new ShareRequester(bdpAppContext);
    }

    public final void LJIL(String str, String str2, String str3, boolean z, boolean z2) {
        Integer num;
        String str4;
        String str5;
        JSONObject jSONObject;
        String strLIZLLL;
        String strLIZ;
        String strLIZIZ;
        SchemaInfo schemeInfo;
        C1806160wzb c1806160wzb = this.LJIL;
        if (c1806160wzb != null) {
            num = c1806160wzb.LIZ;
            str4 = c1806160wzb.LIZIZ;
        } else {
            num = null;
            str4 = null;
        }
        if (this.LJIJI.booleanValue()) {
            str5 = "quick";
        } else {
            str5 = LiveAudienceAvatarConfig.DEFAULT;
        }
        int iLJI = 0;
        try {
            jSONObject = new JSONObject(str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ms.api15", "opubfin1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("apiShareMessageDirectly", e);
            jSONObject = new JSONObject();
        }
        BdpAppContext bdpAppContext = this.LIZ;
        String str6 = AbstractC1805820wz3.LJIJJ;
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        if (shareInfoModel == null) {
            strLIZLLL = "";
        } else {
            strLIZLLL = C1805910wzC.LIZLLL(shareInfoModel);
        }
        ShareInfoModel shareInfoModel2 = this.LJIILJJIL;
        if (shareInfoModel2 != null && LJIILJJIL()) {
            strLIZ = shareInfoModel2.getExtra().LIZ();
        } else {
            strLIZ = null;
        }
        ShareInfoModel shareInfoModel3 = this.LJIILJJIL;
        if (shareInfoModel3 != null && LJIILJJIL()) {
            strLIZIZ = shareInfoModel3.getExtra().LIZIZ();
        } else {
            strLIZIZ = null;
        }
        ShareInfoModel shareInfoModel4 = this.LJIILJJIL;
        if (shareInfoModel4 != null) {
            iLJI = shareInfoModel4.getExtra().LJI();
        }
        C482310Ip0.LJJIJIIJIL(iLJI, bdpAppContext, num, str6, strLIZLLL, strLIZ, strLIZIZ, str, str4, jSONObject.optString("shareWithBgmId", null), ((IGameModuleManagerService) this.LIZ.getService(IGameModuleManagerService.class)).getMarkConfig(), str3, str5, z, z2);
        if (((JSONObject) MiniGameHLGConfig.LIZ.getValue()).optBoolean("enable_publish_complete_request", true)) {
            ShareInfoModel shareInfoModel5 = this.LJIILJJIL;
            if (shareInfoModel5.isVideoShare && shareInfoModel5.getExtra().LJFF() != null && "success".equals(str) && (schemeInfo = this.LIZ.getAppInfo().getSchemeInfo()) != null && schemeInfo.getBdpLog() != null) {
                LJJ(1, schemeInfo.getBdpLog().optString("activity_task_token", ""), str3, schemeInfo.getLocation(), schemeInfo.getLaunchFrom(), schemeInfo.getScene(), this.LIZ.getAppInfo().getAppId());
            }
        }
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onPublishResponseFinish(boolean z, String str, boolean z2, String str2, boolean z3, String str3) {
        String str4;
        if (z) {
            str4 = "success";
        } else {
            str4 = "fail";
        }
        LJIL(str4, str3, str2, z2, z3);
    }

    public final void LJJ(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6) {
        this.LJJ.LJIIIIZZ(str, str2, str3, str4, str5, str6).map((ICnCall<NetResult<RequestCompleteSpringFestivalTaskModel>, N>) new ICnCall<NetResult<RequestCompleteSpringFestivalTaskModel>, Object>() { // from class: X.0J9u
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(NetResult<RequestCompleteSpringFestivalTaskModel> netResult, Flow flow) {
                NetResult<RequestCompleteSpringFestivalTaskModel> netResult2 = netResult;
                if (netResult2.errInfo.errCode != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("hlg-request complete_spring_festival_task fail, err_no=");
                    sb.append(netResult2.errInfo.errCode);
                    sb.append(", err_msg=");
                    sb.append(netResult2.errInfo.msg);
                    BdpLogger.e("apiShareMessageDirectly", StringBuilderCache.release(sb));
                    int i2 = i;
                    if (i2 > 0) {
                        this.LJII.LJJ(i2 - 1, str, str2, str3, str4, str5, str6);
                        return null;
                    }
                    BdpLogger.e("apiShareMessageDirectly", "hlg-retry complete_spring_festival_task still fail");
                    return null;
                }
                return null;
            }
        }).start(null);
    }
}
