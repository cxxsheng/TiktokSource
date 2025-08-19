package X;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.marketing.impl.appwidget.action.BaseShoppingWidgetAction;
import com.ss.android.ugc.aweme.marketing.impl.extension.Extensions;
import com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva;
import com.ss.android.ugc.aweme.marketing.impl.model.ShopWidgetInfoApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0exb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113000exb extends BaseShoppingWidgetAction {
    public static final C1113000exb o = new C1113000exb();
    public static String[] p = {"0", "0", "0", "0"};
    public static final Map<String, JSONObject> q = new LinkedHashMap();

    public final void LJJJJIZL(Context context) throws JSONException {
        RemoteViews remoteViews;
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey = this.g;
        installStatusUtilLIZIZ.getClass();
        int[] iArrLJ = InstallStatusUtil.LJ(context, appWidgetKey);
        if (iArrLJ.length == 0) {
            return;
        }
        if (BaseShoppingWidgetAction.LJJJ()) {
            remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0042);
        } else {
            remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0045);
        }
        if (BaseShoppingWidgetAction.LJJJ()) {
            remoteViews.setImageViewResource(R.id.dv, R.drawable.__res_0x7f08018b);
            remoteViews.setViewVisibility(R.id.dr, 8);
            remoteViews.setViewVisibility(R.id.bz, 8);
        }
        AppWidgetManager.getInstance(context);
        remoteViews.setViewVisibility(R.id.du, 0);
        LJJJJJ(context, remoteViews, R.id.du, LJJJJ("ug_ecom_widget.login_button", LJJIJLIJ()), "login_button", 0, -1, null);
        for (int i : iArrLJ) {
            C464620I3t.LJ(i, remoteViews, null);
        }
    }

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

    public final void LJJJJLI(RemoteViews remoteViews, C1113220exx c1113220exx) {
        int i;
        int iIntValue;
        C1113160exr c1113160exr;
        Integer numLIZJ;
        if (LJJIZ()) {
            if (BaseShoppingWidgetAction.LJJJ()) {
                i = R.drawable.__res_0x7f08748e;
            } else {
                i = R.drawable.__res_0x7f0844e3;
            }
        } else if (BaseShoppingWidgetAction.LJJJ()) {
            i = R.drawable.__res_0x7f08018a;
        } else {
            i = R.drawable.__res_0x7f0800ea;
        }
        if (c1113220exx != null && (c1113160exr = c1113220exx.LIZLLL) != null && (numLIZJ = c1113160exr.LIZJ()) != null) {
            iIntValue = numLIZJ.intValue();
            if (iIntValue == 5) {
                if (LJJIZ()) {
                    i = R.drawable.__res_0x7f085cf7;
                } else {
                    i = R.drawable.__res_0x7f085cf6;
                }
            }
        } else {
            iIntValue = 0;
        }
        remoteViews.setImageViewResource(R.id.dq, i);
        if (BaseShoppingWidgetAction.LJJJ() && iIntValue == 2) {
            remoteViews.setViewVisibility(R.id.dq, 8);
        } else {
            remoteViews.setViewVisibility(R.id.dq, 0);
        }
    }

    public static void LJJJJL(int i, RemoteViews remoteViews) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 5) {
                        remoteViews.setViewVisibility(R.id.dr, 0);
                        remoteViews.setViewVisibility(R.id.cn, 8);
                        remoteViews.setViewVisibility(R.id.cm, 8);
                        remoteViews.setViewVisibility(R.id.dt, 8);
                        remoteViews.setViewVisibility(R.id.ea, 8);
                        remoteViews.setViewVisibility(R.id.el, 8);
                        remoteViews.setViewVisibility(R.id.ew, 8);
                        remoteViews.setViewVisibility(R.id.e0, 8);
                        remoteViews.setViewVisibility(R.id.h__res_0x7f0a0174, 0);
                        return;
                    }
                    return;
                }
                remoteViews.setViewVisibility(R.id.dr, 0);
                remoteViews.setViewVisibility(R.id.cn, 8);
                remoteViews.setViewVisibility(R.id.cm, 8);
                remoteViews.setViewVisibility(R.id.dt, 8);
                remoteViews.setViewVisibility(R.id.ea, 8);
                remoteViews.setViewVisibility(R.id.el, 8);
                remoteViews.setViewVisibility(R.id.ew, 0);
                remoteViews.setViewVisibility(R.id.e0, 0);
                remoteViews.setViewVisibility(R.id.h__res_0x7f0a0174, 8);
                return;
            }
            remoteViews.setViewVisibility(R.id.dr, 0);
            remoteViews.setViewVisibility(R.id.cn, 0);
            remoteViews.setViewVisibility(R.id.cm, 0);
            remoteViews.setViewVisibility(R.id.dt, 0);
            remoteViews.setViewVisibility(R.id.ea, 8);
            remoteViews.setViewVisibility(R.id.el, 8);
            remoteViews.setViewVisibility(R.id.ew, 8);
            remoteViews.setViewVisibility(R.id.e0, 8);
            remoteViews.setViewVisibility(R.id.h__res_0x7f0a0174, 8);
            return;
        }
        remoteViews.setViewVisibility(R.id.dr, 0);
        remoteViews.setViewVisibility(R.id.cn, 8);
        remoteViews.setViewVisibility(R.id.cm, 8);
        remoteViews.setViewVisibility(R.id.dt, 8);
        remoteViews.setViewVisibility(R.id.ea, 0);
        remoteViews.setViewVisibility(R.id.el, 0);
        remoteViews.setViewVisibility(R.id.ew, 8);
        remoteViews.setViewVisibility(R.id.e0, 8);
        remoteViews.setViewVisibility(R.id.h__res_0x7f0a0174, 8);
    }

    @Override // com.ss.android.ugc.aweme.marketing.impl.appwidget.action.BaseShoppingWidgetAction
    public final void LJJJI(Context context, Bundle bundle) throws JSONException {
        boolean z;
        Uri uri;
        String queryParameter;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        String string = bundle.getString("click_target");
        if (string != null && string.length() != 0) {
            Map<String, JSONObject> map = q;
            if (map != null && !map.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            String str = "";
            if (z) {
                try {
                    ShoppingAppWidgetKeva.LIZ.getClass();
                    String string2 = ShoppingAppWidgetKeva.LIZJ().getString("shopping_widget_click_params", "");
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    Map<? extends String, ? extends JSONObject> map2 = (Map) GsonUtil.fromJson(string2, new TypeToken<Map<String, JSONObject>>() { // from class: X.01o7
                    }.getType());
                    if (map2 != null && !map2.isEmpty()) {
                        map.putAll(map2);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mar.im.app3.act1.sho49", "gclp", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            JSONObject jSONObject = (JSONObject) ((LinkedHashMap) q).get(string);
            if (jSONObject == null) {
                return;
            }
            int iOptInt = jSONObject.optInt("slotIndex", -1);
            if (iOptInt >= 0) {
                ShoppingAppWidgetKeva shoppingAppWidgetKeva = ShoppingAppWidgetKeva.LIZ;
                ShoppingAppWidgetKeva shoppingAppWidgetKeva2 = ShoppingAppWidgetKeva.LIZ;
                shoppingAppWidgetKeva2.getClass();
                String[] stringArray = ShoppingAppWidgetKeva.LIZJ().getStringArray("last_slots_click_time", new String[]{"0", "0", "0", "0"});
                Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                p = stringArray;
                if (iOptInt < stringArray.length) {
                    stringArray[iOptInt] = String.valueOf(System.currentTimeMillis());
                    String[] lastSlotsClickTime = p;
                    Intrinsics.checkNotNullParameter(lastSlotsClickTime, "lastSlotsClickTime");
                    shoppingAppWidgetKeva2.getClass();
                    ShoppingAppWidgetKeva.LIZJ().storeStringArray("last_slots_click_time", lastSlotsClickTime);
                }
            }
            String string3 = bundle.getString("origin_schema");
            if (string3 != null && (uri = Uri.parse(string3)) != null && (queryParameter = uri.getQueryParameter("widget_id")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) != null) {
                int iIntValue = intOrNull.intValue();
                C1112890exQ.LIZ(iIntValue).LIZIZ(string);
                String queryParameter2 = uri.getQueryParameter("widget_click_area");
                if (queryParameter2 != null) {
                    str = queryParameter2;
                }
                String string4 = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                C1112990exa.LIZIZ(iIntValue, string4, str);
            }
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            AppWidgetKey appWidgetKey = this.g;
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("isFromLoginSucessPage", true);
            C464620I3t.LIZJ(applicationContext, bundle2, appWidgetKey);
        }
    }

    @Override // com.ss.android.ugc.aweme.marketing.impl.appwidget.action.BaseShoppingWidgetAction
    public final void LJJJIL(final Context context, Bundle bundle, final int[] widgetIds) throws JSONException, IOException {
        final boolean z;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
        if (bundle != null) {
            z = bundle.getBoolean("isFromLoginSucessPage");
        } else {
            z = false;
        }
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                LJJJJI(context, widgetIds, true, 4);
                return;
            }
            if (!AccountProxyService.userService().isLogin()) {
                LJJJJIZL(context);
                return;
            }
            ShopWidgetInfoApi shopWidgetInfoApi = (ShopWidgetInfoApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://growth.ecombdapi.com").build().create(ShopWidgetInfoApi.class);
            String strLJ = ShoppingAppWidgetKeva.LJ();
            ShoppingAppWidgetKeva shoppingAppWidgetKeva = ShoppingAppWidgetKeva.LIZ;
            shoppingAppWidgetKeva.getClass();
            long j = ShoppingAppWidgetKeva.LIZJ().getLong("last_enter_install_time", 0L);
            String strLIZLLL = ShoppingAppWidgetKeva.LIZLLL();
            shoppingAppWidgetKeva.getClass();
            String[] stringArray = ShoppingAppWidgetKeva.LIZJ().getStringArray("last_slots_click_time", new String[]{"0", "0", "0", "0"});
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            p = stringArray;
            String strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(stringArray, Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = "0,0,0,0";
            }
            C1112900exR c1112900exR = new C1112900exR();
            if (ABManager.getInstance().getIntValue(true, "ec_2x2_widget_card_order", 31744, 0) == 1) {
                str = "6183fc705cc8428ca4180e6c4e474a95";
            } else if (o.LJJIZ()) {
                str = "d7bd852450f84f4bb7e3c8ef302e23c7";
            } else {
                str = "ad7414fe1dfc40408b761ef05e2da353";
            }
            c1112900exR.LJII(str);
            c1112900exR.LJI(strLIZLLL);
            c1112900exR.LIZJ(Long.valueOf(j));
            c1112900exR.LIZIZ(strLJ);
            c1112900exR.LJ(strJoinToString$default);
            shopWidgetInfoApi.getEcomMobileWidgetResponseV2POST(c1112900exR).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C969700bET>() { // from class: X.0exk
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) throws JSONException {
                    Intrinsics.checkNotNullParameter(e, "e");
                    C1113000exb.o.LJJJJI(context, widgetIds, z, 3);
                }

                /* JADX WARN: Removed duplicated region for block: B:207:0x0548  */
                /* JADX WARN: Removed duplicated region for block: B:210:0x0558  */
                /* JADX WARN: Removed duplicated region for block: B:213:0x057d  */
                /* JADX WARN: Removed duplicated region for block: B:227:0x05ce  */
                /* JADX WARN: Removed duplicated region for block: B:230:0x05f4  */
                /* JADX WARN: Removed duplicated region for block: B:243:0x0640  */
                /* JADX WARN: Removed duplicated region for block: B:246:0x0678  */
                /* JADX WARN: Removed duplicated region for block: B:247:0x067e  */
                /* JADX WARN: Removed duplicated region for block: B:248:0x0682  */
                /* JADX WARN: Removed duplicated region for block: B:249:0x06a1  */
                /* JADX WARN: Removed duplicated region for block: B:281:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:93:0x02dc  */
                @Override // io.reactivex.Observer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onNext(X.C969700bET r28) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 1841
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1113090exk.onNext(java.lang.Object):void");
                }
            });
            return;
        }
        LJJJJIZL(context);
    }

    public final void LJJJJI(Context context, int[] iArr, boolean z, int i) throws JSONException {
        RemoteViews remoteViews;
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
                    C1113000exb c1113000exb = o;
                    c1113000exb.getClass();
                    if (BaseShoppingWidgetAction.LJJJ()) {
                        remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0042);
                    } else {
                        remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0045);
                    }
                    c1113000exb.LJJJJLI(remoteViews, null);
                    AppWidgetManager.getInstance(context);
                    remoteViews.setViewVisibility(R.id.du, 8);
                    remoteViews.setViewVisibility(R.id.ea, 8);
                    remoteViews.setViewVisibility(R.id.ew, 8);
                    remoteViews.setViewVisibility(R.id.e0, 8);
                    remoteViews.setViewVisibility(R.id.el, 8);
                    remoteViews.setViewVisibility(R.id.ei, 8);
                    if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                        remoteViews.setViewVisibility(R.id.dt, 8);
                        remoteViews.setViewVisibility(R.id.cn, 8);
                        remoteViews.setViewVisibility(R.id.cm, 8);
                    } else {
                        remoteViews.setViewVisibility(R.id.dt, i2);
                        remoteViews.setViewVisibility(R.id.cn, i2);
                        remoteViews.setViewVisibility(R.id.cm, i2);
                        remoteViews.setTextViewText(R.id.cl, context.getString(R.string.__res_0x7f11b8c4));
                        remoteViews.setTextViewText(R.id.co, context.getString(R.string.__res_0x7f1151f7));
                    }
                    if (BaseShoppingWidgetAction.LJJJ()) {
                        remoteViews.setViewVisibility(R.id.dr, i2);
                        remoteViews.setViewVisibility(R.id.dq, 8);
                        remoteViews.setViewVisibility(R.id.bz, i2);
                        remoteViews.setImageViewResource(R.id.dr, R.drawable.__res_0x7f080188);
                        remoteViews.setImageViewResource(R.id.bz, R.drawable.__res_0x7f080187);
                    } else {
                        remoteViews.setImageViewResource(R.id.dr, R.drawable.__res_0x7f0800ca);
                    }
                    c1113000exb.LJJJJJ(context, remoteViews, R.id.ds, c1113000exb.LJJJJ("ug_ecom_widget.top_unknow", c1113000exb.LJJIJL()), "top_unknow", i, -1, null);
                    c1113000exb.LJJJJJ(context, remoteViews, R.id.eg, c1113000exb.LJJJJ("ug_ecom_widget.order_logistics_info_tab", c1113000exb.LJJIJL()), "order_logistics_info_tab", i, -1, null);
                    c1113000exb.LJJJJJ(context, remoteViews, R.id.ct, c1113000exb.LJJJJ("ug_ecom_widget.ecom_selected_live_tab", c1113000exb.LJJIJL()), "ecom_selected_live_tab", i, -1, null);
                    c1113000exb.LJJJJJ(context, remoteViews, R.id.hv, c1113000exb.LJJJJ("ug_ecom_widget.explosive_subsidy_tab", c1113000exb.LJJIJL()), "xtab_homepage_tab", i, -1, null);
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

    /* JADX WARN: Removed duplicated region for block: B:29:0x010d A[PHI: r0
      0x010d: PHI (r0v36 java.lang.String) = (r0v32 java.lang.String), (r0v37 java.lang.String) binds: [B:27:0x0109, B:15:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJ(android.content.Context r12, android.widget.RemoteViews r13, int r14, android.net.Uri r15, java.lang.String r16, int r17, int r18, java.lang.String r19) throws org.json.JSONException {
        /*
            r11 = this;
            com.example.ug.explore.api.widget.utils.AppWidgetUtils r0 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZ
            r0.getClass()
            com.example.ug.explore.api.widget.utils.InstallStatusUtil r1 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZIZ()
            r4 = r11
            com.example.ug.explore.api.widget.AppWidgetKey r0 = r4.g
            r1.getClass()
            int[] r0 = com.example.ug.explore.api.widget.utils.InstallStatusUtil.LJ(r12, r0)
            int r5 = kotlin.collections.ArraysKt.first(r0)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 != 0) goto L46
            java.lang.String r2 = "enter_from"
            if (r15 == 0) goto L110
            java.lang.String r0 = r15.getQueryParameter(r2)
            if (r0 == 0) goto L110
            int r0 = r0.length()
            if (r0 == 0) goto L110
            r0 = 0
        L32:
            java.lang.String r1 = ""
            if (r0 != 0) goto Lee
            if (r15 == 0) goto L3e
            java.lang.String r0 = r15.getQueryParameter(r2)
            if (r0 != 0) goto L10d
        L3e:
            java.lang.String r0 = r4.LJJIJLIJ()
            android.net.Uri r15 = r4.LJJJJ(r1, r0)
        L46:
            android.content.Intent r6 = new android.content.Intent
            r6.<init>()
            java.lang.String r0 = r12.getPackageName()
            r6.setPackage(r0)
            android.content.ComponentName r2 = new android.content.ComponentName
            java.lang.String r1 = r12.getPackageName()
            com.ss.android.ugc.aweme.deeplink.IDeepLinkService r0 = com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl.LIZ()
            java.lang.Class r0 = r0.DeepLinkHandlerActivity_class()
            java.lang.String r0 = r0.getName()
            r2.<init>(r1, r0)
            r6.setComponent(r2)
            android.net.Uri$Builder r2 = r15.buildUpon()
            java.lang.String r1 = "is_from_widget"
            java.lang.String r0 = "true"
            r2.appendQueryParameter(r1, r0)
            com.example.ug.explore.api.widget.AppWidgetKey r0 = com.example.ug.explore.api.widget.AppWidgetKey.SHOPPING_APP_WIDGET
            java.lang.String r1 = r0.getValue()
            java.lang.String r0 = "widget_type"
            r2.appendQueryParameter(r0, r1)
            java.lang.String r0 = "widget_click_area"
            r8 = r16
            r2.appendQueryParameter(r0, r8)
            android.net.Uri r0 = r2.build()
            r6.setData(r0)
            java.util.Map<java.lang.String, org.json.JSONObject> r3 = X.C1113000exb.q
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r0 = "clickTarget"
            r2.putOpt(r0, r8)
            java.lang.String r1 = "widgetTabType"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r17)
            r2.putOpt(r1, r0)
            java.lang.String r1 = "slotIndex"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r18)
            r2.putOpt(r1, r0)
            r1 = r19
            if (r1 == 0) goto Lb5
            java.lang.String r0 = "uniqueId"
            r2.putOpt(r0, r1)
        Lb5:
            r3.put(r8, r2)
            java.lang.String r2 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r3)
            java.lang.String r0 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva r0 = com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva.LIZ
            com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva r0 = com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva.LIZ
            r0.getClass()
            com.bytedance.keva.Keva r1 = com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva.LIZJ()
            java.lang.String r0 = "shopping_widget_click_params"
            r1.storeString(r0, r2)
            com.example.ug.explore.api.widget.AppWidgetKey r7 = r4.g
            kotlin.jvm.functions.Function0<java.lang.String> r0 = r4.k
            java.lang.Object r10 = r0.invoke()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r9 = "widget"
            r4.LJIILIIL(r5, r6, r7, r8, r9, r10)
            int r1 = r13.hashCode()
            r0 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(r12, r1, r6, r0)
            r13.setOnClickPendingIntent(r14, r0)
            return
        Lee:
            if (r15 == 0) goto Lf8
            java.lang.String r0 = "url"
            java.lang.String r0 = r15.getQueryParameter(r0)
            if (r0 != 0) goto Lf9
        Lf8:
            r0 = r1
        Lf9:
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.net.Uri$Builder r0 = r0.buildUpon()
            android.net.Uri r0 = r0.build()
            java.lang.String r0 = r0.getQueryParameter(r2)
            if (r0 != 0) goto L10d
            goto L3e
        L10d:
            r1 = r0
            goto L3e
        L110:
            r0 = 1
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1113000exb.LJJJJJ(android.content.Context, android.widget.RemoteViews, int, android.net.Uri, java.lang.String, int, int, java.lang.String):void");
    }
}
