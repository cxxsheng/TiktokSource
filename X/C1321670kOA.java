package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.baichuan.nb_trade.trade.AlibcMiniTrade;
import com.baichuan.nb_trade.trade.AlibcTradeCallback;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.commerce.sdk.OpenAppActivity;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kOA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1321670kOA {
    public static final C1321670kOA LIZ = new C1321670kOA();

    public static void LIZ(Context context, String str) {
        Intent intent = new Intent();
        C1028160ckl c1028160ckl = C1028160ckl.LIZ;
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1187c0);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c1028160ckl.getClass();
        String strLIZIZ = C1028160ckl.LIZIZ(str, MiPushMessage.KEY_TITLE, string);
        if (ABManager.getInstance().getIntValue(true, "commerce_hybrid_use_bullet", 31744, 0) == 1) {
            BulletService.createIBulletServicebyMonsterPlugin(false).open(context, C1028160ckl.LIZ(strLIZIZ));
        } else {
            intent.setData(Uri.parse(C1028160ckl.LIZ(strLIZIZ)));
            AppBaseUtils.LIZJ(context, intent);
        }
    }

    public static void LIZIZ(final Context context, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final Function2 function2) {
        long jLongValue;
        HashMap map;
        OpenAppActivity.i = false;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3) || !TextUtils.isEmpty(str4) || !TextUtils.isEmpty(str5) || !TextUtils.isEmpty(str6)) {
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            Intrinsics.checkNotNullParameter(context, "context");
            Bundle bundle = new Bundle();
            bundle.putString("group_id", str4);
            bundle.putString("commodity_id", str2);
            bundle.putString("commodity_type", str3);
            bundle.putString("author_id", str5);
            bundle.putString("previous_page", str6);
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
            map = new HashMap();
            map.put("backUrl", "taobao://openapp.aweme.sdk.com");
        } catch (Throwable th) {
            th = th;
        }
        try {
            AlibcMiniTrade.openUrl(str, map, new AlibcTradeCallback() { // from class: X.0kOB
                @Override // com.baichuan.nb_trade.trade.AlibcTradeCallback
                public final void onSuccess(String result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (booleanRef.element) {
                        OpenAppActivity.j = true;
                        C1321690kOC c1321690kOC = new C1321690kOC();
                        String str7 = str2;
                        String str8 = str3;
                        String str9 = str4;
                        String str10 = str5;
                        String str11 = str6;
                        c1321690kOC.LJ = str7;
                        c1321690kOC.LJFF = str8;
                        c1321690kOC.LJI = str9;
                        c1321690kOC.LJII = str10;
                        c1321690kOC.LJIIIIZZ = str11;
                        c1321690kOC.LJI();
                    }
                    Function2<Boolean, Boolean, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.TRUE, Boolean.FALSE);
                    }
                    MonitorUtils.monitorEvent("goods_alibc_open_error_rate", new JSONObject().put("status", 0), null, null);
                }

                @Override // com.baichuan.nb_trade.trade.AlibcTradeCallback
                public final void onFailure(int i, String msg) throws JSONException {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C1321670kOA c1321670kOA = C1321670kOA.LIZ;
                    Context context2 = context;
                    String str7 = str;
                    c1321670kOA.getClass();
                    C1321670kOA.LIZ(context2, str7);
                    Function2<Boolean, Boolean, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.FALSE, Boolean.TRUE);
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", 1);
                    jSONObject.put("error_domain", "");
                    jSONObject.put("error_code", i);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("error_desc", msg);
                    jSONObject2.put("url", str);
                    MonitorUtils.monitorEvent("goods_alibc_open_error_rate", jSONObject, null, jSONObject2);
                }
            });
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.uti.tao", "juttaobao", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ(context, str);
            MonitorUtils.monitorEvent("goods_alibc_open_error_rate", new JSONObject().put("status", 1), null, null);
            ExceptionMonitor.ensureNotReachHere(th, "Jump to Taobao failed");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
