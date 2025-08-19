package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.baichuan.nb_trade.core.AlibcTradeInitCallback;
import com.baichuan.nb_trade.trade.AlibcMiniTrade;
import com.baichuan.nb_trade.trade.AlibcMiniTradeSDK;
import com.baichuan.nb_trade.trade.AlibcTradeCallback;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.SharedUtils;
import com.bytedance.android.ec.core.utils.UrlBuilder;
import com.bytedance.android.ec.host.api.router.IECHostRouterManager;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.OpenAppActivity;
import com.bytedance.android.shopping.api.AliTradeCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ki1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333980ki1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        String string = context.getString(R.string.__res_0x7f1187c0);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        UrlBuilder urlBuilder = new UrlBuilder(url);
        urlBuilder.addParam(MiPushMessage.KEY_TITLE, string);
        String strBuild = urlBuilder.build();
        Intrinsics.checkNotNullExpressionValue(strBuild, "build(...)");
        C332270Cta.LIZ.getClass();
        Activity activityLIZ = C332270Cta.LIZ(context);
        if (activityLIZ != null) {
            IECHostRouterManager.DefaultImpls.openWebUrl$default(ECRouterService.INSTANCE, strBuild, activityLIZ, null, false, false, 28, null);
        }
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [X.0ki2] */
    public static void LIZIZ(final Context context, final String url, final String str, final String str2, final String str3, final String str4, final String str5, final Function2 function2) {
        long jLongValue;
        OpenAppActivity.i = false;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3) || !TextUtils.isEmpty(str4) || !TextUtils.isEmpty(str5)) {
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            Intrinsics.checkNotNullParameter(context, "context");
            Bundle bundle = new Bundle();
            bundle.putString("group_id", str3);
            bundle.putString("commodity_id", str);
            bundle.putString("commodity_type", str2);
            bundle.putString("author_id", str4);
            bundle.putString("previous_page", str5);
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = -1;
            }
            bundle.putLong("start_time", jLongValue);
            bundle.putBoolean("post_event", true);
            OpenAppActivity.j = false;
            Intent intent = new Intent(context, (Class<?>) OpenAppActivity.class);
            intent.putExtras(bundle);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            booleanRef.element = true;
        }
        try {
            HashMap map = new HashMap();
            map.put("backUrl", "taobao://openapp.aweme.sdk.com");
            final ?? r5 = new AliTradeCallback() { // from class: X.0ki2
                @Override // com.bytedance.android.shopping.api.AliTradeCallback
                public final void onSuccess(String str6) {
                    if (booleanRef.element) {
                        OpenAppActivity.j = true;
                        C1334010ki4 c1334010ki4 = new C1334010ki4();
                        String str7 = str;
                        String str8 = str2;
                        String str9 = str3;
                        String str10 = str4;
                        String str11 = str5;
                        c1334010ki4.a = str7;
                        c1334010ki4.b = str8;
                        c1334010ki4.c = str9;
                        c1334010ki4.d = str10;
                        c1334010ki4.e = str11;
                        c1334010ki4.post(null, null);
                    }
                    Function2<Boolean, Boolean, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.TRUE, Boolean.FALSE);
                    }
                    MonitorUtils.monitorEvent("goods_alibc_open_error_rate", new JSONObject().put("status", 0), null, null);
                }

                @Override // com.bytedance.android.shopping.api.AliTradeCallback
                public final void onFailure(int i, String str6) throws JSONException {
                    C1333980ki1.LIZ(context, url);
                    Function2<Boolean, Boolean, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.FALSE, Boolean.TRUE);
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", 1);
                    jSONObject.put("error_domain", "");
                    jSONObject.put("error_code", i);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("error_desc", str6);
                    jSONObject2.put("url", url);
                    MonitorUtils.monitorEvent("goods_alibc_open_error_rate", jSONObject, null, jSONObject2);
                }
            };
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            AlibcMiniTrade.openUrl(url, map, new AlibcTradeCallback() { // from class: X.0ki5
                @Override // com.baichuan.nb_trade.trade.AlibcTradeCallback
                public final void onSuccess(String str6) {
                    r5.onSuccess(str6);
                }

                @Override // com.baichuan.nb_trade.trade.AlibcTradeCallback
                public final void onFailure(int i, String str6) {
                    r5.onFailure(i, str6);
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ut.tao", "juttaobao", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ(context, url);
            MonitorUtils.monitorEvent("goods_alibc_open_error_rate", new JSONObject().put("status", 1), null, null);
            ECExceptionMonitor.ensureNotReachHere(th, "Jump to Taobao failed");
        }
    }

    public static void LIZJ(final Context fromAct, final String url, final String str, final String str2, final String str3, final String str4, final String str5, final Function2 function2) {
        Intrinsics.checkNotNullParameter(fromAct, "fromAct");
        Intrinsics.checkNotNullParameter(url, "url");
        if (ToolUtils.isInstalledApp(fromAct, "com.taobao.taobao")) {
            SharedUtils.Companion companion = SharedUtils.Companion;
            if (companion.getFirstInitSDK()) {
                companion.setFirstInitSDK(false);
                try {
                    final InterfaceC1334030ki6 interfaceC1334030ki6 = new InterfaceC1334030ki6() { // from class: X.0ki3
                        @Override // X.InterfaceC1334030ki6
                        public final void onSuccess() {
                            SharedUtils.Companion.setBaichuanSDKInit(true);
                            MonitorUtils.monitorEvent("goods_alibc_init_error_rate", new JSONObject().put("status", 0), null, null);
                            C1333980ki1.LIZIZ(fromAct, url, str, str2, str3, str4, str5, function2);
                        }

                        @Override // X.InterfaceC1334030ki6
                        public final void onFailure(int i, String str6) throws JSONException {
                            SharedUtils.Companion.setBaichuanSDKInit(false);
                            C1333980ki1.LIZ(fromAct, url);
                            Function2<Boolean, Boolean, Unit> function22 = function2;
                            if (function22 != null) {
                                function22.invoke(Boolean.FALSE, Boolean.TRUE);
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("status", 1);
                            jSONObject.put("error_domain", "");
                            jSONObject.put("error_code", i);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("error_desc", str6);
                            MonitorUtils.monitorEvent("goods_alibc_init_error_rate", jSONObject, null, jSONObject2);
                        }
                    };
                    Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                    AlibcMiniTradeSDK.asyncInit((Application) applicationContext, new AlibcTradeInitCallback() { // from class: com.bytedance.android.shopping.utils.AliHelper$asyncInit$1
                        @Override // com.baichuan.nb_trade.core.AlibcTradeInitCallback
                        public void onSuccess() {
                            interfaceC1334030ki6.onSuccess();
                        }

                        @Override // com.baichuan.nb_trade.core.AlibcTradeInitCallback
                        public void onFailure(int i, String str6) {
                            interfaceC1334030ki6.onFailure(i, str6);
                        }
                    });
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.ut.tao", "inbai1sdk", "java/lang/Throwable", ProfileManager.VERSION);
                    MonitorUtils.monitorEvent("goods_alibc_init_error_rate", new JSONObject().put("status", 1), null, null);
                    ECExceptionMonitor.ensureNotReachHere(th, "Baichuan SDK not init");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return;
                }
            }
            if (companion.getBaichuanSDKInit()) {
                LIZIZ(fromAct, url, str, str2, str3, str4, str5, function2);
                return;
            }
            LIZ(fromAct, url);
            if (function2 == null) {
                return;
            }
            function2.invoke(Boolean.FALSE, Boolean.TRUE);
            return;
        }
        LIZ(fromAct, url);
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, Boolean.TRUE);
        }
    }
}
