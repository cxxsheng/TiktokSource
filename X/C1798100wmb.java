package X;

import O.O;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.AuthorBox;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import com.minigame.merge.miniapp.game.health.GameHealthService;
import com.minigame.merge.miniapp.game.health.ui.dialog.verifyinput.VerifyInputDialog;
import com.minigame.merge.miniapp.game.health.util.HealthUtil;
import com.minigame.merge.miniapp.scservice.AbsScCommonService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import com.xiaomi.mipush.sdk.Constants;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wmb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1798100wmb {
    public final String LIZ;
    public Boolean LIZIZ;
    public long LIZJ;
    public final BdpAppContext LIZLLL;

    public static int LJ() {
        String appId = HostAppInfoUtil.getInstance().getAppId();
        if (TextUtils.isEmpty(appId)) {
            return -1;
        }
        try {
            return Integer.parseInt(appId);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.ant4", "ghosappid", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public final SandboxJsonObject LIZIZ() {
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put(Constants.APP_ID, String.valueOf(this.LIZLLL.getAppInfo().getAppId()));
        sandboxJsonObject.put("source", 2);
        sandboxJsonObject.put("platform_id", 2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(TimeMeter.currentMillis());
        sandboxJsonObject.put("seq_id", StringBuilderCache.release(sb));
        return sandboxJsonObject;
    }

    public final synchronized Boolean LJFF() {
        Boolean bool = Boolean.TRUE;
        if (bool.equals(this.LIZIZ)) {
            return bool;
        }
        if (TimeMeter.nowDiff(this.LIZJ) > ((long) (((AntiAddictionMgr) this.LIZLLL.getService(GameHealthService.class)).getAntiConfig().LIZ * 1.5d))) {
            this.LIZIZ = null;
            AppBrandLogger.d("Anti-RequestHelper", "clean cache: IsUserVerified");
        }
        return this.LIZIZ;
    }

    public C1798100wmb(BdpAppContext bdpAppContext) {
        this.LIZLLL = bdpAppContext;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(UUID.randomUUID()).hashCode());
        sb.append("@");
        this.LIZ = StringBuilderCache.release(sb);
    }

    public final void LJIIJ(boolean z) {
        String str;
        C1798300wmv c1798300wmv = new C1798300wmv();
        if (Boolean.valueOf(z).booleanValue()) {
            str = "complete";
        } else {
            str = "refuse";
        }
        c1798300wmv.LIZ.put("state", str);
        ((JsRuntimeService) this.LIZLLL.getService(JsRuntimeService.class)).sendMsgToJsCore("onRealNameStateChange", new BdpCpApiInvokeParam(c1798300wmv.LIZ).toJson().toString());
    }

    public final void LJII(InterfaceC1798360wn1 interfaceC1798360wn1, int i) throws JSONException {
        String str = LiveAudienceAvatarConfig.DEFAULT;
        if (interfaceC1798360wn1 != null && "payment".equals(((C1797550wli) interfaceC1798360wn1).LIZJ.mFrom)) {
            str = "payment";
        }
        C477550IhK c477550IhK = new C477550IhK();
        ((ArrayMap) c477550IhK.LIZIZ).put("verifyFrom", str);
        ((HealthUtil) this.LIZLLL.getService(HealthUtil.class)).m("mp_anti_addiction_verified", i, c477550IhK.LIZ());
    }

    public final void LIZ(int i, String str, String str2) throws NoSuchAlgorithmException {
        ((AntiAddictionMgr) this.LIZLLL.getService(GameHealthService.class)).applyVerifyGuide(str, new InterfaceC1797940wmL() { // from class: X.0wme
            @Override // X.InterfaceC1797940wmL
            public final void LIZ(int i2, JSONObject jSONObject) {
                boolean z;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("auth result: ");
                sb.append(i2);
                sb.append("  data: ");
                sb.append(jSONObject);
                BdpLogger.i("Anti-RequestHelper", StringBuilderCache.release(sb));
                if (i2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZ.LJIIJ(z);
                ((AbsScCommonService) this.LIZ.LIZLLL.getService(AbsScCommonService.class)).onVerifiedResult(z);
                if (z) {
                    ((AntiAddictionMgr) this.LIZ.LIZLLL.getService(GameHealthService.class)).pollTiming(1);
                    C482310Ip0.LJJI(this.LIZ.LIZLLL, null, null, null, 1, AuthorBox.TYPE, true);
                } else {
                    if (i2 == 0) {
                        return;
                    }
                    C482310Ip0.LJJI(this.LIZ.LIZLLL, 0, null, null, null, AuthorBox.TYPE, false);
                }
            }
        });
        LJIIIZ(i, str2, false);
    }

    public final void LIZLLL(final JSONObject jSONObject, String str, final InterfaceC1798360wn1 interfaceC1798360wn1) {
        LJII(interfaceC1798360wn1, 0);
        ((HealthUtil) this.LIZLLL.getService(HealthUtil.class)).mpCertFillComplete(str, 0, "success");
        if (interfaceC1798360wn1 == null) {
            return;
        }
        C0J9U.LIZLLL(new Runnable() { // from class: X.0wlj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long duration;
                InterfaceC1798360wn1 interfaceC1798360wn12 = interfaceC1798360wn1;
                JSONObject jSONObject2 = jSONObject;
                final C1797550wli c1797550wli = (C1797550wli) interfaceC1798360wn12;
                c1797550wli.LIZJ.mVerifiedRespCode = 0;
                if (!c1797550wli.LIZJ.invalidState(true)) {
                    InterfaceC1797520wlf interfaceC1797520wlf = c1797550wli.LIZJ.infoCallback;
                    if (interfaceC1797520wlf != null) {
                        String str2 = c1797550wli.LIZ;
                        String str3 = c1797550wli.LIZIZ;
                        C1797650wls c1797650wls = (C1797650wls) interfaceC1797520wlf;
                        if (c1797650wls.LIZ.LIZJ().LIZIZ()) {
                            C1797570wlk c1797570wlkLIZIZ = c1797650wls.LIZ.LIZIZ();
                            c1797570wlkLIZIZ.getClass();
                            if (!TextUtils.isEmpty(str2)) {
                                c1797570wlkLIZIZ.LIZ = C1797570wlk.LIZ(0, str2);
                            }
                            C1797570wlk c1797570wlkLIZIZ2 = c1797650wls.LIZ.LIZIZ();
                            c1797570wlkLIZIZ2.getClass();
                            if (!TextUtils.isEmpty(str3)) {
                                c1797570wlkLIZIZ2.LIZIZ = C1797570wlk.LIZ(1, str3);
                            }
                        } else if (C1797640wlr.LIZ(c1797650wls.LIZ.LIZJ().LIZ)) {
                            C1797570wlk c1797570wlkLIZIZ3 = c1797650wls.LIZ.LIZIZ();
                            c1797570wlkLIZIZ3.getClass();
                            if (!TextUtils.isEmpty(str2)) {
                                c1797570wlkLIZIZ3.LIZJ = C1797570wlk.LIZ(0, str2);
                            }
                        }
                    }
                    VerifyInputDialog verifyInputDialog = c1797550wli.LIZJ;
                    verifyInputDialog.response = jSONObject2;
                    verifyInputDialog.setRBtnState(1);
                    int i = c1797550wli.LIZJ.verifyState;
                    if (1 != i && !C1797640wlr.LIZ(i)) {
                        duration = 0;
                    } else {
                        VerifyInputDialog verifyInputDialog2 = c1797550wli.LIZJ;
                        verifyInputDialog2.showToast(verifyInputDialog2.getString(R.string.__res_0x7f115b76));
                        C1797540wlh c1797540wlh = c1797550wli.LIZJ.mToastManager;
                        duration = c1797540wlh.LIZJ.getDuration() + 2500 + c1797540wlh.LIZLLL.getDuration();
                    }
                    C0J9U.LIZJ(new Runnable() { // from class: X.0wlm
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (c1797550wli.LIZJ.invalidState(false)) {
                                return;
                            }
                            c1797550wli.LIZJ.dismissAllowingStateLoss();
                        }
                    }, duration);
                }
            }
        }, true);
    }

    public final void LJI(int i, String str, InterfaceC1798360wn1 interfaceC1798360wn1) {
        switch (i) {
            case 50001:
            case 50007:
            case 50008:
            case 50012:
                LIZJ(i, str, interfaceC1798360wn1, C496360JRv.LJIIJJI(R.string.__res_0x7f1157fa));
                break;
            case 50002:
                LIZJ(i, str, interfaceC1798360wn1, C496360JRv.LJIIJJI(R.string.__res_0x7f11580c));
                break;
            case 50003:
                LIZJ(i, str, interfaceC1798360wn1, C496360JRv.LJIIJJI(R.string.__res_0x7f11580d));
                break;
            case 50004:
                LIZJ(i, str, interfaceC1798360wn1, C496360JRv.LJIIJJI(R.string.__res_0x7f11580b));
                break;
            case 50005:
                LIZJ(i, str, interfaceC1798360wn1, C496360JRv.LJIIJJI(R.string.__res_0x7f1157f8));
                break;
            case 50006:
                LIZJ(i, str, interfaceC1798360wn1, C496360JRv.LJIIJJI(R.string.__res_0x7f1157f9));
                break;
            case 50009:
            case 50010:
            default:
                LIZJ(i, str, interfaceC1798360wn1, C496360JRv.LJIIJJI(R.string.__res_0x7f1158a3));
                break;
            case 50011:
                LIZJ(i, str, interfaceC1798360wn1, C496360JRv.LJIIJJI(R.string.__res_0x7f11580e));
                break;
        }
    }

    public final void LJIIIZ(int i, String str, boolean z) throws NoSuchAlgorithmException {
        SharedPreferencesC490270J4k sharedPreferencesC490270J4kLIZJ;
        if (1 == i && !TextUtils.isEmpty(str)) {
            String strMd5Hex = CharacterUtils.md5Hex(str);
            if (TextUtils.isEmpty(strMd5Hex) || (sharedPreferencesC490270J4kLIZJ = SharedPreferencesC490270J4k.LIZJ(this.LIZLLL.getApplicationContext(), "mgl_g_health")) == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveUserAdultStatus, current user is adult:");
            sb.append(z);
            BdpLogger.i("Anti-RequestHelper", StringBuilderCache.release(sb));
            SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n = (SharedPreferencesEditorC490300J4n) sharedPreferencesC490270J4kLIZJ.edit();
            sharedPreferencesEditorC490300J4n.putBoolean(strMd5Hex, z);
            sharedPreferencesEditorC490300J4n.apply();
        }
    }

    public final void LIZJ(final int i, String str, final InterfaceC1798360wn1 interfaceC1798360wn1, final String str2) {
        LJII(interfaceC1798360wn1, i);
        ((HealthUtil) this.LIZLLL.getService(HealthUtil.class)).mpCertFillComplete(str, i, "fail");
        if (interfaceC1798360wn1 == null) {
            return;
        }
        C0J9U.LIZLLL(new Runnable() { // from class: X.0wlw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((C1797550wli) interfaceC1798360wn1).LIZ(i, str2);
            }
        }, true);
    }

    public final JSONObject LJIIIIZZ(String str, String str2, String str3, boolean z) {
        JSONObject jSONObjectOptJSONObject;
        String strLIZJ = str3;
        String appId = str2;
        String appId2 = str;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(LJFF())) {
            C477550IhK c477550IhK = new C477550IhK();
            ((ArrayMap) c477550IhK.LIZIZ).put("errcode", 0);
            C477550IhK c477550IhK2 = new C477550IhK();
            ((ArrayMap) c477550IhK2.LIZIZ).put("isVerified", bool);
            ((ArrayMap) c477550IhK.LIZIZ).put("data", c477550IhK2.LIZ());
            return c477550IhK.LIZ();
        }
        if (TextUtils.isEmpty(appId2)) {
            appId2 = HostAppInfoUtil.getInstance().getAppId();
        }
        if (TextUtils.isEmpty(appId)) {
            appId = this.LIZLLL.getAppInfo().getAppId();
        }
        if (TextUtils.isEmpty(strLIZJ)) {
            strLIZJ = C483820IrR.LIZJ(appId);
        }
        if (TextUtils.isEmpty(appId2) || TextUtils.isEmpty(appId) || TextUtils.isEmpty(strLIZJ)) {
            return null;
        }
        if (!NetUtil.isConnect(this.LIZLLL.getApplicationContext())) {
            C477550IhK c477550IhK3 = new C477550IhK();
            ((ArrayMap) c477550IhK3.LIZIZ).put("__error__", 3);
            return c477550IhK3.LIZ();
        }
        C483410Iqm.LIZ();
        try {
            JSONObject jSONObject = new JSONObject(BdpNetworkManager.with(HostAppInfoUtil.getHostApplication()).get(null, O.C("https://minigame.zijieapi.com/mgplatform/api/apps/health/query_health?app_id=", appId, "&session_id=", strLIZJ, "&aid=", appId2, "&need_identity_name_mask=", Boolean.valueOf(z)), BdpFromSource.merge).stringBody());
            if (jSONObject.optInt("errcode") == 0 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
                if (!jSONObjectOptJSONObject.optBoolean("isVerified")) {
                    this.LIZIZ = Boolean.FALSE;
                    this.LIZJ = TimeMeter.currentMillis();
                } else {
                    synchronized (this) {
                        this.LIZIZ = bool;
                    }
                }
            }
            AppBrandLogger.d("Anti-RequestHelper", "request verified info:", jSONObject);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.gam.hea.ant4", "reisusver5", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.e("Anti-RequestHelper", "request verified failed", th);
            C477550IhK c477550IhK4 = new C477550IhK();
            ((ArrayMap) c477550IhK4.LIZIZ).put("__error__", -2);
            return c477550IhK4.LIZ();
        }
    }
}
