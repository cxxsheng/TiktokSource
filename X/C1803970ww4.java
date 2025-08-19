package X;

import android.app.Activity;
import android.content.Intent;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.verify.AiLabParams;
import com.bytedance.minigame.merge.appbase.service.protocol.verify.FacialVerifyService;
import com.bytedance.minigame.merge.appbase.service.protocol.verify.OnGetFacialVerifyTicketListener;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFacialVerifyRequester;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.facialverify.OnePixelFacialVerifyActivity;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import javax.crypto.NoSuchPaddingException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ww4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1803970ww4 implements OnGetFacialVerifyTicketListener {
    public final BdpAppContext LIZ;
    public AiLabParams LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public FacialVerifyService.ResultCallback LJ;
    public final C495560JOt LJFF;
    public int LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public boolean LJIIJJI = true;
    public String LJIIL;
    public Activity LJIILIIL;

    public final void LIZ() {
        final Activity currentActivity = this.LJIILIIL;
        if (currentActivity == null && (currentActivity = this.LIZ.getCurrentActivity()) == null) {
            return;
        }
        if (!((UserInfoManager) this.LIZ.getService(UserInfoManager.class)).getHostClientUserInfo().LJFF) {
            ((UserInfoManager) this.LIZ.getService(UserInfoManager.class)).requestLoginHostClient(new InterfaceC487020Iwb() { // from class: X.0ww3
                @Override // X.InterfaceC487020Iwb
                public final void onLoginUnSupport() {
                    AppBrandLogger.i("FacialVerifyProcessor", "onLoginUnSupport");
                    FacialVerifyService.ResultCallback resultCallback = this.LIZIZ.LJ;
                    if (resultCallback != null) {
                        resultCallback.onResult(2203, "");
                    }
                }

                @Override // X.InterfaceC487020Iwb
                public final void onLoginWhenBackground() {
                    AppBrandLogger.i("FacialVerifyProcessor", "onLoginWhenBackground");
                    FacialVerifyService.ResultCallback resultCallback = this.LIZIZ.LJ;
                    if (resultCallback != null) {
                        resultCallback.onResult(2203, "");
                    }
                }

                @Override // X.InterfaceC487020Iwb
                public final void onTriggerHostClientLogin(String str) {
                    AppBrandLogger.d("FacialVerifyProcessor", "onTriggerHostClientLogin");
                }

                @Override // X.InterfaceC487020Iwb
                public final void onLoginFail(String str) {
                    AppBrandLogger.i("FacialVerifyProcessor", "onLoginFail");
                    FacialVerifyService.ResultCallback resultCallback = this.LIZIZ.LJ;
                    if (resultCallback != null) {
                        resultCallback.onResult(2203, "");
                    }
                }

                @Override // X.InterfaceC487020Iwb
                public final void onLoginSuccess(BdpUserInfo bdpUserInfo) {
                    AppBrandLogger.d("FacialVerifyProcessor", "FacialVerifyProcessor:onLoginSuccess");
                    this.LIZIZ.LIZIZ(currentActivity);
                }
            }, null, null);
        } else {
            LIZIZ(currentActivity);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0JOt] */
    public C1803970ww4(final BdpAppContext bdpAppContext) {
        this.LIZ = bdpAppContext;
        this.LJFF = new AbsFacialVerifyRequester(bdpAppContext) { // from class: X.0JOt
            @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFacialVerifyRequester
            public final long getTypeParam() {
                return 1;
            }

            @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFacialVerifyRequester
            public final String getEncryptAppIdParam() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                TTCode code = TTCodeHolder.getCode(((AbsFacialVerifyRequester) this).appContext.getApplicationContext());
                String strAESEncrypt = SafetyUtil.AESEncrypt(code.i, code.v, getAppIdParam());
                if (strAESEncrypt == null) {
                    return "";
                }
                return strAESEncrypt;
            }

            @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFacialVerifyRequester
            public final String getHostVersionParam() throws ReqParamError {
                String updateVersionCode = HostAppInfoUtil.getInstance().getUpdateVersionCode();
                if (updateVersionCode != null) {
                    return updateVersionCode;
                }
                throw new ReqParamError("host version code is null");
            }

            @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsFacialVerifyRequester
            public final String getTtCodeParam() throws ReqParamError {
                String str = TTCodeHolder.getCode(((AbsFacialVerifyRequester) this).appContext.getApplicationContext()).code;
                if (str != null) {
                    return str;
                }
                throw new ReqParamError("ttCode is null");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(bdpAppContext);
                Intrinsics.checkNotNullParameter(bdpAppContext, "appContext");
            }
        };
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.verify.OnGetFacialVerifyTicketListener
    public final void onGetTicketSuccess(AiLabParams aiLabParams) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTicket success ");
        sb.append(aiLabParams.toString());
        AppBrandLogger.d("FacialVerifyProcessor", StringBuilderCache.release(sb));
        this.LIZIZ = aiLabParams;
        LIZ();
    }

    public final void LIZIZ(final Activity activity) {
        String str;
        if (this.LJIIJJI) {
            AuthorizeManager authorizeManager = ((AuthorizationService) this.LIZ.getService(AuthorizationService.class)).getAuthorizeManager();
            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
            sandboxJsonObject.put("name", this.LIZJ);
            if (this.LJI == 1) {
                str = "payFacialVerify";
            } else {
                str = "facialVerify";
            }
            sandboxJsonObject.put("verify_type", str);
            String str2 = this.LJIIJ;
            if (str2 != null && !str2.isEmpty()) {
                sandboxJsonObject.put("pay_type", this.LJIIJ);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(MiniGamePermissions.FACIAL_VERIFY);
            AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
            builder.setApiName("FacialVerify");
            builder.setExtraData(sandboxJsonObject);
            authorizeManager.requestBdpAppPermission(new AppPermissionRequest(arrayList, builder.build()), new AppAuthorizeCallback() { // from class: X.0ww2
                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> extendDataFetchResult) {
                    AppBrandLogger.i("AppAuthorizeCallback", "permission denied");
                    FacialVerifyService.ResultCallback resultCallback = this.LIZIZ.LJ;
                    if (resultCallback != null) {
                        resultCallback.onResult(2200, "");
                    }
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public final void onDenied(AppPermissionResult appPermissionResult) {
                    String str3;
                    AppBrandLogger.i("AppAuthorizeCallback", "permission denied");
                    C1803970ww4 c1803970ww4 = this.LIZIZ;
                    BdpAppContext bdpAppContext = c1803970ww4.LIZ;
                    if (c1803970ww4.LJI == 1) {
                        str3 = "payment";
                    } else {
                        str3 = LiveAudienceAvatarConfig.DEFAULT;
                    }
                    C482310Ip0.LJIJI(bdpAppContext, str3, "cancel", c1803970ww4.LJIIJ);
                    FacialVerifyService.ResultCallback resultCallback = this.LIZIZ.LJ;
                    if (resultCallback != null) {
                        resultCallback.onResult(2200, "");
                    }
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public final void onGranted(AppPermissionResult appPermissionResult) {
                    String str3;
                    AppBrandLogger.d("AppAuthorizeCallback", "auth pass,start do facial verify");
                    C1803970ww4 c1803970ww4 = this.LIZIZ;
                    BdpAppContext bdpAppContext = c1803970ww4.LIZ;
                    if (c1803970ww4.LJI == 1) {
                        str3 = "payment";
                    } else {
                        str3 = LiveAudienceAvatarConfig.DEFAULT;
                    }
                    C482310Ip0.LJIJI(bdpAppContext, str3, "allow", c1803970ww4.LJIIJ);
                    this.LIZIZ.LIZJ(activity);
                }
            }, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.a_c.engine"));
            return;
        }
        LIZJ(activity);
    }

    public final void LIZJ(Activity activity) {
        HashMap map = new HashMap();
        int i = this.LJI;
        if (i != 1 && i != 2) {
            map.put("uid", this.LIZIZ.uid);
            map.put("merchant_id", this.LIZIZ.merchant_id);
            map.put("merchant_app_id", this.LIZIZ.merchant_app_id);
            map.put("busi_type", this.LIZIZ.busi_type);
            map.put("source", this.LIZIZ.source);
            map.put("identity_name", this.LIZJ);
            map.put("identity_code", this.LIZLLL);
            map.put(Scene.SCENE_SERVICE, this.LIZIZ.scene);
            map.put("mode", this.LIZIZ.mode);
            map.put("lang", "zh");
        } else {
            map.put(Scene.SCENE_SERVICE, this.LJIIIIZZ);
            map.put("ticket", this.LJIIIZ);
            map.put(Constants.APP_ID, this.LJII);
            String str = this.LJIIL;
            if (str == null) {
                str = "auth_face_standalone";
            }
            map.put("flow", str);
            map.put("mode", "0");
        }
        Intent intent = new Intent(activity, (Class<?>) OnePixelFacialVerifyActivity.class);
        intent.putExtra("dataMap", map);
        intent.putExtra("mp_id", this.LIZ.getAppInfo().getAppId());
        new BdpActivityResultRequest(activity).startForResult(intent, new BdpActivityResultRequest.Callback() { // from class: X.0ww5
            /* JADX WARN: Removed duplicated region for block: B:32:0x0125  */
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onActivityResult(int r16, int r17, android.content.Intent r18) {
                /*
                    Method dump skipped, instructions count: 356
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1803980ww5.onActivityResult(int, int, android.content.Intent):void");
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.verify.OnGetFacialVerifyTicketListener
    public final void onGetTicketFail(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error_code = ");
        sb.append(i);
        sb.append(" errMsg = ");
        sb.append(str);
        AppBrandLogger.i("FacialVerifyProcessor", StringBuilderCache.release(sb));
        FacialVerifyService.ResultCallback resultCallback = this.LJ;
        if (resultCallback != null) {
            resultCallback.onResult(i, "");
        }
    }
}
