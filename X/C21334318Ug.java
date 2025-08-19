package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18Ug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21334318Ug {
    public static Disposable LIZ;
    public static long LIZIZ;
    public static int LJ;
    public static final IntentFilter LJII;
    public static final C21334418Uh LJIIIIZZ;
    public static final C21334518Ui LJIIIZ;
    public static final C21336518Vc LJIIJ;
    public static final C21334718Uk LJIIJJI;
    public static final C21334618Uj LIZJ = new C21334618Uj();
    public static boolean LIZLLL = true;
    public static String LJFF = "other";
    public static final C1670550tSs LJI = new BroadcastReceiver() { // from class: X.0tSs
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public static void LIZ(Intent intent) {
            String stringExtra;
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground()) {
                if (intent != null) {
                    if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                } else {
                    return;
                }
            } else if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode != -2128145023) {
                    if (iHashCode != -1454123155) {
                        if (iHashCode == -403228793 && action.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS") && (stringExtra = intent.getStringExtra(MiPushCommandMessage.KEY_REASON)) != null && !Intrinsics.areEqual(stringExtra, "")) {
                            if (Intrinsics.areEqual("homekey", stringExtra)) {
                                SplashAdLogger.COMMON.d("SplashAdAppSessionMonitor", "点击---home键");
                                C21334318Ug.LJFF = "manual_kill";
                                return;
                            } else if (Intrinsics.areEqual("recentapps", stringExtra)) {
                                SplashAdLogger.COMMON.d("SplashAdAppSessionMonitor", "点击---多任务键");
                                C21334318Ug.LJFF = "manual_kill";
                                return;
                            } else {
                                if (!Intrinsics.areEqual("fs_gesture", stringExtra)) {
                                    return;
                                }
                                SplashAdLogger.COMMON.d("SplashAdAppSessionMonitor", "上划");
                                C21334318Ug.LJFF = "manual_kill";
                                return;
                            }
                        }
                        return;
                    }
                    if (!action.equals("android.intent.action.SCREEN_ON")) {
                        return;
                    }
                    SplashAdLogger.COMMON.d("SplashAdAppSessionMonitor", "onReceive: ACTION_SCREEN_on");
                    return;
                }
                if (!action.equals("android.intent.action.SCREEN_OFF")) {
                    return;
                }
                SplashAdLogger.COMMON.d("SplashAdAppSessionMonitor", "onReceive: ACTION_SCREEN_OFF");
                C21334318Ug.LJFF = "manual_kill";
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v11, types: [X.18Uk] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0tSs] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.18Uh] */
    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        LJII = intentFilter;
        LJIIIIZZ = new InterfaceC21655219iF() { // from class: X.18Uh
            @Override // X.InterfaceC21655219iF
            public void onLogSessionBatchEvent(long j, String str, JSONObject jSONObject) {
            }

            @Override // X.InterfaceC21655219iF
            public final void LIZIZ(long j) {
                SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLogSessionStart: ");
                sb.append(j);
                splashAdLogger.d("SplashAdAppSessionMonitor", StringBuilderCache.release(sb));
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    Disposable disposable = C21334318Ug.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("resetSessionParam: ");
                    sb2.append(j);
                    splashAdLogger.d("SplashAdAppSessionMonitor", StringBuilderCache.release(sb2));
                    C21334318Ug.LIZIZ = j;
                    C21334318Ug.LJ = 0;
                    C21334318Ug.LJFF = "other";
                }
            }

            @Override // X.InterfaceC21655219iF
            public final void LIZ(long j, String str, JSONObject jSONObject) {
                Long lValueOf;
                long jOptLong;
                String strOptString;
                C21334618Uj c21334618Uj = C21334318Ug.LIZJ;
                C21334818Ul c21334818UlLIZJ = c21334618Uj.LIZJ(String.valueOf(j));
                if (c21334818UlLIZJ == null) {
                    return;
                }
                SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLogSessionTerminate: ");
                sb.append(j);
                sb.append(' ');
                String strOptString2 = null;
                if (jSONObject != null) {
                    lValueOf = Long.valueOf(jSONObject.optLong("duration"));
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append(' ');
                sb.append(c21334818UlLIZJ);
                sb.append(' ');
                if (jSONObject != null) {
                    strOptString2 = jSONObject.optString("session_id");
                }
                sb.append(strOptString2);
                splashAdLogger.d("SplashAdAppSessionMonitor", StringBuilderCache.release(sb));
                C1572920qvP c1572920qvP = new C1572920qvP("draw_ad", "ad_app_exit_tracking", null, null, null, null, null, 124);
                if (jSONObject != null) {
                    jOptLong = jSONObject.optLong("duration");
                } else {
                    jOptLong = 0;
                }
                C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(c1572920qvP);
                c1570200qr1LIZ.LJIILIIL.LIZLLL(c21334818UlLIZJ.LIZIZ, "exit_method");
                c1570200qr1LIZ.LJIILIIL.LIZLLL(Long.valueOf(jOptLong), "duration");
                c1570200qr1LIZ.LJIILIIL.LIZLLL(Integer.valueOf(c21334818UlLIZJ.LIZJ), "is_hot_launch");
                c1570200qr1LIZ.LJIILIIL.LIZLLL(Integer.valueOf(c21334818UlLIZJ.LIZ), "splash_ad_type");
                if (jSONObject == null || (strOptString = jSONObject.optString("session_id")) == null) {
                    strOptString = "0";
                }
                c1570200qr1LIZ.LJIILIIL.LIZLLL(strOptString, "session_id");
                c1570200qr1LIZ.LIZIZ();
                c21334618Uj.LIZ(String.valueOf(j));
            }
        };
        LJIIIZ = C21334518Ui.a;
        LJIIJ = C21336518Vc.a;
        LJIIJJI = new InterfaceC1565080qil() { // from class: X.18Uk
            @Override // X.InterfaceC1565080qil
            public final void LIZ(C1554520qRj params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC1565080qil
            public final void LIZIZ(C1554520qRj params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC1565080qil
            public final void LIZJ(C1554520qRj params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC1565080qil
            public final void LIZLLL(C1554520qRj params, String handler) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(handler, "handler");
                if (CommonAdDataBaseUtils.LJJJ(params.LIZ.LIZ) || params.LIZ.LJIILL != null) {
                    String str = AbsAdRouterHandler.LJIIIIZZ;
                    if (Intrinsics.areEqual(handler, "wechat") || Intrinsics.areEqual(handler, AbsAdRouterHandler.LJIIIZ)) {
                        C21334318Ug.LJFF = "deeplink";
                    }
                }
                SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSuccess: ");
                sb.append(handler);
                splashAdLogger.d("SplashAdAppSessionMonitor", StringBuilderCache.release(sb));
            }
        };
    }
}
