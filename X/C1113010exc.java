package X;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.marketing.impl.WidgetDataStore;
import com.ss.android.ugc.aweme.marketing.impl.appwidget.ECWidgetService;
import com.ss.android.ugc.aweme.marketing.impl.appwidget.action.BaseShoppingWidgetAction;
import com.ss.android.ugc.aweme.marketing.impl.appwidget.provider.ShoppingAppWidgetProvider;
import com.ss.android.ugc.aweme.marketing.impl.extension.Extensions;
import com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva;
import com.ss.android.ugc.aweme.marketing.impl.model.ShopWidgetInfoApi;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;

/* renamed from: X.0exc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113010exc extends BaseShoppingWidgetAction {
    public static final C1113010exc o = new C1113010exc();
    public static Disposable p;

    public static void LJJJJLI(RemoteViews remoteViews, C1113160exr c1113160exr) {
        boolean z;
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(remoteViews, "remoteViews");
        if (c1113160exr != null && (numLIZJ = c1113160exr.LIZJ()) != null && numLIZJ.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z && c1113160exr.LIZIZ() != null) {
            remoteViews.setImageViewResource(R.id.qit, R.drawable.__res_0x7f0874aa);
            remoteViews.setInt(R.id.qit, "setBackgroundResource", R.drawable.__res_0x7f081b35);
        } else {
            remoteViews.setImageViewResource(R.id.qit, R.drawable.__res_0x7f081b36);
            remoteViews.setInt(R.id.qit, "setBackgroundResource", R.drawable.__res_0x7f081b34);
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

    public final void LJJJJIZL(Context context, int[] iArr) {
        for (int i : iArr) {
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d23bc);
            AppWidgetManager.getInstance(context);
            C1113010exc c1113010exc = o;
            c1113010exc.LJJJJJ(context, remoteViews, R.id.du, c1113010exc.LJJJJ("ug_ecom_widget.login_button", c1113010exc.LJJIJLIJ()), "login_button", -1, false, i);
            C464620I3t.LJ(i, remoteViews, null);
        }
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

    public final void LJJJJL(RemoteViews remoteViews, C1113220exx c1113220exx) {
        int i;
        int iIntValue;
        boolean z;
        C1113160exr c1113160exr;
        Integer numLIZJ;
        if (LJJIZ()) {
            i = R.drawable.__res_0x7f0844e3;
        } else {
            i = R.drawable.__res_0x7f0800ea;
        }
        if (c1113220exx != null && (c1113160exr = c1113220exx.LIZLLL) != null && (numLIZJ = c1113160exr.LIZJ()) != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue == 5) {
            if (LJJIZ()) {
                i = R.drawable.__res_0x7f085cf7;
            } else {
                i = R.drawable.__res_0x7f085cf6;
            }
        }
        remoteViews.setImageViewResource(R.id.dq, i);
        if (C1112980exZ.LIZ() != 2 && C1112980exZ.LIZ() != 4) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            remoteViews.setViewVisibility(R.id.dq, 8);
        } else if (C1112980exZ.LIZ() != 3 && C1112980exZ.LIZ() != 5) {
            remoteViews.setViewVisibility(R.id.dq, 0);
        } else {
            remoteViews.setViewVisibility(R.id.dq, 8);
        }
    }

    @Override // com.ss.android.ugc.aweme.marketing.impl.appwidget.action.BaseShoppingWidgetAction
    public final void LJJJIL(final Context context, final Bundle bundle, final int[] widgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
        ExecutorService executorService = C1113120exn.LIZ;
        C1113120exn.LIZ.execute(new Runnable() { // from class: X.0exY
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
                        C1113010exc.o.LJJJJI(context, widgetIds, true, 4);
                        return;
                    }
                    if (!AccountProxyService.userService().isLogin()) {
                        C1113010exc.o.LJJJJIZL(context, widgetIds);
                        return;
                    }
                    C1113010exc c1113010exc = C1113010exc.o;
                    final Context context2 = context;
                    final int[] iArr = widgetIds;
                    c1113010exc.getClass();
                    Disposable disposable = C1113010exc.p;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    ShopWidgetInfoApi shopWidgetInfoApi = (ShopWidgetInfoApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://growth.ecombdapi.com").build().create(ShopWidgetInfoApi.class);
                    String strLJ = ShoppingAppWidgetKeva.LJ();
                    ShoppingAppWidgetKeva.LIZ.getClass();
                    long j = ShoppingAppWidgetKeva.LIZJ().getLong("last_enter_install_time", 0L);
                    String strLIZLLL = ShoppingAppWidgetKeva.LIZLLL();
                    C1112900exR c1112900exR = new C1112900exR();
                    if (C1112980exZ.LIZ() != 0) {
                        str = "interest_card";
                    } else if (c1113010exc.LJJIZ()) {
                        str = "d7bd852450f84f4bb7e3c8ef302e23c7";
                    } else {
                        str = "ad7414fe1dfc40408b761ef05e2da353";
                    }
                    c1112900exR.LJII(str);
                    c1112900exR.LJI(strLIZLLL);
                    c1112900exR.LIZJ(Long.valueOf(j));
                    c1112900exR.LIZIZ(strLJ);
                    shopWidgetInfoApi.getEcomMobileWidgetResponseV2POST(c1112900exR).subscribeOn(Schedulers.trampoline()).observeOn(Schedulers.trampoline()).subscribe(new Observer<C969700bET>() { // from class: X.0exj
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                            C1113010exc.p = d;
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            C1113010exc.o.LJJJJI(context2, iArr, z, 3);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.reactivex.Observer
                        public final void onNext(C969700bET c969700bET) throws InterruptedException {
                            ArrayList arrayList;
                            ArrayList arrayList2;
                            ArrayList arrayList3;
                            int i;
                            int i2;
                            boolean z2;
                            int iIntValue;
                            Integer numLIZJ;
                            Integer numLIZJ2;
                            Integer numLIZJ3;
                            CharSequence charSequenceValueOf;
                            Integer numLIZJ4;
                            C969700bET response = c969700bET;
                            Intrinsics.checkNotNullParameter(response, "response");
                            Long lLIZ = response.LIZ();
                            if (lLIZ != null && lLIZ.longValue() == 0) {
                                List<C1113050exg> listLIZJ = response.LIZJ();
                                int i3 = 0;
                                int i4 = 1;
                                if (listLIZJ != null && !listLIZJ.isEmpty()) {
                                    C1113220exx responseVO = C1113040exf.LIZ(response);
                                    Lazy lazy = WidgetDataStore.LIZ;
                                    Intrinsics.checkNotNullParameter(responseVO, "responseVO");
                                    List<C1113160exr> list = responseVO.LIZJ;
                                    if (list != null) {
                                        arrayList = new ArrayList();
                                        for (Object obj : list) {
                                            Integer numLIZJ5 = ((C1113160exr) obj).LIZJ();
                                            if (numLIZJ5 != null && numLIZJ5.intValue() == 1) {
                                                arrayList.add(obj);
                                            }
                                        }
                                    } else {
                                        arrayList = null;
                                    }
                                    WidgetDataStore.LIZJ("order_cards", arrayList);
                                    List<C1113160exr> list2 = responseVO.LIZJ;
                                    if (list2 != null) {
                                        arrayList2 = new ArrayList();
                                        for (Object obj2 : list2) {
                                            Integer numLIZJ6 = ((C1113160exr) obj2).LIZJ();
                                            if (numLIZJ6 != null && numLIZJ6.intValue() == 2) {
                                                arrayList2.add(obj2);
                                            }
                                        }
                                    } else {
                                        arrayList2 = null;
                                    }
                                    WidgetDataStore.LIZJ("live_cards", arrayList2);
                                    List<C1113160exr> list3 = responseVO.LIZJ;
                                    if (list3 != null) {
                                        arrayList3 = new ArrayList();
                                        for (Object obj3 : list3) {
                                            Integer numLIZJ7 = ((C1113160exr) obj3).LIZJ();
                                            if (numLIZJ7 != null && numLIZJ7.intValue() == 3) {
                                                arrayList3.add(obj3);
                                            }
                                        }
                                    } else {
                                        arrayList3 = null;
                                    }
                                    WidgetDataStore.LIZJ("product_cards", arrayList3);
                                    WidgetDataStore.LIZIZ.clear();
                                    ExecutorService executorService2 = C1113120exn.LIZ;
                                    C1113120exn.LJII((C1113160exr) CollectionsKt___CollectionsKt.firstOrNull(WidgetDataStore.LIZ()));
                                    C1113010exc c1113010exc2 = C1113010exc.o;
                                    Context context3 = context2;
                                    int[] iArr2 = iArr;
                                    c1113010exc2.getClass();
                                    Intrinsics.checkNotNullParameter(context3, "context");
                                    if (iArr2 != null) {
                                        int length = iArr2.length;
                                        int i5 = 0;
                                        while (i5 < length) {
                                            int i6 = iArr2[i5];
                                            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context3);
                                            RemoteViews remoteViews = new RemoteViews(context3.getPackageName(), R.layout.__res_0x7f0d23bb);
                                            remoteViews.setViewVisibility(R.id.hao, 8);
                                            String packageName = context3.getPackageName();
                                            if (C1112980exZ.LIZ() != 4 && C1112980exZ.LIZ() != 5 && C1112980exZ.LIZ() != i4) {
                                                i = R.layout.__res_0x7f0d0ee6;
                                            } else {
                                                i = R.layout.__res_0x7f0d0ee7;
                                            }
                                            RemoteViews remoteViews2 = new RemoteViews(packageName, i);
                                            remoteViews.removeAllViews(R.id.haq);
                                            remoteViews.addView(R.id.haq, remoteViews2);
                                            Intent intent = new Intent(context3, (Class<?>) ECWidgetService.class);
                                            intent.putExtra("appWidgetId", i6);
                                            intent.setData(Uri.parse(intent.toUri(i4)));
                                            remoteViews.setRemoteAdapter(R.id.hap, intent);
                                            remoteViews.setEmptyView(R.id.hap, R.id.f83);
                                            C1113010exc c1113010exc3 = C1113010exc.o;
                                            Context context4 = context3;
                                            c1113010exc3.LJJJJJ(context4, remoteViews, R.id.hap, c1113010exc3.LJJJJ("ug_ecom_widget.flipper_default", c1113010exc3.LJJIJL()), "flipper", -1, i3, i6);
                                            ShoppingAppWidgetKeva shoppingAppWidgetKeva = ShoppingAppWidgetKeva.LIZ;
                                            Integer numValueOf = Integer.valueOf(i3);
                                            shoppingAppWidgetKeva.getClass();
                                            if (numValueOf != null) {
                                                numValueOf.intValue();
                                                shoppingAppWidgetKeva.getClass();
                                                ShoppingAppWidgetKeva.LIZJ().storeInt("card_position", numValueOf.intValue());
                                            }
                                            appWidgetManager.notifyAppWidgetViewDataChanged(i6, R.id.hap);
                                            Intent intent2 = new Intent(context4, (Class<?>) ShoppingAppWidgetProvider.class);
                                            intent2.setAction("com.ss.android.ugc.aweme.marketing.impl.appwidget.action.NEXT");
                                            intent2.putExtra("appWidgetId", i6);
                                            PendingIntent broadcast = PendingIntent.getBroadcast(context4, i3, intent2, 201326592);
                                            Intent intent3 = new Intent(context4, (Class<?>) ShoppingAppWidgetProvider.class);
                                            intent3.setAction("com.ss.android.ugc.aweme.marketing.impl.appwidget.action.PRE");
                                            intent3.putExtra("appWidgetId", i6);
                                            remoteViews.setOnClickPendingIntent(R.id.har, PendingIntent.getBroadcast(context4, i3, intent3, 201326592));
                                            remoteViews.setOnClickPendingIntent(R.id.hat, broadcast);
                                            remoteViews.setOnClickPendingIntent(R.id.qit, broadcast);
                                            c1113010exc3.LJJJJL(remoteViews, responseVO);
                                            C1113070exi c1113070exi = C1113070exi.LIZ;
                                            String strLJ2 = C1113070exi.LJ(c1113070exi, responseVO, i3);
                                            C1114360ezn c1114360ezn = C1114360ezn.LIZ;
                                            int[] iArr3 = new int[1];
                                            iArr3[i3] = i6;
                                            c1114360ezn.getClass();
                                            C1114360ezn.LIZLLL(context4, iArr3, strLJ2, R.id.ed, R.drawable.__res_0x7f08010f, remoteViews);
                                            String strLJ3 = C1113070exi.LJ(c1113070exi, responseVO, 1);
                                            int[] iArr4 = new int[1];
                                            iArr4[i3] = i6;
                                            C1114360ezn.LIZLLL(context4, iArr4, strLJ3, R.id.cq, R.drawable.__res_0x7f0800d0, remoteViews);
                                            String strLJ4 = C1113070exi.LJ(c1113070exi, responseVO, 2);
                                            int[] iArr5 = new int[1];
                                            iArr5[i3] = i6;
                                            C1114360ezn.LIZLLL(context4, iArr5, strLJ4, R.id.hr, R.drawable.__res_0x7f080156, remoteViews);
                                            String string = context4.getString(R.string.__res_0x7f110070);
                                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                            remoteViews.setTextViewText(R.id.en, C1113070exi.LIZLLL(responseVO, i3, string));
                                            Uri uriBuild = Uri.parse(C1113070exi.LIZJ(responseVO, i3)).buildUpon().build();
                                            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                                            String strLJI = C1113070exi.LJI(responseVO, i3);
                                            C1113160exr c1113160exr = responseVO.LIZLLL;
                                            if (c1113160exr != null && (numLIZJ4 = c1113160exr.LIZJ()) != null) {
                                                numLIZJ4.intValue();
                                            }
                                            c1113010exc3.LJJJJJ(context4, remoteViews, R.id.eg, uriBuild, strLJI, 1, i3, i6);
                                            int iLJII = C1113070exi.LJII(responseVO);
                                            if (iLJII > 0 && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                                                if (iLJII < 100) {
                                                    charSequenceValueOf = String.valueOf(iLJII);
                                                } else {
                                                    charSequenceValueOf = "99+";
                                                }
                                                remoteViews.setViewVisibility(R.id.ei, i3);
                                                remoteViews.setTextViewText(R.id.ei, charSequenceValueOf);
                                                i2 = 8;
                                            } else {
                                                i2 = 8;
                                                remoteViews.setViewVisibility(R.id.ei, 8);
                                            }
                                            if (C1112980exZ.LIZ() != 2 && C1112980exZ.LIZ() != 4) {
                                                z2 = false;
                                            } else {
                                                z2 = true;
                                            }
                                            if (z2) {
                                                remoteViews.setViewVisibility(R.id.qit, i3);
                                                remoteViews.setViewVisibility(R.id.has, i2);
                                                remoteViews.setViewVisibility(R.id.hau, i2);
                                            } else if (C1112980exZ.LIZ() != 3 && C1112980exZ.LIZ() != 5) {
                                                remoteViews.setViewVisibility(R.id.qit, i2);
                                                remoteViews.setViewVisibility(R.id.has, i2);
                                                remoteViews.setViewVisibility(R.id.hau, i2);
                                            } else {
                                                remoteViews.setViewVisibility(R.id.qit, i2);
                                                remoteViews.setViewVisibility(R.id.has, i3);
                                                remoteViews.setViewVisibility(R.id.hau, i3);
                                            }
                                            String string2 = context4.getString(R.string.__res_0x7f11006f);
                                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                            remoteViews.setTextViewText(R.id.cx, C1113070exi.LIZLLL(responseVO, 1, string2));
                                            Uri uriBuild2 = Uri.parse(C1113070exi.LIZJ(responseVO, 1)).buildUpon().build();
                                            Intrinsics.checkNotNullExpressionValue(uriBuild2, "build(...)");
                                            String strLJI2 = C1113070exi.LJI(responseVO, 1);
                                            C1113160exr c1113160exr2 = responseVO.LIZLLL;
                                            if (c1113160exr2 != null && (numLIZJ3 = c1113160exr2.LIZJ()) != null) {
                                                numLIZJ3.intValue();
                                            }
                                            c1113010exc3.LJJJJJ(context4, remoteViews, R.id.ct, uriBuild2, strLJI2, 2, false, i6);
                                            String string3 = context4.getString(R.string.__res_0x7f110071);
                                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                            remoteViews.setTextViewText(R.id.hz, C1113070exi.LIZLLL(responseVO, 2, string3));
                                            Uri uriBuild3 = Uri.parse(C1113070exi.LIZJ(responseVO, 2)).buildUpon().build();
                                            Intrinsics.checkNotNullExpressionValue(uriBuild3, "build(...)");
                                            String strLJI3 = C1113070exi.LJI(responseVO, 2);
                                            C1113160exr c1113160exr3 = responseVO.LIZLLL;
                                            if (c1113160exr3 != null && (numLIZJ2 = c1113160exr3.LIZJ()) != null) {
                                                numLIZJ2.intValue();
                                            }
                                            c1113010exc3.LJJJJJ(context4, remoteViews, R.id.hv, uriBuild3, strLJI3, 3, false, i6);
                                            String str2 = responseVO.LIZ;
                                            if (str2 == null) {
                                                str2 = "";
                                            }
                                            ShoppingAppWidgetKeva.LJI(str2);
                                            C1112880exP c1112880exPLIZ = C1112890exQ.LIZ(i6);
                                            C1113160exr c1113160exr4 = responseVO.LIZLLL;
                                            if (c1113160exr4 != null && (numLIZJ = c1113160exr4.LIZJ()) != null) {
                                                iIntValue = numLIZJ.intValue();
                                            } else {
                                                iIntValue = 0;
                                            }
                                            c1112880exPLIZ.LJ(iIntValue);
                                            C1113010exc.LJJJJLI(remoteViews, (C1113160exr) CollectionsKt___CollectionsKt.firstOrNull(WidgetDataStore.LIZ()));
                                            try {
                                                ExecutorService executorService3 = C1113120exn.LIZ;
                                                try {
                                                    if (C1113120exn.LJ(2, i6)) {
                                                        appWidgetManager.updateAppWidget(new ComponentName(context4, (Class<?>) ShoppingAppWidgetProvider.class), remoteViews);
                                                    } else {
                                                        try {
                                                            C464620I3t.LJ(i6, remoteViews, null);
                                                        } catch (Exception e) {
                                                            e = e;
                                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mar.im.app3.act1.sho82", "refdfser1su", "java/lang/Exception", ProfileManager.VERSION);
                                                            ShoppingAppWidgetKeva.LIZ.getClass();
                                                            ShoppingAppWidgetKeva.LIZJ().storeBoolean(i6 + "isFirstUpdate", false);
                                                            i5++;
                                                            i3 = 0;
                                                            context3 = context4;
                                                            i4 = 1;
                                                        }
                                                    }
                                                } catch (Exception e2) {
                                                    e = e2;
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                            }
                                            ShoppingAppWidgetKeva.LIZ.getClass();
                                            ShoppingAppWidgetKeva.LIZJ().storeBoolean(i6 + "isFirstUpdate", false);
                                            i5++;
                                            i3 = 0;
                                            context3 = context4;
                                            i4 = 1;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            C1113010exc.o.LJJJJI(context2, iArr, z, 3);
                        }
                    });
                    return;
                }
                C1113010exc.o.LJJJJIZL(context, widgetIds);
            }
        });
    }

    public final void LJJJJI(Context context, int[] iArr, boolean z, int i) {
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
                    RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d23bb);
                    RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0ee8);
                    remoteViews.setViewVisibility(R.id.hao, i2);
                    remoteViews.addView(R.id.hao, remoteViews2);
                    C1113010exc c1113010exc = o;
                    c1113010exc.LJJJJL(remoteViews, null);
                    AppWidgetManager.getInstance(context);
                    if (!ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                        remoteViews2.setTextViewText(R.id.cl, context.getString(R.string.__res_0x7f11b8c4));
                        remoteViews2.setTextViewText(R.id.co, context.getString(R.string.__res_0x7f1151f7));
                    }
                    remoteViews2.setImageViewResource(R.id.dr, R.drawable.__res_0x7f0800ca);
                    c1113010exc.LJJJJJ(context, remoteViews, R.id.ds, c1113010exc.LJJJJ("ug_ecom_widget.top_unknow", c1113010exc.LJJIJL()), "top_unknow", -1, false, i4);
                    c1113010exc.LJJJJJ(context, remoteViews, R.id.eg, c1113010exc.LJJJJ("ug_ecom_widget.order_logistics_info_tab", c1113010exc.LJJIJL()), "order_logistics_info_tab", -1, false, i4);
                    c1113010exc.LJJJJJ(context, remoteViews, R.id.ct, c1113010exc.LJJJJ("ug_ecom_widget.ecom_selected_live_tab", c1113010exc.LJJIJL()), "ecom_selected_live_tab", -1, false, i4);
                    c1113010exc.LJJJJJ(context, remoteViews, R.id.hv, c1113010exc.LJJJJ("ug_ecom_widget.explosive_subsidy_tab", c1113010exc.LJJIJL()), "xtab_homepage_tab", -1, false, i4);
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

    /* JADX WARN: Removed duplicated region for block: B:24:0x00d2 A[PHI: r0
      0x00d2: PHI (r0v36 java.lang.String) = (r0v34 java.lang.String), (r0v38 java.lang.String) binds: [B:22:0x00ce, B:12:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJ(android.content.Context r12, android.widget.RemoteViews r13, int r14, android.net.Uri r15, java.lang.String r16, int r17, boolean r18, int r19) {
        /*
            r11 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "remoteViews"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r0 = "clickTarget"
            r8 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            r1 = 0
            r4 = r11
            if (r0 != 0) goto L43
            java.lang.String r3 = "enter_from"
            java.lang.String r0 = r15.getQueryParameter(r3)
            if (r0 == 0) goto Ld5
            int r0 = r0.length()
            if (r0 == 0) goto Ld5
            r0 = 0
        L31:
            java.lang.String r2 = ""
            if (r0 != 0) goto Lb5
            java.lang.String r0 = r15.getQueryParameter(r3)
            if (r0 != 0) goto Ld2
        L3b:
            java.lang.String r0 = r4.LJJIJLIJ()
            android.net.Uri r15 = r4.LJJJJ(r2, r0)
        L43:
            android.content.Intent r6 = new android.content.Intent
            r6.<init>()
            java.lang.String r0 = r12.getPackageName()
            r6.setPackage(r0)
            android.content.ComponentName r3 = new android.content.ComponentName
            java.lang.String r2 = r12.getPackageName()
            com.ss.android.ugc.aweme.deeplink.IDeepLinkService r0 = com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl.LIZ()
            java.lang.Class r0 = r0.DeepLinkHandlerActivity_class()
            java.lang.String r0 = r0.getName()
            r3.<init>(r2, r0)
            r6.setComponent(r3)
            android.net.Uri$Builder r3 = r15.buildUpon()
            java.lang.String r2 = "is_from_widget"
            java.lang.String r0 = "true"
            r3.appendQueryParameter(r2, r0)
            com.example.ug.explore.api.widget.AppWidgetKey r0 = com.example.ug.explore.api.widget.AppWidgetKey.SHOPPING_APP_WIDGET
            java.lang.String r2 = r0.getValue()
            java.lang.String r0 = "widget_type"
            r3.appendQueryParameter(r0, r2)
            java.lang.String r0 = "widget_click_area"
            r3.appendQueryParameter(r0, r8)
            android.net.Uri r0 = r3.build()
            r6.setData(r0)
            com.example.ug.explore.api.widget.AppWidgetKey r7 = r4.g
            kotlin.jvm.functions.Function0<java.lang.String> r0 = r4.k
            java.lang.Object r10 = r0.invoke()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r9 = "widget"
            r5 = r19
            r4.LJIILIIL(r5, r6, r7, r8, r9, r10)
            r0 = 2131374941(0x7f0a335d, float:1.8370016E38)
            if (r14 != r0) goto Ld8
            android.content.Intent r2 = new android.content.Intent
            java.lang.Class<com.ss.android.ugc.aweme.marketing.impl.appwidget.provider.ShoppingAppWidgetProvider> r0 = com.ss.android.ugc.aweme.marketing.impl.appwidget.provider.ShoppingAppWidgetProvider.class
            r2.<init>(r12, r0)
            java.lang.String r0 = "com.ss.android.ugc.aweme.marketing.impl.appwidget.action.FLIPPER_CLICK"
            r2.setAction(r0)
            r0 = 167772160(0xa000000, float:6.162976E-33)
            android.app.PendingIntent r0 = android.app.PendingIntent.getBroadcast(r12, r1, r2, r0)
            r13.setPendingIntentTemplate(r14, r0)
            return
        Lb5:
            java.lang.String r0 = "url"
            java.lang.String r0 = r15.getQueryParameter(r0)
            if (r0 != 0) goto Lbe
            r0 = r2
        Lbe:
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.net.Uri$Builder r0 = r0.buildUpon()
            android.net.Uri r0 = r0.build()
            java.lang.String r0 = r0.getQueryParameter(r3)
            if (r0 != 0) goto Ld2
            goto L3b
        Ld2:
            r2 = r0
            goto L3b
        Ld5:
            r0 = 1
            goto L31
        Ld8:
            if (r18 == 0) goto Lf3
            android.content.Intent r2 = new android.content.Intent
            r2.<init>()
            java.lang.String r1 = "widget_item_schema"
            java.lang.String r0 = r6.getDataString()
            r2.putExtra(r1, r0)
            java.lang.String r0 = "card_position"
            r1 = r17
            r2.putExtra(r0, r1)
            r13.setOnClickFillInIntent(r14, r2)
            return
        Lf3:
            int r1 = r13.hashCode()
            r0 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(r12, r1, r6, r0)
            r13.setOnClickPendingIntent(r14, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1113010exc.LJJJJJ(android.content.Context, android.widget.RemoteViews, int, android.net.Uri, java.lang.String, int, boolean, int):void");
    }
}
