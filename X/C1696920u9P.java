package X;

import X.C1251120iYN;
import X.C1252660iar;
import X.C1252820ib7;
import X.C1289000jXT;
import X.C1696790u9C;
import X.C1696920u9P;
import X.C784830Ujm;
import X.InterfaceC1255020ief;
import Y.AActionS593S0100000_33;
import Y.AConsumerS120S0100000_33;
import Y.AFunctionS465S0100000_33;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.entertainment.ab.PlayletStartOptExp;
import com.ss.android.ugc.aweme.entertainment.mob.network.MobNetworkInterceptor;
import com.ss.android.ugc.aweme.exp.PlayletSchemaKeyConfig;
import com.ss.android.ugc.aweme.exp.PlayletSchemaKeyWhitelistSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.playlet.api.PlayletDetailApi;
import com.ss.android.ugc.aweme.playlet.model.PlayletList;
import com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager;
import com.ss.android.ugc.aweme.playlet.preload.PlayletPreloadParamHandler;
import com.ss.android.ugc.aweme.playlet.setting.PlayletOuterPreloadSetting;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.ObservableSource;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS158S1100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0u9P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1696920u9P extends AbstractC2276421Dwj<C1696790u9C> {
    public final AtomicBoolean LJFF;
    public final AtomicBoolean LJI;
    public final AtomicBoolean LJII;
    public final String LJIIIIZZ;
    public final PlayletDetailApi LJIIIZ;

    @Override // X.AbstractC2276421Dwj
    public final C1696790u9C LIZLLL() {
        long jLongValue;
        String str;
        final String strRelease;
        Object objLIZ;
        String strLJJJJJ;
        C1251120iYN c1251120iYN;
        C1252820ib7 c1252820ib7LIZLLL;
        String str2;
        Long longOrNull;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String strLIZIZ = this.LIZ.LIZIZ();
        Uri uri = Uri.parse(this.LIZ.LIZIZ());
        final String queryParameter = uri.getQueryParameter("playlet_id");
        String str3 = "";
        if (queryParameter == null) {
            queryParameter = "";
        }
        String queryParameter2 = uri.getQueryParameter("from");
        if (queryParameter2 != null) {
            str3 = queryParameter2;
        }
        String queryParameter3 = uri.getQueryParameter("from_order");
        if (queryParameter3 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter3)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 1;
        }
        PlayletSchemaKeyConfig[] playletSchemaKeyConfigArr = (PlayletSchemaKeyConfig[]) PlayletSchemaKeyWhitelistSetting.LIZIZ.getValue();
        final ArrayList arrayList = new ArrayList();
        int length = playletSchemaKeyConfigArr.length;
        int i = 0;
        while (true) {
            str = null;
            if (i >= length) {
                break;
            }
            PlayletSchemaKeyConfig playletSchemaKeyConfig = playletSchemaKeyConfigArr[i];
            String queryParameter4 = uri.getQueryParameter(playletSchemaKeyConfig.getKeyName());
            if (queryParameter4 != null && queryParameter4.length() > 0) {
                playletSchemaKeyConfig.setValue(queryParameter4);
                arrayList.add(playletSchemaKeyConfig);
            }
            i++;
        }
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        C1289000jXT.LIZ("onExecute preloadSpTask");
        if (((Boolean) PlayletStartOptExp.LJIIJ.getValue()).booleanValue()) {
            QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0u9R
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1289000jXT.LIZ("onExecute preloadSpTask");
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    C20341814bt.LIZIZ(appContextManager.getApplicationContext());
                    TimeManager.inst();
                    KevaSpAopHook.getSharedPreferences(appContextManager.getApplicationContext(), this.a.LJIIIIZZ, 0);
                    longRef.element = System.currentTimeMillis() - longRef.element;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onExecute preloadSpTask: ");
                    sb.append(longRef.element);
                    C1289000jXT.LIZ(StringBuilderCache.release(sb));
                }
            });
        }
        if (TextUtils.isEmpty("from")) {
            strRelease = "playlet";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playlet_");
            sb.append(str3);
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("触发短剧PlayletPreloadTask onExecute playletId =  ");
        sb2.append(queryParameter);
        C1289000jXT.LIZ(StringBuilderCache.release(sb2));
        final C1696790u9C c1696790u9C = new C1696790u9C(0);
        Lazy lazy = PlayletOuterPreloadSetting.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            JatoXL.bindBigCore();
        }
        final long jMax = Math.max(jLongValue, 1L) - 1;
        final Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.element = System.currentTimeMillis();
        IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null || iRouteMonitorApiLJJJJLL == null || (strLJJJJJ = iRouteMonitorApiLJJJJLL.LJJJJJ(topActivity)) == null || strLJJJJJ.length() == 0) {
            InterfaceC1255020ief interfaceC1255020ief = this.LIZ;
            if (interfaceC1255020ief != null) {
                objLIZ = interfaceC1255020ief.LIZ();
            } else {
                objLIZ = null;
            }
            if ((objLIZ instanceof C1251120iYN) && (c1251120iYN = (C1251120iYN) objLIZ) != null && (c1252820ib7LIZLLL = C1252660iar.LIZLLL(c1251120iYN, false)) != null) {
                str = c1252820ib7LIZLLL.LJJI;
            }
            strLJJJJJ = str;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("markPreloadDataInRoute: session:");
        sb3.append(strLJJJJJ);
        ColdStartManager.LJII(StringBuilderCache.release(sb3));
        if (strLJJJJJ != null && iRouteMonitorApiLJJJJLL != null) {
            if (AccountProxyService.userService().isLogin()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            iRouteMonitorApiLJJJJLL.LJIILL(strLJJJJJ, "is_login", str2);
        }
        PlayletDetailApi api = this.LJIIIZ;
        Intrinsics.checkNotNullExpressionValue(api, "api");
        final long j = jLongValue;
        ColdStartManager.LIZIZ(api, queryParameter, strLIZIZ).flatMap(new AFunctionS465S0100000_33(new Function1<String, ObservableSource<? extends PlayletList>>() { // from class: com.ss.android.ugc.aweme.playlet.preload.PlayletPreloadTask$onExecute$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ObservableSource<? extends PlayletList> invoke(String str4) {
                String it = str4;
                Intrinsics.checkNotNullParameter(it, "it");
                PlayletDetailApi playletDetailApi = this.this$0.LJIIIZ;
                String str5 = queryParameter;
                long j2 = jMax;
                String str6 = strRelease;
                long j3 = j;
                boolean zLJFF = ColdStartManager.LJFF("toufanglahuo");
                return playletDetailApi.getPlayletListAweme(str5, j2, 1, 2, "preload", str6, 1, j3, 0, null, zLJFF ? 1 : 0, null, j, 0, 0, null, null, null, null, C784830Ujm.LIZ(arrayList, false), null, null, null);
            }
        }, 17)).flatMap(new AFunctionS465S0100000_33(new ALambdaS158S1100000_33(this, queryParameter, 7), 17)).blockingSubscribe(new AConsumerS120S0100000_33((Function1) new Function1<Aweme, Unit>() { // from class: com.ss.android.ugc.aweme.playlet.preload.PlayletPreloadTask$onExecute$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Aweme aweme) {
                String strLJJJJJ2;
                Object objLIZ2;
                C1251120iYN c1251120iYN2;
                C1252820ib7 c1252820ib7LIZLLL2;
                Aweme aweme2 = aweme;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("触发短剧接口请求耗时  ");
                sb4.append(System.currentTimeMillis() - longRef2.element);
                C1289000jXT.LIZ(StringBuilderCache.release(sb4));
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                C1696790u9C c1696790u9C2 = c1696790u9C;
                c1696790u9C2.LIZ = aweme2;
                c1696790u9C2.LIZJ = true;
                c1696790u9C2.LIZLLL = jCurrentTimeMillis2;
                this.LJFF.getAndSet(true);
                C1696920u9P c1696920u9P = this;
                c1696920u9P.getClass();
                IRouteMonitorApi iRouteMonitorApiLJJJJLL2 = RouteMonitor.LJJJJLL();
                Activity topActivity2 = ActivityStack.getTopActivity();
                String str4 = null;
                if (topActivity2 != null && iRouteMonitorApiLJJJJLL2 != null) {
                    strLJJJJJ2 = iRouteMonitorApiLJJJJLL2.LJJJJJ(topActivity2);
                } else {
                    strLJJJJJ2 = null;
                }
                if (strLJJJJJ2 == null || strLJJJJJ2.length() == 0) {
                    InterfaceC1255020ief interfaceC1255020ief2 = c1696920u9P.LIZ;
                    if (interfaceC1255020ief2 != null) {
                        objLIZ2 = interfaceC1255020ief2.LIZ();
                    } else {
                        objLIZ2 = null;
                    }
                    if ((objLIZ2 instanceof C1251120iYN) && (c1251120iYN2 = (C1251120iYN) objLIZ2) != null && (c1252820ib7LIZLLL2 = C1252660iar.LIZLLL(c1251120iYN2, false)) != null) {
                        str4 = c1252820ib7LIZLLL2.LJJI;
                    }
                    strLJJJJJ2 = str4;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("markPreloadDataInRoute: session:");
                sb5.append(strLJJJJJ2);
                ColdStartManager.LJII(StringBuilderCache.release(sb5));
                if (strLJJJJJ2 != null && iRouteMonitorApiLJJJJLL2 != null) {
                    iRouteMonitorApiLJJJJLL2.LJIILL(strLJJJJJ2, "is_preload_playlet_data", ProfileManager.VERSION);
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("PlayletPreloadTask success aid =  ");
                sb6.append(aweme2.getAid());
                C1289000jXT.LIZ(StringBuilderCache.release(sb6));
                this.LJI.getAndSet(true);
                this.LJII.getAndSet(true);
                ColdStartManager.LJ();
                return Unit.INSTANCE;
            }
        }, 80), new AConsumerS120S0100000_33((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.playlet.preload.PlayletPreloadTask$onExecute$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0073  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Throwable r8) {
                /*
                    r7 = this;
                    java.lang.Throwable r8 = (java.lang.Throwable) r8
                    com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager.LJ()
                    boolean r0 = r8 instanceof com.ss.android.ugc.aweme.playlet.optimize.CanNotEnterThrowable
                    r3 = 1
                    r6 = 0
                    if (r0 == 0) goto L73
                    r0 = r8
                    com.ss.android.ugc.aweme.playlet.optimize.CanNotEnterThrowable r0 = (com.ss.android.ugc.aweme.playlet.optimize.CanNotEnterThrowable) r0
                    X.08E7 r1 = r0.getData()
                    java.lang.String r0 = "available"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    boolean r0 = com.ss.android.ugc.aweme.playlet.exp.PlayletColdStartExp.LIZ()
                    if (r0 == 0) goto L73
                    boolean r0 = r1.LIZ
                    if (r0 != 0) goto L70
                    boolean r0 = com.ss.android.ugc.aweme.playlet.exp.PlayletColdStartExp.LIZIZ()
                    if (r0 == 0) goto L70
                    boolean r0 = com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager.LJIIJ
                    if (r0 != 0) goto L70
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.playlet.exp.PlayletColdStartExp.LJFF
                    java.lang.Object r0 = r0.getValue()
                    java.lang.String r0 = (java.lang.String) r0
                    if (r0 == 0) goto L70
                    int r0 = r0.length()
                    if (r0 == 0) goto L70
                    com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager.LJIIJ = r3
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "handleStartPlayletColdChain "
                    r1.append(r0)
                    java.lang.String r0 = com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager.LIZJ()
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager.LJII(r0)
                    com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
                    com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                    android.content.Context r1 = r0.getApplicationContext()
                    java.lang.String r0 = com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager.LIZJ()
                    com.bytedance.router.SmartRoute r1 = com.bytedance.router.SmartRouter.buildRoute(r1, r0)
                    X.0u9Z r0 = new X.0u9Z
                    r0.<init>()
                    r1.withCallback(r0)
                    r1.open()
                L70:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L73:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "PlayletPreloadTask fail error = "
                    r1.append(r0)
                    java.lang.String r0 = r8.getMessage()
                    r1.append(r0)
                    r0 = 32
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C1289000jXT.LIZ(r0)
                    X.0u9P r5 = r7.this$0
                    java.lang.String r4 = r3
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                    int r0 = X.C21237017wz.LIZ(r8)
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                    java.lang.String r0 = r8.getMessage()
                    java.lang.String r1 = java.lang.String.valueOf(r0)
                    r5.getClass()
                    java.lang.String r0 = ""
                    X.C1696920u9P.LJFF(r4, r2, r1, r0)
                    X.0u9C r0 = r4
                    r0.LIZJ = r6
                    r0.LIZIZ = r8
                    X.0u9P r0 = r7.this$0
                    java.util.concurrent.atomic.AtomicBoolean r0 = r0.LJI
                    r0.getAndSet(r3)
                    X.0u9P r0 = r7.this$0
                    java.util.concurrent.atomic.AtomicBoolean r0 = r0.LJII
                    r0.getAndSet(r6)
                    goto L70
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.preload.PlayletPreloadTask$onExecute$4.invoke(java.lang.Object):java.lang.Object");
            }
        }, 80), new AActionS593S0100000_33(this, 3));
        if (((Boolean) lazy.getValue()).booleanValue()) {
            JatoXL.resetCoreBind();
        }
        return c1696790u9C;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1696920u9P(InterfaceC1255020ief context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJFF = new AtomicBoolean(false);
        this.LJI = new AtomicBoolean(false);
        this.LJII = new AtomicBoolean(false);
        this.LJIIIIZZ = "aweme_ug_data_sdk_setting";
        IBuilder iBuilderAddInterceptor = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).addInterceptor(new MobNetworkInterceptor());
        iBuilderAddInterceptor.getPartnerGroup().LIZ(PlayletPreloadParamHandler.LIZ);
        this.LJIIIZ = (PlayletDetailApi) iBuilderAddInterceptor.build().create(PlayletDetailApi.class);
    }

    public static void LJFF(String str, Integer num, String str2, String str3) {
        String str4;
        String str5;
        String string;
        String string2;
        String str6 = "";
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "playlet");
        linkedHashMap.put("previous_page", "toufanglahuo");
        linkedHashMap.put("is_from_pay_success_refresh", "0");
        linkedHashMap.put("is_first_refresh", ProfileManager.VERSION);
        linkedHashMap.put("status", "fail");
        if (str == null) {
            str5 = "";
        } else {
            str5 = str;
        }
        linkedHashMap.put("series_id", str5);
        linkedHashMap.put("log_id", str4);
        linkedHashMap.put("error_msg", str2);
        if (num == null || (string = num.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("error_code", string);
        linkedHashMap.put("is_preload", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("series_view_model_refresh_request_status", linkedHashMap, "com.ss.android.ugc.aweme.playlet.preload.PlayletPreloadTask", "com.ss.android.ugc.aweme.playlet.preload.PlayletPreloadTask", "monitorRefreshRequestStatus", "(Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
        C1695620u7J c1695620u7J = C1695620u7J.LIZIZ;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("error_msg", str2);
        if (num == null || (string2 = num.toString()) == null) {
            string2 = "";
        }
        pairArr[1] = TuplesKt.to("error_code", string2);
        if (str3 != null) {
            str6 = str3;
        }
        pairArr[2] = TuplesKt.to("request_id", str6);
        pairArr[3] = TuplesKt.to("enter_from", "playlet");
        pairArr[4] = TuplesKt.to("previous_page", "toufanglahuo");
        pairArr[5] = TuplesKt.to("is_preload", ProfileManager.VERSION);
        c1695620u7J.LJIILLIIL(null, str, MapsKt__MapsKt.mutableMapOf(pairArr));
    }
}
