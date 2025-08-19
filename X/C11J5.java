package X;

import X.C1042630d86;
import X.C1067820dmj;
import X.C11J5;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.core.api.IECBulletService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.ECSdkExtensionsKt;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commerce.sdk.events.RealApi;
import com.ss.android.ugc.aweme.commerce.sdk.setting.LynxAwemeSetting;
import com.ss.android.ugc.aweme.commerce.service.models.AdLogExtra;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11J5, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11J5 {
    public static final C11J5 LIZ = new C11J5();

    public static void LIZ(C11J5 c11j5, Context context, String url, boolean z, int i) {
        final Long longOrNull;
        final Long longOrNull2;
        final String strLIZIZ;
        boolean z2;
        boolean z3 = false;
        if ((i & 4) != 0) {
            z = false;
        }
        final Function1 function1 = null;
        c11j5.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        final String strLIZIZ2 = C1027390cjW.LIZIZ(uri.getQueryParameter("promotion_id"));
        final long jLJFF = C1027390cjW.LJFF(0L, uri.getQueryParameter("promotion_source"));
        final String strLIZIZ3 = C1027390cjW.LIZIZ(uri.getQueryParameter("item_id"));
        final String strLIZIZ4 = C1027390cjW.LIZIZ(uri.getQueryParameter("kol_id"));
        final String strLIZIZ5 = C1027390cjW.LIZIZ(uri.getQueryParameter("sec_kol_id"));
        final String strLIZIZ6 = C1027390cjW.LIZIZ(uri.getQueryParameter("source_page"));
        final String strLIZIZ7 = C1027390cjW.LIZIZ(uri.getQueryParameter("entrance_form"));
        final String strLIZIZ8 = C1027390cjW.LIZIZ(uri.getQueryParameter("meta_params"));
        final JSONObject jSONObjectLIZLLL = C1027390cjW.LIZLLL(uri.getQueryParameter("v3_events_additions"));
        String queryParameter = uri.getQueryParameter("creative_id");
        final Application application = null;
        if (queryParameter != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter);
        } else {
            longOrNull = null;
        }
        final String strLIZIZ9 = C1027390cjW.LIZIZ(uri.getQueryParameter("log_extra"));
        final String strLIZIZ10 = C1027390cjW.LIZIZ(uri.getQueryParameter("ad_extra_data"));
        String queryParameter2 = uri.getQueryParameter("ad_group_id");
        if (queryParameter2 != null) {
            longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter2);
        } else {
            longOrNull2 = null;
        }
        String queryParameter3 = uri.getQueryParameter("raw_data");
        if (queryParameter3 != null) {
            strLIZIZ = C1027390cjW.LIZIZ(queryParameter3);
        } else {
            strLIZIZ = null;
        }
        final String str = "click_open_url";
        final Function1<Activity, Unit> function12 = new Function1<Activity, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.anchorv5.AnchorV5Helper$startFromSchema$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Activity activity) throws JSONException {
                final Activity it = activity;
                Intrinsics.checkNotNullParameter(it, "it");
                final String enterFrom = strLIZIZ6;
                String enterMethod = str;
                final String str2 = strLIZIZ2;
                final long j = jLJFF;
                final String str3 = strLIZIZ3;
                final String str4 = strLIZIZ4;
                final String str5 = strLIZIZ5;
                final String str6 = strLIZIZ;
                final String str7 = strLIZIZ8;
                final String str8 = strLIZIZ7;
                final JSONObject jSONObject = jSONObjectLIZLLL;
                final Long l = longOrNull;
                final String str9 = strLIZIZ9;
                final String str10 = strLIZIZ10;
                final Long l2 = longOrNull2;
                final Function1<String, Unit> function13 = function1;
                final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.anchorv5.AnchorV5Helper$startFromSchema$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    /* JADX WARN: Type inference failed for: r1v1, types: [X.0dmi] */
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                        String string;
                        String string2;
                        String str11;
                        C1067820dmj c1067820dmj;
                        C11J5 c11j52 = C11J5.LIZ;
                        Activity activity2 = it;
                        String currentPromotionId = str2;
                        long j2 = j;
                        String str12 = str3;
                        String userId = str4;
                        String str13 = str5;
                        String str14 = str6;
                        String str15 = enterFrom;
                        String metaParam = str7;
                        String str16 = str8;
                        JSONObject jSONObject2 = jSONObject;
                        Long l3 = l;
                        String str17 = str9;
                        String str18 = str10;
                        Long l4 = l2;
                        AdLogExtra adLogExtra = new AdLogExtra();
                        if (l3 != null) {
                            string = l3.toString();
                        } else {
                            string = null;
                        }
                        String str19 = "";
                        if (string == null) {
                            string = "";
                        }
                        adLogExtra.setCreativeId(string);
                        if (str17 == null) {
                            str17 = "";
                        }
                        adLogExtra.setLogExtra(str17);
                        if (str18 == null) {
                            str18 = "";
                        }
                        adLogExtra.setAdExtraData(str18);
                        if (l4 == null || (string2 = l4.toString()) == null) {
                            string2 = "";
                        }
                        adLogExtra.setGroupId(string2);
                        Function1<String, Unit> function14 = function13;
                        c11j52.getClass();
                        Activity activity3 = ViewUtils.getActivity(activity2);
                        if (activity3 == null) {
                            activity3 = AppMonitor.INSTANCE.getCurrentActivity();
                        }
                        Intrinsics.checkNotNullParameter(userId, "userId");
                        Intrinsics.checkNotNullParameter(currentPromotionId, "currentPromotionId");
                        Intrinsics.checkNotNullParameter(metaParam, "metaParam");
                        ?? r1 = new Object() { // from class: X.0dmi

                            @SerializedName("user_id")
                            public String LIZIZ;

                            @SerializedName("visitor_id")
                            public String LIZJ;

                            @SerializedName("media_id")
                            public String LIZLLL;

                            @SerializedName("promotion_id")
                            public String LJ;

                            @SerializedName("carrier_type")
                            public String LJFF;

                            @SerializedName("meta_param")
                            public String LJII;

                            @SerializedName(Constants.APP_ID)
                            public final String LIZ = "1128";

                            @SerializedName("behavior")
                            public String LJI = "click";

                            public final void LIZIZ() {
                                this.LJFF = "full_screen_card";
                            }

                            public final void LIZ() {
                                String json;
                                String str20 = "";
                                RealApi realApi = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://aweme.snssdk.com").create(RealApi.class);
                                try {
                                    json = new Gson().toJson(this);
                                    Intrinsics.checkNotNull(json);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.eve1.use93", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
                                    json = "";
                                }
                                String str21 = this.LJII;
                                if (str21 != null) {
                                    str20 = str21;
                                }
                                realApi.post(json, str20);
                            }

                            public final void LIZJ(String str20) {
                                this.LIZLLL = str20;
                            }

                            public final void LIZLLL(String str20) {
                                this.LJII = str20;
                            }

                            public final void LJ(String str20) {
                                this.LJ = str20;
                            }

                            public final void LJFF(String str20) {
                                this.LIZIZ = str20;
                            }

                            public final void LJI(String str20) {
                                this.LIZJ = str20;
                            }
                        };
                        r1.LJFF(userId);
                        String curUserId = AccountProxyService.userService().getCurUserId();
                        if (curUserId == null) {
                            curUserId = "";
                        }
                        r1.LJI(curUserId);
                        if (str12 == null) {
                            str11 = "0";
                        } else {
                            str11 = str12;
                        }
                        r1.LIZJ(str11);
                        r1.LJ(currentPromotionId);
                        r1.LIZIZ();
                        r1.LIZLLL(metaParam);
                        r1.LIZ();
                        if (activity3 != null) {
                            float screenHeight = 0.73f * ScreenUtils.getScreenHeight(activity2);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("current_time", 0L);
                            jSONObject3.put("item_id", str12);
                            jSONObject3.put("author_id", userId);
                            jSONObject3.put("sec_author_id", str13);
                            jSONObject3.put("promotion_id", currentPromotionId);
                            C1042630d86.LIZ.getClass();
                            jSONObject3.put("has_shown_legal_alert", !C1042630d86.LIZIZ(j2, activity3));
                            jSONObject3.put("source_page", str15);
                            jSONObject3.put("entrance_form", str16);
                            jSONObject3.put("v3_events_additions", jSONObject2);
                            jSONObject3.put("meta_params", metaParam);
                            jSONObject3.put("raw_data", str14);
                            jSONObject3.put("creative_id", adLogExtra.getCreativeId());
                            jSONObject3.put("log_extra", adLogExtra.getLogExtra());
                            jSONObject3.put("ad_extra_data", adLogExtra.getAdExtraData());
                            jSONObject3.put("ad_group_id", adLogExtra.getGroupId());
                            IECBulletService iECBulletService = ECSdkExtensionsKt.getIECBulletService(ECSdk.INSTANCE);
                            if (iECBulletService != null) {
                                Lazy lazy = LynxAwemeSetting.LIZ;
                                try {
                                    c1067820dmj = (C1067820dmj) SettingsManager.getInstance().getValue("lynx_aweme", C1067820dmj.class);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.set.lyn125", "gly", "java/lang/Throwable", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                }
                                if (c1067820dmj == null) {
                                    c1067820dmj = (C1067820dmj) LynxAwemeSetting.LIZ.getValue();
                                }
                                String strLIZ = c1067820dmj.LIZ();
                                if (strLIZ != null) {
                                    str19 = strLIZ;
                                }
                                iECBulletService.showBulletPanel(activity3, str19, jSONObject3, 1, 2, false, (int) screenHeight, "#88000000", true, false, null, null, false, false, "", new ALambdaS888S0100000_4((Function0) null, (Function0<Unit>) 162), function14);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                if (AccountService.LIZLLL().userService().isLogin()) {
                    function0.invoke();
                } else {
                    AccountProxyService.showLogin(it, enterFrom, enterMethod, null, new AccountProxyService.OnLoginCallback() { // from class: X.07jI
                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                            AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                        }

                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultOK() {
                            function0.invoke();
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        };
        AFLambdaS303S0000000_7 errorCallback = AFLambdaS303S0000000_7.get$arr$(728);
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.anc.ut.che10", "gparwacwilfin1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!Uri.parse(url).getBooleanQueryParameter("android_activity_will_finish", false)) {
            z2 = false;
        } else {
            z2 = true;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (z || z2) {
            z3 = true;
        }
        Activity activityChooseContext = eCAppInfoService.chooseContext(context, z3);
        if (activityChooseContext == null) {
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (activity.isTaskRoot() && !eCAppInfoService.isHostMainPage(activity)) {
                    Context applicationContext = activity.getApplicationContext();
                    if (applicationContext instanceof Application) {
                        application = (Application) applicationContext;
                    }
                    ECRouterService.INSTANCE.openMainPage(activity);
                    if (application != null) {
                        application.registerActivityLifecycleCallbacks(new C515880K4x() { // from class: X.11J1
                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityCreated(Activity activity2, Bundle bundle) {
                                Intrinsics.checkNotNullParameter(activity2, "activity");
                                Application application2 = application;
                                Function1<Activity, Unit> function13 = function12;
                                if (ECAppInfoService.INSTANCE.isHostMainPage(activity2)) {
                                    application2.unregisterActivityLifecycleCallbacks(this);
                                    function13.invoke(activity2);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            errorCallback.invoke();
            return;
        }
        function12.invoke(activityChooseContext);
    }
}
