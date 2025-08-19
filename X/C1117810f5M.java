package X;

import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.ug.expore.widget.experiment.TaskPageWidgetSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.example.ug.explore.api.experiment.UgRefreshOptExpV2;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.event.GuestModeChangeEvent;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMiuiWidgetUpdateExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWidgetWordsToGuessExp;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0f5M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117810f5M implements TeenModeStatusListener, IAccountService.ILoginOrLogoutListener, C18NZ {
    public static final C1117810f5M a = new C1117810f5M();
    public static final List<AppWidgetKey> b;
    public static final List<AppWidgetKey> c;
    public static final List<AppWidgetKey> d;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "AppStateChangeListener";
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
    public final void onTeenModeStatusChange(boolean z) {
    }

    static {
        AppWidgetKey appWidgetKey = AppWidgetKey.UG_AWEME_WIDGET_22;
        AppWidgetKey appWidgetKey2 = AppWidgetKey.UG_AWEME_WIDGET_24;
        b = CollectionsKt__CollectionsKt.listOf((Object[]) new AppWidgetKey[]{appWidgetKey, appWidgetKey2});
        AppWidgetKey appWidgetKey3 = AppWidgetKey.LIVE_MIUI_SMALL_WPP_WIDGET;
        c = CollectionsKt__CollectionsKt.listOf((Object[]) new AppWidgetKey[]{appWidgetKey2, appWidgetKey, appWidgetKey3});
        d = CollectionsKt__CollectionsKt.listOf((Object[]) new AppWidgetKey[]{AppWidgetKey.MALL_MIUI_WIDGET, AppWidgetKey.SEARCH_MIUI_WIDGET, appWidgetKey3, appWidgetKey2, appWidgetKey});
    }

    public static void LIZ() {
        if (!C237700pA.LIZ) {
            WidgetProcessUtil.INSTANCE.getClass();
            WidgetProcessUtil.LJ();
        }
        if (TTTokenManager.LIZ) {
            Lazy lazy = WidgetProcessSPHelper.LIZ;
            WidgetProcessSPHelper.State state = WidgetProcessSPHelper.State.XX_TT_TOKEN;
            String strLJFF = TTTokenManager.LJFF();
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getXTTToken(...)");
            WidgetProcessSPHelper.LJFF(state, strLJFF);
            WidgetProcessSPHelper.State state2 = WidgetProcessSPHelper.State.SDK_VERSION;
            String sDKVersion = AccountService.LIZLLL().getSDKVersion();
            Intrinsics.checkNotNullExpressionValue(sDKVersion, "getSDKVersion(...)");
            WidgetProcessSPHelper.LJFF(state2, sDKVersion);
            return;
        }
        AccountProxyService.get().addTokenInitListener(new C0VYM() { // from class: X.0f5N
            @Override // X.C0VYM
            public final void onInitComplete() {
                Lazy lazy2 = WidgetProcessSPHelper.LIZ;
                WidgetProcessSPHelper.State state3 = WidgetProcessSPHelper.State.XX_TT_TOKEN;
                String strLJFF2 = TTTokenManager.LJFF();
                Intrinsics.checkNotNullExpressionValue(strLJFF2, "getXTTToken(...)");
                WidgetProcessSPHelper.LJFF(state3, strLJFF2);
            }
        });
        Lazy lazy2 = WidgetProcessSPHelper.LIZ;
        WidgetProcessSPHelper.State state3 = WidgetProcessSPHelper.State.SDK_VERSION;
        String sDKVersion2 = AccountService.LIZLLL().getSDKVersion();
        Intrinsics.checkNotNullExpressionValue(sDKVersion2, "getSDKVersion(...)");
        WidgetProcessSPHelper.LJFF(state3, sDKVersion2);
    }

    public final void LIZIZ() {
        long updateInterval;
        boolean z;
        long jLongValue;
        CrashlyticsWrapper.log("AppStateChangeListener", "initStateChangeListener()");
        ITeenModeService.DefaultImpls.addTeenModeStatusListener$default(ComplianceServiceProvider.teenModeService(), this, false, 2, null);
        AccountService.LIZLLL().addLoginOrLogoutListener(this);
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(this);
        EventBusWrapper.register(this);
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(193), 13));
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        Lazy lazy = WidgetProcessSPHelper.LIZ;
        WidgetProcessSPHelper.State state = WidgetProcessSPHelper.State.LOGIN_STATE;
        if (zIsLogin != WidgetProcessSPHelper.LIZ(state)) {
            WidgetProcessSPHelper.LIZLLL(state, zIsLogin);
        }
        boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
        WidgetProcessSPHelper.State state2 = WidgetProcessSPHelper.State.TEEN_MODE;
        if (zIsTeenModeON != WidgetProcessSPHelper.LIZ(state2)) {
            WidgetProcessSPHelper.LIZLLL(state2, zIsTeenModeON);
        }
        boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
        WidgetProcessSPHelper.State state3 = WidgetProcessSPHelper.State.GUEST_MODE;
        if (zIsGuestMode != WidgetProcessSPHelper.LIZ(state3)) {
            WidgetProcessSPHelper.LIZLLL(state3, zIsGuestMode);
        }
        boolean zIsPersonalRecommendOn = ComplianceServiceProvider.businessService().isPersonalRecommendOn();
        WidgetProcessSPHelper.State state4 = WidgetProcessSPHelper.State.PERSONAL_RECOMMEND_STATE;
        if (zIsPersonalRecommendOn != WidgetProcessSPHelper.LIZ(state4)) {
            WidgetProcessSPHelper.LIZLLL(state4, zIsPersonalRecommendOn);
        }
        boolean z2 = C3194015p.LIZ;
        C441110HBi c441110HBiLIZJ = WidgetProcessSPHelper.LIZJ();
        WidgetProcessSPHelper.State state5 = WidgetProcessSPHelper.State.SEARCH_WIDGET_STRATEGY;
        if (z2 != c441110HBiLIZJ.LIZIZ(state5.getValue(), true)) {
            C441100HBh c441100HBhLIZ = WidgetProcessSPHelper.LIZJ().LIZ();
            c441100HBhLIZ.LIZIZ(state5.getValue(), z2);
            c441100HBhLIZ.LIZ();
        }
        Lazy lazy2 = SearchMiuiWidgetUpdateExperiment.LIZ;
        SearchMiuiWidgetUpdateExperiment.Config config = (SearchMiuiWidgetUpdateExperiment.Config) lazy2.getValue();
        if (config != null) {
            updateInterval = config.getUpdateInterval();
        } else {
            updateInterval = 600000;
        }
        C441110HBi c441110HBiLIZJ2 = WidgetProcessSPHelper.LIZJ();
        WidgetProcessSPHelper.State state6 = WidgetProcessSPHelper.State.SEARCH_UPDATE_INTERVAL;
        if (updateInterval != c441110HBiLIZJ2.LIZLLL(state6.getValue(), 600000L)) {
            C441100HBh c441100HBhLIZ2 = WidgetProcessSPHelper.LIZJ().LIZ();
            c441100HBhLIZ2.LIZJ(updateInterval, state6.getValue());
            c441100HBhLIZ2.LIZ();
        }
        SearchMiuiWidgetUpdateExperiment.Config config2 = (SearchMiuiWidgetUpdateExperiment.Config) lazy2.getValue();
        if (config2 != null && config2.getEnableUpdateByClicked()) {
            z = true;
        } else {
            z = false;
        }
        C441110HBi c441110HBiLIZJ3 = WidgetProcessSPHelper.LIZJ();
        WidgetProcessSPHelper.State state7 = WidgetProcessSPHelper.State.SEARCH_ENABLE_UPDATE_BY_CLICKED;
        if (z != c441110HBiLIZJ3.LIZIZ(state7.getValue(), true)) {
            C441100HBh c441100HBhLIZ3 = WidgetProcessSPHelper.LIZJ().LIZ();
            c441100HBhLIZ3.LIZIZ(state7.getValue(), z);
            c441100HBhLIZ3.LIZ();
        }
        boolean zLIZ = SearchWidgetWordsToGuessExp.LIZ();
        C441110HBi c441110HBiLIZJ4 = WidgetProcessSPHelper.LIZJ();
        WidgetProcessSPHelper.State state8 = WidgetProcessSPHelper.State.SEARCH_WIDGET_WORDS_TO_GUESS;
        if (zLIZ != c441110HBiLIZJ4.LIZIZ(state8.getValue(), false)) {
            C441100HBh c441100HBhLIZ4 = WidgetProcessSPHelper.LIZJ().LIZ();
            c441100HBhLIZ4.LIZIZ(state8.getValue(), zLIZ);
            c441100HBhLIZ4.LIZ();
        }
        C783920UiJ.LIZ.getClass();
        C784010UiS c784010UiSLIZ = C783920UiJ.LIZ();
        if (c784010UiSLIZ != null) {
            long jLIZ = c784010UiSLIZ.LIZ();
            if (jLIZ > 0) {
                WidgetProcessSPHelper.LJ(WidgetProcessSPHelper.State.MALL_WIDGET_PERIOD, jLIZ * 60 * 1000);
            }
        }
        Long miuiWidgetRefreshInterval = TaskPageWidgetSettings.LIZ().getMiuiWidgetRefreshInterval();
        if (miuiWidgetRefreshInterval != null) {
            jLongValue = miuiWidgetRefreshInterval.longValue();
        } else {
            jLongValue = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        }
        C441100HBh c441100HBhLIZ5 = WidgetProcessSPHelper.LIZJ().LIZ();
        c441100HBhLIZ5.LIZJ(jLongValue, WidgetProcessSPHelper.State.TASK_PAGE_MIUI_WIDGET_REFRESH_INTERVAL.getValue());
        c441100HBhLIZ5.LIZ();
        boolean zLIZJ = ((C464680I3z) UgRefreshOptExpV2.LIZIZ.getValue()).LIZJ();
        C441100HBh c441100HBhLIZ6 = WidgetProcessSPHelper.LIZJ().LIZ();
        c441100HBhLIZ6.LIZIZ(WidgetProcessSPHelper.State.BASE_ABILITY_IMAGE_OPTIMIZE_EXP.getValue(), zLIZJ);
        c441100HBhLIZ6.LIZ();
        LIZ();
    }

    @Override // X.C18NZ
    public final void LJJLL(boolean z) {
        Lazy lazy = WidgetProcessSPHelper.LIZ;
        WidgetProcessSPHelper.State state = WidgetProcessSPHelper.State.PERSONAL_RECOMMEND_STATE;
        if (WidgetProcessSPHelper.LIZ(state) != z) {
            WidgetProcessSPHelper.LIZLLL(state, z);
            List<AppWidgetKey> list = d;
            AppWidgetKey appWidgetKey = AppWidgetKey.MALL_MIUI_WIDGET;
            Bundle bundle = new Bundle();
            bundle.putBoolean("isFromLoginSucessPage", true);
            LIZLLL("recommend_status_changed", list, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(appWidgetKey, bundle)));
        }
    }

    @Subscribe
    public final void onBasicModeChanged(GuestModeChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Lazy lazy = WidgetProcessSPHelper.LIZ;
        WidgetProcessSPHelper.State state = WidgetProcessSPHelper.State.GUEST_MODE;
        if (event.getStatus() != WidgetProcessSPHelper.LIZ(state)) {
            WidgetProcessSPHelper.LIZLLL(state, event.getStatus());
            List<AppWidgetKey> list = d;
            AppWidgetKey appWidgetKey = AppWidgetKey.MALL_MIUI_WIDGET;
            Bundle bundle = new Bundle();
            bundle.putBoolean("isFromLoginSucessPage", true);
            LIZLLL("teen_mode_change", list, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(appWidgetKey, bundle)));
        }
        LIZJ("onBasicModeChanged");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
    public final void onReceiveServerStatus(boolean z) {
        Lazy lazy = WidgetProcessSPHelper.LIZ;
        WidgetProcessSPHelper.State state = WidgetProcessSPHelper.State.TEEN_MODE;
        if (z != WidgetProcessSPHelper.LIZ(state)) {
            WidgetProcessSPHelper.LIZLLL(state, z);
            List<AppWidgetKey> list = d;
            AppWidgetKey appWidgetKey = AppWidgetKey.MALL_MIUI_WIDGET;
            Bundle bundle = new Bundle();
            bundle.putBoolean("isFromLoginSucessPage", true);
            LIZLLL("teen_mode_change", list, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(appWidgetKey, bundle)));
        }
    }

    public static void LIZJ(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("data_from", str);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        C464620I3t.LIZJ(appContextManager.getApplicationContext(), bundle, AppWidgetKey.TASK_PAGE_MIUI_WIDGET);
        C464620I3t.LIZJ(appContextManager.getApplicationContext(), bundle, AppWidgetKey.TASK_PAGE_APP_WIDGET);
        if (Intrinsics.areEqual(str, "onBasicModeChanged")) {
            C464620I3t.LIZJ(appContextManager.getApplicationContext(), bundle, AppWidgetKey.TASK_PAGE_APP_WIDGET_11);
        }
        C464620I3t.LIZJ(appContextManager.getApplicationContext(), bundle, AppWidgetKey.TASK_PAGE_APP_WIDGET_41);
        C464620I3t.LIZJ(appContextManager.getApplicationContext(), bundle, AppWidgetKey.TASK_PAGE_WEATHER_WIDGET_22);
    }

    public static void LIZLLL(String reason, List appWidgetKeys, Map map) {
        Intrinsics.checkNotNullParameter(appWidgetKeys, "appWidgetKeys");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Iterator it = appWidgetKeys.iterator();
        while (it.hasNext()) {
            AppWidgetKey appWidgetKey = (AppWidgetKey) it.next();
            Bundle bundle = null;
            if (map != null) {
                bundle = (Bundle) map.getOrDefault(appWidgetKey, null);
            }
            if (reason.length() > 0) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putString(MiPushCommandMessage.KEY_REASON, reason);
            }
            C464620I3t.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), bundle, appWidgetKey);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        if (i == 3) {
            Lazy lazy = WidgetProcessSPHelper.LIZ;
            WidgetProcessSPHelper.LIZLLL(WidgetProcessSPHelper.State.LOGIN_STATE, false);
        } else {
            Lazy lazy2 = WidgetProcessSPHelper.LIZ;
            WidgetProcessSPHelper.LIZLLL(WidgetProcessSPHelper.State.LOGIN_STATE, true);
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        AppWidgetKey appWidgetKey = AppWidgetKey.MALL_MIUI_WIDGET;
        Bundle bundle = new Bundle();
        bundle.putBoolean("isFromLoginSucessPage", true);
        C464620I3t.LIZJ(applicationContext, bundle, appWidgetKey);
        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0f5P
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1117810f5M c1117810f5M = C1117810f5M.a;
                C1117810f5M.LIZ();
            }
        });
        LIZLLL("login_or_logout", c, null);
    }
}
