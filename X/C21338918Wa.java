package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.settings.DeviceModelScoreSettingsHolder;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18Wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21338918Wa {
    public static volatile boolean LIZ;

    public static void LIZIZ(Context context, C21339318We c21339318We) {
        if (!LIZ) {
            synchronized (C21338918Wa.class) {
                if (!LIZ) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    LIZ(context.getApplicationContext(), c21339318We);
                    LIZ = true;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
                    SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
                    splashMonitorEventManagerLIZ.getClass();
                    HashMap map = new HashMap();
                    map.put("all_duration", Long.valueOf(jCurrentTimeMillis2));
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    splashMonitorEventManagerLIZ.LIZIZ = jCurrentTimeMillis3;
                    splashMonitorEventManagerLIZ.LIZ = jCurrentTimeMillis3 - jCurrentTimeMillis2;
                    SplashMonitorEventManager.LIZ("bdas_splash_monitor_init_duration", map);
                }
            }
        }
    }

    public static void LIZ(Context context, C21339318We c21339318We) {
        final InterfaceC19585311dA interfaceC19585311dALIZ;
        JSONObject jSONObject;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        String string;
        String str = C18WZ.LIZ;
        C18WZ.LJII = context.getApplicationContext();
        if (c21339318We != null) {
            C18WZ.LJJIIZI = C21339018Wb.LIZ(c21339318We.LJFF);
            C21339018Wb c21339018WbLIZLLL = C18WZ.LIZLLL();
            c21339018WbLIZLLL.getClass();
            C18WR c18wrLJII = C18WR.LJII();
            c18wrLJII.getClass();
            try {
                string = c18wrLJII.LIZ.getString("key_splash_sdk_settings", null);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.SplashAdRepertory", "getSDKSettingsParams", "org/json/JSONException", ProfileManager.VERSION);
            }
            if (string != null) {
                jSONObject = new JSONObject(string);
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                c21339018WbLIZLLL.LJJII = jSONObject.optJSONArray("parallax_fallback_brands");
                try {
                    c21339018WbLIZLLL.LJJIFFI = (C19898812md) GsonProtectorUtils.fromJson(new Gson(), jSONObject.optString("parallax_fallback_config", ""), C19898812md.class);
                } catch (JsonSyntaxException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.ad.spl.co.set1.SplashAdSettings", "parseSDKSettingsParams", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                jSONObject.optInt("disable_splash_key_back", 0);
                if (jSONObject.optInt("key_use_new_logo_view", 0) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                c21339018WbLIZLLL.LJJIII = z;
                c21339018WbLIZLLL.LJJIIJZLJL = jSONObject.optInt("key_splash_bitmap_compress_ratio", 0);
                if (jSONObject.optInt("key_splash_image_bitmap_use_rgb", 0) == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c21339018WbLIZLLL.LJJIIZ = z2;
                if (jSONObject.optInt("key_optimize_log_extra_append", 0) == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c21339018WbLIZLLL.LJJIIZI = z3;
                if (jSONObject.optInt("key_optimize_compliance_classloader", 0) == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                c21339018WbLIZLLL.LJJIJ = z4;
                if (jSONObject.optInt("key_check_origin_splash_image", 1) == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                c21339018WbLIZLLL.LJJIJIIJI = z5;
                if (jSONObject.optInt("key_downgrade_check_interval", 0) == 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                c21339018WbLIZLLL.LJJIJIIJIL = z6;
                if (jSONObject.optInt("key_optimize_webp_load", 0) == 1) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                c21339018WbLIZLLL.LJJIJIL = z7;
                SplashAdLogger.DEFAULT.d("parseSDKSettingsParams", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = c21339318We.LIZ;
            if (executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor == null) {
                executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
            }
            C18WZ.LIZIZ = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor2 = c21339318We.LIZIZ;
            if (executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor2 == null) {
                executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
            }
            C18WZ.LIZJ = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor2;
            C18X2.LIZ().getClass();
            C18WZ.LJIILLIIL = c21339318We.LIZJ;
            C18WZ.LJIL = c21339318We.LIZLLL;
            C18WZ.LJJ = c21339318We.LJ;
            C18WZ.LJJI = false;
            C18WZ.LJJIFFI = false;
            C18WZ.LJJII = false;
        } else {
            C18WZ.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
            C18WZ.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        }
        if (C18WZ.LJJ) {
            C21343218Xr c21343218XrLIZJ = C21343218Xr.LIZJ();
            c21343218XrLIZJ.LIZ = true;
            c21343218XrLIZJ.LIZLLL(null);
            if (C18W3.LIZ == null) {
                synchronized (C18W3.class) {
                    if (C18W3.LIZ == null) {
                        C18W3.LIZ = new C18W3();
                    }
                }
            }
            final C18W3 c18w3 = C18W3.LIZ;
            c18w3.getClass();
            if (!C18WZ.LJIIJ) {
                C18WZ.LJIIJ = true;
                Runnable runnable = new Runnable() { // from class: X.18W2
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:30:0x010a A[Catch: Exception -> 0x0162, TryCatch #4 {Exception -> 0x0162, blocks: (B:28:0x00c6, B:30:0x010a, B:31:0x0110), top: B:47:0x00c6 }] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 366
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C18W2.run():void");
                    }
                };
                if (C18WZ.LJJI) {
                    C18WZ.LIZIZ().execute(runnable);
                } else {
                    runnable.run();
                }
            }
            C18WQ.LJIIJ().getClass();
            InterfaceC19567611aJ interfaceC19567611aJ = (InterfaceC19567611aJ) BDASdkServiceManager.LIZ(InterfaceC19567611aJ.class);
            if (interfaceC19567611aJ != null && (interfaceC19585311dALIZ = interfaceC19567611aJ.LIZ()) != null) {
                interfaceC19585311dALIZ.LIZ(new InterfaceC21387518gA(interfaceC19585311dALIZ) { // from class: X.18Wc
                    public final InterfaceC19585311dA LIZ;

                    {
                        Intrinsics.checkNotNullParameter(interfaceC19585311dALIZ, "settingsManager");
                        this.LIZ = interfaceC19585311dALIZ;
                    }

                    @Override // X.InterfaceC21387518gA
                    public final void onSettingsUpdateSuccess(JSONObject jSONObject2) {
                        Object objCreateFailure;
                        JSONObject settings = this.LIZ.getSettings();
                        if (settings != null) {
                            try {
                                LIZ(settings);
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.set1.SplashSettingsUpdateListener", "onSettingsUpdateSuccess", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Result.m1865boximpl(objCreateFailure);
                        }
                        this.LIZ.LIZIZ(this);
                    }

                    public static void LIZ(JSONObject jSONObject2) throws JSONException {
                        C18WR c18wrLJII2 = C18WR.LJII();
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("bda_splash_settings_android");
                        if (jSONObjectOptJSONObject != null) {
                            c18wrLJII2.LIZ.storeString("key_splash_sdk_settings", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
                        }
                        DeviceModelScoreSettingsHolder.INSTANCE.getClass();
                        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("device_model_score");
                        if (jSONObjectOptJSONObject2 != null) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("overall_score", jSONObjectOptJSONObject2.get("overall_score"));
                            c18wrLJII2.LIZ.storeString("key_bytebench_score_settings", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                        }
                        c18wrLJII2.LIZJ();
                    }

                    @Override // X.InterfaceC21387518gA
                    public final void onSettingsUpdateFail(int i, String str2, Throwable th) {
                        SplashAdLogger splashAdLogger = SplashAdLogger.REQUEST;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("settings update fail, msg is ");
                        sb.append(str2);
                        splashAdLogger.e("settings update", StringBuilderCache.release(sb));
                    }
                });
            }
        }
    }
}
