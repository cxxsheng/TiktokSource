package Y;

import X.C0UOW;
import X.C0VT3;
import X.C0VT5;
import X.C0VT7;
import X.C1279030jHO;
import X.C1315250kDo;
import X.C1440650nU4;
import X.C1IMO;
import X.C777590UVm;
import X.C799190VGo;
import X.C809910Vj8;
import X.C818910Vxe;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdCachePickOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdCachePickOptType;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdCachePickServiceImpl;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.account.TTAccountInit;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.promote.PromoteProgramRequestApiManager;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ACallableS219S0000000_19 implements Callable {
    public final int $t;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            default:
                return null;
        }
    }

    public static final Object call$6(ACallableS219S0000000_19 aCallableS219S0000000_19) {
        C809910Vj8.LIZ.clear();
        return null;
    }

    public ACallableS219S0000000_19(int i) {
        this.$t = i;
    }

    public static final Object call$4(ACallableS219S0000000_19 aCallableS219S0000000_19) {
        return LiveOuterService.LLLLLLIL().LLLIILIL();
    }

    public static final Object call$0(ACallableS219S0000000_19 aCallableS219S0000000_19) {
        JSONObject jSONObject = C799190VGo.LJIILJJIL(AppContextManager.INSTANCE.getApplicationContext(), LiveAudienceAvatarConfig.DEFAULT, null).LIZJ().result;
        if (jSONObject != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        return "";
    }

    public static final Object call$1(ACallableS219S0000000_19 aCallableS219S0000000_19) {
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116273).show();
        C1315250kDo.LJIILIIL();
        return null;
    }

    public static final Object call$2(ACallableS219S0000000_19 aCallableS219S0000000_19) {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "applog_json_copy_opt", 31744, false);
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("AppLogAttribution", 1);
        if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo != null) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean("appLog_json_copy", booleanValue);
        }
        return 0;
    }

    public static final Object call$3(ACallableS219S0000000_19 aCallableS219S0000000_19) {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("AppLogAttribution", 1);
        if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo != null) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean("appLog_attribution", ABManager.getInstance().getBooleanValue(true, "applog_attribution", 31744, false));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$10(ACallableS219S0000000_19 aCallableS219S0000000_19) {
        SplashAdLogger.STATE.i("onPreloadTask: init SplashSDKManager");
        C1279030jHO c1279030jHO = SplashSDKManager.LIZJ;
        SplashSDKManager splashSDKManager = C777590UVm.LIZ;
        C0UOW c0uow = SplashAdCachePickOpt.LIZ;
        if (SplashAdCachePickOptType.values()[((Keva) SplashAdCachePickOpt.LIZIZ.getValue()).getInt("key_cache_pick_opt_type", SplashAdCachePickOptType.NONE.ordinal())] == SplashAdCachePickOptType.PRE_PICK) {
            SplashAdCachePickServiceImpl.LIZLLL().LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS219S0000000_19 aCallableS219S0000000_19) {
        int i;
        Gson gson = C0VT5.LIZ;
        C1440650nU4 c1440650nU4 = new C1440650nU4(C0VT7.LIZ("/aweme/v1/user/sync/unbind/"));
        if (TextUtils.isEmpty("HOTSOON")) {
            i = -1;
        } else {
            i = 1112;
        }
        c1440650nU4.LIZIZ("product", i);
        TTAccountInit.getConfig().LIZ().LIZIZ(0, c1440650nU4.LJ(), new ArrayList());
        return null;
    }

    public static final Object call$7(ACallableS219S0000000_19 aCallableS219S0000000_19) {
        try {
            return PromoteProgramRequestApiManager.LIZ.confirmPromoteProgram(ProfileManager.VERSION).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro151.PromoteProgramRequestApiManager$1", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw RetrofitService.createIRetrofitServicebyMonsterPlugin(false).propagateCompatibleException(e);
        }
    }

    public static final Object call$8(ACallableS219S0000000_19 aCallableS219S0000000_19) {
        try {
            return PromoteProgramRequestApiManager.LIZ.cancelPromoteProgram().get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro151.PromoteProgramRequestApiManager$2", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw RetrofitService.createIRetrofitServicebyMonsterPlugin(false).propagateCompatibleException(e);
        }
    }

    public static final Object call$12(ACallableS219S0000000_19 aCallableS219S0000000_19) {
        int i;
        String str;
        Gson gson = C0VT5.LIZ;
        C1440650nU4 c1440650nU4 = new C1440650nU4(C0VT7.LIZ("/aweme/v1/user/sync/key/"));
        if (TextUtils.isEmpty("HOTSOON")) {
            i = -1;
        } else {
            i = 1112;
        }
        c1440650nU4.LIZIZ("product", i);
        try {
            str = TTAccountInit.getConfig().LIZ().LIZIZ(0, c1440650nU4.LJ(), new ArrayList()).LIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.n.ies1.aut45", "gtok", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            str = "";
        }
        return GsonProtectorUtils.fromJson(C0VT5.LIZ, str, C0VT3.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$5(Y.ACallableS219S0000000_19 r6) {
        /*
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            java.lang.String r0 = "publish_sync_sp"
            r4 = 0
            android.content.SharedPreferences r0 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r1, r0, r4)
            if (r0 == 0) goto L1e
            android.content.SharedPreferences$Editor r2 = r0.edit()
            if (r2 == 0) goto L1e
            java.lang.String r1 = "is_setting_synced"
            r0 = 1
            r2.putBoolean(r1, r0)
            com.bytedance.common.utility.persistent.SharedPrefsEditorCompat.apply(r2)
        L1e:
            com.ss.android.ugc.aweme.setting.model.AwemeSettings r3 = com.ss.android.ugc.aweme.setting.model.AwemeSettings.LIZ()
            com.ss.android.ugc.aweme.setting.SettingManager r0 = com.ss.android.ugc.aweme.setting.SettingManager.inst()
            r0.setServerSetting(r3)
            X.0Vsp r0 = new X.0Vsp
            r0.<init>()
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
            com.ss.android.ugc.aweme.account.service.ILegacyBindService r1 = com.ss.android.ugc.aweme.account.business.bindmobile.legacy.LegacyBindServiceImpl.LJIIJ()
            X.0Vsq r0 = r1.LJ()
            r1.LIZLLL(r0)
            X.0Vso r2 = X.C815910Vso.LIZ()
            r2.getClass()
            r3.getClass()
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r0 = "live_use_zhima"
            int r0 = r1.getIntValue(r0, r4)
            r2.LIZ = r0
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r0 = "commerce_use_zhima"
            int r0 = r1.getIntValue(r0, r4)
            r2.LIZIZ = r0
            r6 = 0
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Throwable -> L7f
            java.lang.String r1 = "https_list"
            java.lang.Class<java.lang.String[]> r0 = java.lang.String[].class
            java.lang.Object r1 = r2.getValue(r1, r0)     // Catch: java.lang.Throwable -> L7f
            java.lang.String[] r1 = (java.lang.String[]) r1     // Catch: java.lang.Throwable -> L7f
            if (r1 == 0) goto L8d
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7f
            int r0 = r1.length     // Catch: java.lang.Throwable -> L7f
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L7f
            java.util.List r0 = java.util.Arrays.asList(r1)     // Catch: java.lang.Throwable -> L7d
            r5.addAll(r0)     // Catch: java.lang.Throwable -> L7d
            goto L8e
        L7d:
            r4 = move-exception
            goto L81
        L7f:
            r4 = move-exception
            r5 = r6
        L81:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.set.mo.awe2"
            java.lang.String r0 = "ghttli"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            goto L8e
        L8d:
            r5 = r6
        L8e:
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r5)
            if (r0 != 0) goto L97
            com.ss.android.common.util.NetworkUtils.setNoHttpWhiteList(r5)
        L97:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS219S0000000_19.call$5(Y.ACallableS219S0000000_19):java.lang.Object");
    }

    public static final Object call$9(ACallableS219S0000000_19 aCallableS219S0000000_19) throws JSONException {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        int updateVersionCode = (int) appContextManager.getUpdateVersionCode();
        String channel = appContextManager.getChannel();
        String bussinessVersionName = appContextManager.getBussinessVersionName();
        C1IMO c1imo = C818910Vxe.LIZ;
        if (c1imo.LIZ == null) {
            c1imo.LIZ = new SharePrefCacheItem<>("last_app_version_code", 0);
        }
        SharePrefCacheItem<Integer> sharePrefCacheItem = c1imo.LIZ;
        if (c1imo.LIZIZ == null) {
            c1imo.LIZIZ = new SharePrefCacheItem<>("last_app_version_name", "");
        }
        SharePrefCacheItem<String> sharePrefCacheItem2 = c1imo.LIZIZ;
        if (c1imo.LIZJ == null) {
            c1imo.LIZJ = new SharePrefCacheItem<>("last_channel_name", "");
        }
        SharePrefCacheItem<String> sharePrefCacheItem3 = c1imo.LIZJ;
        int iIntValue = sharePrefCacheItem.getCache().intValue();
        if (iIntValue == 0) {
            sharePrefCacheItem.LIZLLL(Integer.valueOf(updateVersionCode), false);
            sharePrefCacheItem2.LIZLLL(bussinessVersionName, false);
            sharePrefCacheItem3.LIZLLL(channel, false);
            return null;
        }
        if (updateVersionCode <= iIntValue) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("last_app_version", sharePrefCacheItem2.getCache());
            jSONObject.put("last_channel_name", sharePrefCacheItem3.getCache());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.rep91", "lam4ueve2", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        MobClick mobClick = new MobClick();
        mobClick.setEventName("update_from");
        mobClick.setLabelName("lite_update");
        mobClick.setJsonObject(jSONObject);
        MobClickHelper.onEvent(mobClick);
        sharePrefCacheItem.LIZLLL(Integer.valueOf(updateVersionCode), false);
        sharePrefCacheItem2.LIZLLL(bussinessVersionName, false);
        sharePrefCacheItem3.LIZLLL(channel, false);
        return null;
    }

    public ACallableS219S0000000_19(Context context, int i) {
        this.$t = i;
    }
}
