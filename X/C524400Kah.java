package X;

import O.O;
import X.C524400Kah;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ecomcs.service.api.IIMPluginService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Kah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524400Kah {
    public static final C524400Kah LIZ = new C524400Kah();

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append("eccs_im_route");
        sb.append("]:");
        sb.append(msg);
        ALog.i("eccs_im", StringBuilderCache.release(sb));
    }

    public final void LJFF(Function1 callback, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!z) {
            Hive.INSTANCE.getClass();
            if (!Hive.LIZJ("com.ss.android.ugc.aweme.ecomcs.im.plugin")) {
                callback.invoke(null);
                return;
            }
        }
        LIZ("RegisterFractionListener", "", null, new ALambdaS949S0100000_12(callback, (Function1<? super IIMPluginService, Unit>) 10), new ALambdaS137S1100000_12("RegisterFractionListener", (String) callback, (Function1<? super IIMPluginService, Unit>) 3));
    }

    public static void LIZIZ(String eventName, JSONObject paramsJSON) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(paramsJSON, "paramsJSON");
        try {
            paramsJSON.put("data_type", "commerce_data");
            paramsJSON.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            paramsJSON.put("event_page_technology", "native");
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(eventName, paramsJSON, "com.ss.android.ecomcs.service.EcomcsPluginManager", "com.ss.android.ecomcs.service.EcomcsPluginManager", "eccsEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco9.se.eco14", "eccev3", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("eccs_im", "eccsEventV3", e);
        }
    }

    public final void LIZ(final String source, final String fromUrl, final String str, final Function2 onFailed, final Function1 onSuccess) throws JSONException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(fromUrl, "fromUrl");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        Hive hive = Hive.INSTANCE;
        hive.getClass();
        if (Hive.LIZJ("com.ss.android.ugc.aweme.ecomcs.im.plugin")) {
            LIZJ("asyncInstallEcomcsPlugin plugin has loaded! no need install");
            onSuccess.invoke(1);
        } else {
            getClass();
            LIZLLL(3, 0, null, str, source, fromUrl, "开始加载插件", null);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            hive.getPlugin("com.ss.android.ugc.aweme.ecomcs.im.plugin").addOnSuccess(new PluginLoadSuccessCallback() { // from class: com.ss.android.ecomcs.service.EcomcsPluginManager$asyncForceInstall$3
                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
                public final void onSuccess(String str2) {
                    C524400Kah c524400Kah = C524400Kah.LIZ;
                    final long j = jCurrentTimeMillis;
                    final Function1<Integer, Unit> function1 = onSuccess;
                    final String str3 = str;
                    final String str4 = source;
                    final String str5 = fromUrl;
                    MapModeKtxKt.runOnUiThread(c524400Kah, 0L, new Function0<Unit>() { // from class: com.ss.android.ecomcs.service.EcomcsPluginManager$asyncForceInstall$3.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                            C524400Kah.LIZJ("asyncForceInstall plugin install success");
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                            function1.invoke(0);
                            C524400Kah.LIZLLL(3, 1, Long.valueOf(jCurrentTimeMillis2), str3, str4, str5, "插件加载成功", null);
                            return Unit.INSTANCE;
                        }
                    });
                }
            }).addOnFail(new PluginLoadFailCallback() { // from class: com.ss.android.ecomcs.service.EcomcsPluginManager$asyncForceInstall$4
                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                public final /* synthetic */ void onInternalFail(String str2, Integer num, Throwable th) {
                    PluginLoadFailCallback.CC.$default$onInternalFail(this, str2, num, th);
                }

                @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                public final void onFail(String str2, final int i) {
                    C524400Kah c524400Kah = C524400Kah.LIZ;
                    final Function2<String, Integer, Unit> function2 = onFailed;
                    final String str3 = str;
                    final String str4 = source;
                    final String str5 = fromUrl;
                    MapModeKtxKt.runOnUiThread(c524400Kah, 0L, new Function0<Unit>() { // from class: com.ss.android.ecomcs.service.EcomcsPluginManager$asyncForceInstall$4.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("asyncForceInstall install failed，errorCode:");
                            sb.append(i);
                            C524400Kah.LIZJ(StringBuilderCache.release(sb));
                            Function2<String, Integer, Unit> function22 = function2;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("插件加载失败，errcode=");
                            sb2.append(i);
                            function22.invoke(StringBuilderCache.release(sb2), Integer.valueOf(i));
                            C524400Kah.LIZLLL(3, -1, null, str3, str4, str5, "插件加载失败", String.valueOf(i));
                            return Unit.INSTANCE;
                        }
                    });
                }
            }).requireByUser("eccs_im_route");
        }
    }

    public static void LIZLLL(int i, int i2, Long l, String str, String source, String fromUrl, String msg, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(fromUrl, "fromUrl");
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            JSONObject jSONObject = new JSONObject();
            Uri uri = Uri.parse(fromUrl);
            if (str != null) {
                jSONObject.put("plugin_router_uuid", str);
            }
            jSONObject.put("nativeSource", source);
            jSONObject.put("fromScheme", uri.getScheme());
            new StringBuilder();
            jSONObject.put("fromHostPath", O.C(uri.getHost(), uri.getPath()));
            jSONObject.put("fromSource", uri.getQueryParameter("fromSource"));
            jSONObject.put("stage", String.valueOf(i));
            jSONObject.put("plugin_stage", String.valueOf(i2));
            jSONObject.put("msg", msg);
            if (str2 != null) {
                jSONObject.put("errorCode", str2);
            }
            if (l != null) {
                jSONObject.put("install_plugin_cost_time", l.longValue());
            }
            LIZIZ("eccs_im_route", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco9.se.eco14", "reccimrou", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("eccs_im", "reportEccsImRoute", e);
        }
    }
}
