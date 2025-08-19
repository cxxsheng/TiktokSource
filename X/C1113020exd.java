package X;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.marketing.impl.appwidget.action.BaseShoppingWidgetAction;
import com.ss.android.ugc.aweme.marketing.impl.extension.Extensions;
import com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva;
import com.ss.android.ugc.aweme.marketing.impl.model.ShopWidgetInfoApi;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;

/* renamed from: X.0exd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113020exd extends BaseShoppingWidgetAction {
    public static final C1113020exd o = new C1113020exd();
    public static Disposable p;

    public final Uri LJJJJ(String str, String str2) {
        Uri.Builder builderBuildUpon = Uri.parse(str2).buildUpon();
        builderBuildUpon.appendQueryParameter("enter_from", str);
        Uri uriBuild = builderBuildUpon.build();
        if (Intrinsics.areEqual(str2, LJJIJL())) {
            Lazy lazy = Extensions.LIZ;
            String string = uriBuild.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            uriBuild = Uri.parse(Extensions.LIZ(string, false));
        }
        Intrinsics.checkNotNull(uriBuild);
        return uriBuild;
    }

    public final void LJJJJJ(Context context, int[] iArr) {
        for (int i : iArr) {
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d23bc);
            AppWidgetManager.getInstance(context);
            C1113020exd c1113020exd = o;
            c1113020exd.LJJJJJL(context, remoteViews, R.id.du, c1113020exd.LJJJJ("ug_ecom_widget.login_button", c1113020exd.LJJIJLIJ()), "login_button", i);
            C464620I3t.LJ(i, remoteViews, null);
        }
    }

    public final void LJJJJLI(RemoteViews remoteViews, C1113220exx c1113220exx) {
        int i;
        C1113160exr c1113160exr;
        Integer numLIZJ;
        if (LJJIZ()) {
            i = R.drawable.__res_0x7f0844e3;
        } else {
            i = R.drawable.__res_0x7f0800ea;
        }
        if (c1113220exx != null && (c1113160exr = c1113220exx.LIZLLL) != null && (numLIZJ = c1113160exr.LIZJ()) != null && numLIZJ.intValue() == 5) {
            if (LJJIZ()) {
                i = R.drawable.__res_0x7f085cf7;
            } else {
                i = R.drawable.__res_0x7f085cf6;
            }
        }
        remoteViews.setImageViewResource(R.id.dq, i);
    }

    @Override // com.ss.android.ugc.aweme.marketing.impl.appwidget.action.BaseShoppingWidgetAction
    public final void LJJJI(Context context, Bundle bundle) throws JSONException {
        Uri uri;
        String queryParameter;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        String string = bundle.getString("click_target");
        if (string != null && string.length() != 0) {
            String string2 = bundle.getString("origin_schema");
            if (string2 != null && (uri = Uri.parse(string2)) != null && (queryParameter = uri.getQueryParameter("widget_id")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) != null) {
                int iIntValue = intOrNull.intValue();
                C1112890exQ.LIZ(iIntValue).LIZIZ(string);
                String queryParameter2 = uri.getQueryParameter("widget_click_area");
                if (queryParameter2 == null) {
                    queryParameter2 = "";
                }
                String string3 = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                C1112990exa.LIZIZ(iIntValue, string3, queryParameter2);
            }
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            AppWidgetKey appWidgetKey = this.g;
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("isFromLoginSucessPage", true);
            C464620I3t.LIZJ(applicationContext, bundle2, appWidgetKey);
        }
    }

    public final RemoteViews LJJJJI(C1113160exr c1113160exr, int i) throws JSONException, InterruptedException {
        String strLJ;
        String strLIZIZ;
        String strLIZJ;
        String strLJI;
        C1113170exs c1113170exsLIZIZ;
        C1113190exu c1113190exuLIZJ;
        C1113170exs c1113170exsLIZIZ2;
        C1113190exu c1113190exuLIZJ2;
        String strLIZ;
        C1113170exs c1113170exsLIZIZ3;
        C1113190exu c1113190exuLIZJ3;
        C1113170exs c1113170exsLIZIZ4;
        C1113190exu c1113190exuLIZJ4;
        C1113170exs c1113170exsLIZIZ5;
        C1113190exu c1113190exuLIZJ5;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        RemoteViews remoteViews = new RemoteViews(applicationContext.getPackageName(), R.layout.__res_0x7f0d0eeb);
        String str = "";
        if (c1113160exr == null || (c1113170exsLIZIZ5 = c1113160exr.LIZIZ()) == null || (c1113190exuLIZJ5 = c1113170exsLIZIZ5.LIZJ()) == null || (strLJ = c1113190exuLIZJ5.LJ()) == null) {
            strLJ = "";
        }
        remoteViews.setTextViewText(R.id.eb, strLJ);
        C1113070exi.LIZ.getClass();
        remoteViews.setTextViewText(R.id.d__res_0x7f0a00d3, C1113070exi.LIZ(c1113160exr));
        if (c1113160exr == null || (c1113170exsLIZIZ4 = c1113160exr.LIZIZ()) == null || (c1113190exuLIZJ4 = c1113170exsLIZIZ4.LIZJ()) == null || (strLIZIZ = c1113190exuLIZJ4.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        remoteViews.setTextViewText(R.id.d_, strLIZIZ);
        String strLJI2 = null;
        if (c1113160exr != null && (c1113170exsLIZIZ3 = c1113160exr.LIZIZ()) != null && (c1113190exuLIZJ3 = c1113170exsLIZIZ3.LIZJ()) != null) {
            strLIZJ = c1113190exuLIZJ3.LIZJ();
        } else {
            strLIZJ = null;
        }
        Uri uriBuild = Uri.parse(C1113070exi.LJFF(strLIZJ)).buildUpon().build();
        Intrinsics.checkNotNull(uriBuild);
        if (c1113160exr != null && (strLIZ = c1113160exr.LIZ()) != null) {
            str = strLIZ;
        }
        LJJJJJL(applicationContext, remoteViews, R.id.so5, uriBuild, str, i);
        ExecutorService executorService = C1113120exn.LIZ;
        if (c1113160exr != null && (c1113170exsLIZIZ2 = c1113160exr.LIZIZ()) != null && (c1113190exuLIZJ2 = c1113170exsLIZIZ2.LIZJ()) != null) {
            strLJI = c1113190exuLIZJ2.LJI();
        } else {
            strLJI = null;
        }
        C1113120exn.LIZIZ(remoteViews, R.id.d__res_0x7f0a00d5, strLJI, R.drawable.__res_0x7f08010d, 44, 44, 8);
        String string = uriBuild.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (c1113160exr != null && (c1113170exsLIZIZ = c1113160exr.LIZIZ()) != null && (c1113190exuLIZJ = c1113170exsLIZIZ.LIZJ()) != null) {
            strLJI2 = c1113190exuLIZJ.LJI();
        }
        C1112990exa.LIZJ(i, 1, string, strLJI2);
        return remoteViews;
    }

    @Override // com.ss.android.ugc.aweme.marketing.impl.appwidget.action.BaseShoppingWidgetAction
    public final void LJJJIL(final Context context, final Bundle bundle, final int[] widgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
        ExecutorService executorService = C1113120exn.LIZ;
        C1113120exn.LIZ.execute(new Runnable() { // from class: X.0exX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final boolean z;
                String str;
                Bundle bundle2 = bundle;
                if (bundle2 != null) {
                    z = bundle2.getBoolean("isFromLoginSucessPage");
                } else {
                    z = false;
                }
                if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
                    if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                        C1113020exd.o.LJJJJIZL(context, widgetIds, true, 4);
                        return;
                    }
                    if (!AccountProxyService.userService().isLogin()) {
                        C1113020exd.o.LJJJJJ(context, widgetIds);
                        return;
                    }
                    C1113020exd c1113020exd = C1113020exd.o;
                    final Context context2 = context;
                    final int[] iArr = widgetIds;
                    c1113020exd.getClass();
                    Disposable disposable = C1113020exd.p;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    ShopWidgetInfoApi shopWidgetInfoApi = (ShopWidgetInfoApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://growth.ecombdapi.com").build().create(ShopWidgetInfoApi.class);
                    String strLJ = ShoppingAppWidgetKeva.LJ();
                    ShoppingAppWidgetKeva.LIZ.getClass();
                    long j = ShoppingAppWidgetKeva.LIZJ().getLong("last_enter_install_time", 0L);
                    String strLIZLLL = ShoppingAppWidgetKeva.LIZLLL();
                    C1112900exR c1112900exR = new C1112900exR();
                    if (ABManager.getInstance().getIntValue(true, "ec_2x2_widget_card_order", 31744, 0) == 1) {
                        str = "6183fc705cc8428ca4180e6c4e474a95";
                    } else if (c1113020exd.LJJIZ()) {
                        str = "d7bd852450f84f4bb7e3c8ef302e23c7";
                    } else {
                        str = "ad7414fe1dfc40408b761ef05e2da353";
                    }
                    c1112900exR.LJII(str);
                    c1112900exR.LJI(strLIZLLL);
                    c1112900exR.LIZJ(Long.valueOf(j));
                    c1112900exR.LIZIZ(strLJ);
                    shopWidgetInfoApi.getEcomMobileWidgetResponseV2POST(c1112900exR).subscribeOn(Schedulers.trampoline()).observeOn(Schedulers.trampoline()).subscribe(new Observer<C969700bET>() { // from class: X.0exl
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                            C1113020exd.p = d;
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            C1113020exd.o.LJJJJIZL(context2, iArr, z, 3);
                        }

                        /* JADX WARN: Can't wrap try/catch for region: R(12:187|(20:189|(1:191)|(2:262|197)(1:196)|198|264|199|(1:205)(2:253|(1:255)(1:256))|206|(1:208)(1:252)|209|(1:213)|214|(6:218|(1:251)(1:222)|223|(1:227)|228|(5:230|(1:249)(1:234)|235|(1:239)|240)(1:250))|241|(1:243)|244|(1:246)(1:248)|247|27|(1:73)(1:31))(1:194)|195|(0)(0)|198|264|199|(0)(0)|206|(0)(0)|209|(11:211|213|214|(3:216|218|(4:220|251|223|(4:225|227|228|(0)(0))(0))(0))|241|(0)|244|(0)(0)|247|27|(2:29|73)(0))(0)) */
                        /* JADX WARN: Code restructure failed: missing block: B:202:0x049b, code lost:
                        
                            r14 = th;
                         */
                        /* JADX WARN: Removed duplicated region for block: B:160:0x03d1  */
                        /* JADX WARN: Removed duplicated region for block: B:165:0x03e1  */
                        /* JADX WARN: Removed duplicated region for block: B:170:0x03f1  */
                        /* JADX WARN: Removed duplicated region for block: B:173:0x03f7  */
                        /* JADX WARN: Removed duplicated region for block: B:176:0x0424  */
                        /* JADX WARN: Removed duplicated region for block: B:179:0x043f  */
                        /* JADX WARN: Removed duplicated region for block: B:181:0x0449  */
                        /* JADX WARN: Removed duplicated region for block: B:182:0x044b  */
                        /* JADX WARN: Removed duplicated region for block: B:183:0x044e  */
                        /* JADX WARN: Removed duplicated region for block: B:196:0x0483  */
                        /* JADX WARN: Removed duplicated region for block: B:205:0x04b0  */
                        /* JADX WARN: Removed duplicated region for block: B:208:0x04bf  */
                        /* JADX WARN: Removed duplicated region for block: B:211:0x04d8  */
                        /* JADX WARN: Removed duplicated region for block: B:213:0x04de  */
                        /* JADX WARN: Removed duplicated region for block: B:227:0x0525  */
                        /* JADX WARN: Removed duplicated region for block: B:230:0x054e  */
                        /* JADX WARN: Removed duplicated region for block: B:243:0x059b  */
                        /* JADX WARN: Removed duplicated region for block: B:246:0x05a4  */
                        /* JADX WARN: Removed duplicated region for block: B:248:0x05cb  */
                        /* JADX WARN: Removed duplicated region for block: B:250:0x05d0  */
                        /* JADX WARN: Removed duplicated region for block: B:251:0x05d6  */
                        /* JADX WARN: Removed duplicated region for block: B:252:0x05da  */
                        /* JADX WARN: Removed duplicated region for block: B:253:0x05de  */
                        /* JADX WARN: Removed duplicated region for block: B:262:0x0485 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:27:0x009a A[PHI: r0
                          0x009a: PHI (r0v41 android.widget.RemoteViews) = (r0v23 android.widget.RemoteViews), (r0v42 android.widget.RemoteViews) binds: [B:247:0x05a8, B:26:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:29:0x00a0  */
                        /* JADX WARN: Removed duplicated region for block: B:34:0x00ad  */
                        /* JADX WARN: Removed duplicated region for block: B:37:0x0143  */
                        /* JADX WARN: Removed duplicated region for block: B:42:0x0169  */
                        /* JADX WARN: Removed duplicated region for block: B:50:0x01b5  */
                        /* JADX WARN: Removed duplicated region for block: B:55:0x01fd  */
                        /* JADX WARN: Removed duplicated region for block: B:60:0x0218  */
                        /* JADX WARN: Removed duplicated region for block: B:63:0x0225  */
                        /* JADX WARN: Removed duplicated region for block: B:67:0x0259  */
                        /* JADX WARN: Removed duplicated region for block: B:68:0x025b  */
                        /* JADX WARN: Removed duplicated region for block: B:70:0x0261  */
                        /* JADX WARN: Removed duplicated region for block: B:71:0x0268  */
                        /* JADX WARN: Removed duplicated region for block: B:72:0x026b  */
                        /* JADX WARN: Removed duplicated region for block: B:73:0x0276 A[PHI: r0
                          0x0276: PHI (r0v28 android.widget.RemoteViews) = (r0v41 android.widget.RemoteViews), (r0v41 android.widget.RemoteViews), (r0v42 android.widget.RemoteViews) binds: [B:28:0x009e, B:30:0x00a5, B:26:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
                        @Override // io.reactivex.Observer
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onNext(X.C969700bET r35) throws org.json.JSONException, java.lang.InterruptedException {
                            /*
                                Method dump skipped, instructions count: 1553
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1113100exl.onNext(java.lang.Object):void");
                        }
                    });
                    return;
                }
                C1113020exd.o.LJJJJJ(context, widgetIds);
            }
        });
    }

    public final void LJJJJIZL(Context context, int[] iArr, boolean z, int i) {
        if (iArr != null) {
            int length = iArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i3 < length) {
                int i4 = iArr[i3];
                ShoppingAppWidgetKeva.LIZ.getClass();
                Keva kevaLIZJ = ShoppingAppWidgetKeva.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i4);
                sb.append("isFirstUpdate");
                if (kevaLIZJ.getBoolean(StringBuilderCache.release(sb), true) || z) {
                    RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d23ba);
                    RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0ee8);
                    remoteViews.setViewVisibility(R.id.hao, i2);
                    remoteViews.addView(R.id.hao, remoteViews2);
                    C1113020exd c1113020exd = o;
                    c1113020exd.LJJJJLI(remoteViews, null);
                    AppWidgetManager.getInstance(context);
                    if (!ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                        remoteViews2.setTextViewText(R.id.cl, context.getString(R.string.__res_0x7f11b8c4));
                        remoteViews2.setTextViewText(R.id.co, context.getString(R.string.__res_0x7f1151f7));
                    }
                    remoteViews2.setImageViewResource(R.id.dr, R.drawable.__res_0x7f0800ca);
                    c1113020exd.LJJJJJL(context, remoteViews, R.id.ds, c1113020exd.LJJJJ("ug_ecom_widget.top_unknow", c1113020exd.LJJIJL()), "top_unknow", i4);
                    c1113020exd.LJJJJJL(context, remoteViews, R.id.eg, c1113020exd.LJJJJ("ug_ecom_widget.order_logistics_info_tab", c1113020exd.LJJIJL()), "order_logistics_info_tab", i4);
                    c1113020exd.LJJJJJL(context, remoteViews, R.id.ct, c1113020exd.LJJJJ("ug_ecom_widget.ecom_selected_live_tab", c1113020exd.LJJIJL()), "ecom_selected_live_tab", i4);
                    c1113020exd.LJJJJJL(context, remoteViews, R.id.hv, c1113020exd.LJJJJ("ug_ecom_widget.explosive_subsidy_tab", c1113020exd.LJJIJL()), "xtab_homepage_tab", i4);
                    C464620I3t.LJ(i4, remoteViews, null);
                    Keva kevaLIZJ2 = ShoppingAppWidgetKeva.LIZJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(i4);
                    sb2.append("isFirstUpdate");
                    kevaLIZJ2.storeBoolean(StringBuilderCache.release(sb2), false);
                }
                i3++;
                i2 = 0;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b5 A[PHI: r0
      0x00b5: PHI (r0v25 java.lang.String) = (r0v21 java.lang.String), (r0v26 java.lang.String) binds: [B:24:0x00b1, B:15:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJL(android.content.Context r11, android.widget.RemoteViews r12, int r13, android.net.Uri r14, java.lang.String r15, int r16) {
        /*
            r10 = this;
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            r3 = r10
            if (r0 != 0) goto L30
            java.lang.String r2 = "enter_from"
            if (r14 == 0) goto Lb8
            java.lang.String r0 = r14.getQueryParameter(r2)
            if (r0 == 0) goto Lb8
            int r0 = r0.length()
            if (r0 == 0) goto Lb8
            r0 = 0
        L1c:
            java.lang.String r1 = ""
            if (r0 != 0) goto L96
            if (r14 == 0) goto L28
            java.lang.String r0 = r14.getQueryParameter(r2)
            if (r0 != 0) goto Lb5
        L28:
            java.lang.String r0 = r3.LJJIJLIJ()
            android.net.Uri r14 = r3.LJJJJ(r1, r0)
        L30:
            android.content.Intent r5 = new android.content.Intent
            r5.<init>()
            java.lang.String r0 = r11.getPackageName()
            r5.setPackage(r0)
            android.content.ComponentName r2 = new android.content.ComponentName
            java.lang.String r1 = r11.getPackageName()
            com.ss.android.ugc.aweme.deeplink.IDeepLinkService r0 = com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl.LIZ()
            java.lang.Class r0 = r0.DeepLinkHandlerActivity_class()
            java.lang.String r0 = r0.getName()
            r2.<init>(r1, r0)
            r5.setComponent(r2)
            android.net.Uri$Builder r2 = r14.buildUpon()
            java.lang.String r1 = "is_from_widget"
            java.lang.String r0 = "true"
            r2.appendQueryParameter(r1, r0)
            com.example.ug.explore.api.widget.AppWidgetKey r0 = com.example.ug.explore.api.widget.AppWidgetKey.SHOPPING_APP_WIDGET
            java.lang.String r1 = r0.getValue()
            java.lang.String r0 = "widget_type"
            r2.appendQueryParameter(r0, r1)
            java.lang.String r0 = "widget_click_area"
            r7 = r15
            r2.appendQueryParameter(r0, r7)
            android.net.Uri r0 = r2.build()
            r5.setData(r0)
            com.example.ug.explore.api.widget.AppWidgetKey r6 = r3.g
            kotlin.jvm.functions.Function0<java.lang.String> r0 = r3.k
            java.lang.Object r9 = r0.invoke()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r8 = "widget"
            r4 = r16
            r3.LJIILIIL(r4, r5, r6, r7, r8, r9)
            int r1 = r12.hashCode()
            r0 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(r11, r1, r5, r0)
            r12.setOnClickPendingIntent(r13, r0)
            return
        L96:
            if (r14 == 0) goto La0
            java.lang.String r0 = "url"
            java.lang.String r0 = r14.getQueryParameter(r0)
            if (r0 != 0) goto La1
        La0:
            r0 = r1
        La1:
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.net.Uri$Builder r0 = r0.buildUpon()
            android.net.Uri r0 = r0.build()
            java.lang.String r0 = r0.getQueryParameter(r2)
            if (r0 != 0) goto Lb5
            goto L28
        Lb5:
            r1 = r0
            goto L28
        Lb8:
            r0 = 1
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1113020exd.LJJJJJL(android.content.Context, android.widget.RemoteViews, int, android.net.Uri, java.lang.String, int):void");
    }
}
