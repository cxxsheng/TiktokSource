package com.bytedance.android.live.core.privacy.av.impl;

import X.C1451820nm5;
import X.C1458600nx1;
import X.InterfaceC1448940nhR;
import X.InterfaceC1487540ohh;
import android.os.Handler;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.privacy.av.api.AudioAndVideoException;
import com.bytedance.android.live.core.privacy.av.api.PrivacyConfig;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AudioAndVideoCallbackSystemImpl implements InterfaceC1448940nhR {
    public final PrivacyConfig LIZIZ;
    public final InterfaceC1487540ohh LIZJ;
    public boolean LIZLLL;
    public final Lazy LJ;

    public AudioAndVideoCallbackSystemImpl(PrivacyConfig config, InterfaceC1487540ohh logger) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.LIZIZ = config;
        this.LIZJ = logger;
        this.LJ = LazyKt__LazyJVMKt.lazy((AudioAndVideoCallbackSystemImpl$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.live.core.privacy.av.impl.AudioAndVideoCallbackSystemImpl$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AudioAndVideoCallbackSystemImpl$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public static void LJ(String str, String str2, String str3, String str4, Map map) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", str);
            jSONObject.put("biz", str2);
            jSONObject.put("sense", str3);
            jSONObject.put("type", str4);
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
            LiveTracingMonitor.LJII("ttlive_audio_and_video_check_all", jSONObject, null, jSONObject2);
            if (Intrinsics.areEqual(str, "error")) {
                if (Intrinsics.areEqual(str2, "common")) {
                    for (Map.Entry entry2 : map.entrySet()) {
                        jSONObject.put((String) entry2.getKey(), entry2.getValue());
                    }
                }
                LiveTracingMonitor.LJII("ttlive_audio_and_video_check_failed", jSONObject, null, jSONObject2);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.pri.av.im.aud38", "sensta12", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC1448940nhR
    public final void LIZIZ(String biz, String sense, String type, Map<String, String> params, C1451820nm5 ensureConfig) {
        List<String> listLIZLLL;
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(ensureConfig, "ensureConfig");
        InterfaceC1487540ohh interfaceC1487540ohh = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart# seq=");
        sb.append(ensureConfig.LIZJ);
        sb.append(", biz=");
        sb.append(biz);
        sb.append(", sense=");
        sb.append(sense);
        sb.append(", type=");
        sb.append(type);
        interfaceC1487540ohh.LIZ(StringBuilderCache.release(sb));
        if (this.LIZIZ.LJII() && (listLIZLLL = this.LIZIZ.LIZLLL()) != null && listLIZLLL.contains("trigger_detection")) {
            InterfaceC1487540ohh interfaceC1487540ohh2 = this.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(type);
            sb2.append("-start");
            interfaceC1487540ohh2.LIZJ(new C1458600nx1("trigger_detection", "start", 0, StringBuilderCache.release(sb2), biz, sense, type, params));
        }
    }

    @Override // X.InterfaceC1448940nhR
    public final void LIZJ(String biz, String sense, String type, Map<String, String> params, C1451820nm5 ensureConfig) {
        List<String> listLIZLLL;
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(ensureConfig, "ensureConfig");
        InterfaceC1487540ohh interfaceC1487540ohh = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCancel# seq=");
        sb.append(ensureConfig.LIZJ);
        sb.append(", biz=");
        sb.append(biz);
        sb.append(", sense=");
        sb.append(sense);
        sb.append(", type=");
        sb.append(type);
        interfaceC1487540ohh.LIZ(StringBuilderCache.release(sb));
        LJ("cancel", biz, sense, type, params);
        if (this.LIZIZ.LJII() && (listLIZLLL = this.LIZIZ.LIZLLL()) != null && listLIZLLL.contains("trigger_detection")) {
            InterfaceC1487540ohh interfaceC1487540ohh2 = this.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(type);
            sb2.append("-cancel");
            interfaceC1487540ohh2.LIZJ(new C1458600nx1("trigger_detection", "cancel", -1, StringBuilderCache.release(sb2), biz, sense, type, params));
        }
    }

    @Override // X.InterfaceC1448940nhR
    public final void LIZLLL(String biz, String sense, String type, Map<String, String> params, C1451820nm5 ensureConfig) {
        List<String> listLIZLLL;
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(ensureConfig, "ensureConfig");
        InterfaceC1487540ohh interfaceC1487540ohh = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trackSuccess# seq=");
        sb.append(ensureConfig.LIZJ);
        sb.append(", biz=");
        sb.append(biz);
        sb.append(", sense=");
        sb.append(sense);
        sb.append(", type=");
        sb.append(type);
        interfaceC1487540ohh.LIZ(StringBuilderCache.release(sb));
        LJ("success", biz, sense, type, params);
        if (this.LIZIZ.LJII() && (listLIZLLL = this.LIZIZ.LIZLLL()) != null && listLIZLLL.contains("trigger_detection")) {
            InterfaceC1487540ohh interfaceC1487540ohh2 = this.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(type);
            sb2.append("-success");
            interfaceC1487540ohh2.LIZJ(new C1458600nx1("trigger_detection", "success", 0, StringBuilderCache.release(sb2), biz, sense, type, params));
        }
    }

    @Override // X.InterfaceC1448940nhR
    public final void LIZ(final String biz, final String sense, String type, Map params, C1451820nm5 ensureConfig, AudioAndVideoException exception) {
        Object objCreateFailure;
        List<String> listLIZLLL;
        String string;
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(sense, "sense");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(ensureConfig, "ensureConfig");
        Intrinsics.checkNotNullParameter(exception, "exception");
        InterfaceC1487540ohh interfaceC1487540ohh = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trackError# seq=");
        sb.append(ensureConfig.LIZJ);
        sb.append(", biz=");
        sb.append(biz);
        sb.append(", sense=");
        sb.append(sense);
        sb.append(", type=");
        sb.append(type);
        sb.append(", e=");
        sb.append(exception);
        interfaceC1487540ohh.LIZIZ(null, StringBuilderCache.release(sb));
        LJ("error", biz, sense, type, params);
        try {
            if (this.LIZIZ.LJI()) {
                if (Intrinsics.areEqual(biz, "common")) {
                    if (!params.isEmpty()) {
                        StringBuilder sb2 = new StringBuilder();
                        for (Map.Entry entry : params.entrySet()) {
                            CharSequence charSequence2 = (CharSequence) entry.getKey();
                            if (charSequence2 != null && !StringsKt__StringsKt.isBlank(charSequence2) && (charSequence = (CharSequence) entry.getValue()) != null && !StringsKt__StringsKt.isBlank(charSequence)) {
                                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                sb2.append((String) entry.getKey());
                                sb2.append(Constants.COLON_SEPARATOR);
                                sb2.append((String) entry.getValue());
                            }
                        }
                        string = sb2.toString();
                    } else {
                        string = "";
                    }
                    Intrinsics.checkNotNull(string);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(biz);
                    sb3.append('-');
                    sb3.append(sense);
                    sb3.append('-');
                    sb3.append(type);
                    sb3.append(string);
                    sb3.append(" check failed");
                    Ensure.ensureNotReachHere(exception, StringBuilderCache.release(sb3), params);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(biz);
                    sb4.append('-');
                    sb4.append(sense);
                    sb4.append('-');
                    sb4.append(type);
                    sb4.append(" check failed");
                    Ensure.ensureNotReachHere(exception, StringBuilderCache.release(sb4), params);
                }
            }
            if (this.LIZIZ.LJFF() && !this.LIZLLL) {
                ((Handler) this.LJ.getValue()).postDelayed(new Runnable() { // from class: X.0Ojc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                            long j = jCurrentTimeMillis - 600;
                            InterfaceC936960aNf interfaceC936960aNf = (InterfaceC936960aNf) ServiceManager.getService(InterfaceC936960aNf.class);
                            if (interfaceC936960aNf != null) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("audio_and_video_");
                                sb5.append(biz);
                                sb5.append('-');
                                sb5.append(sense);
                                interfaceC936960aNf.LLILLJJLI(j, jCurrentTimeMillis, StringBuilderCache.release(sb5));
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.co.pri.av.im.AudioAndVideoCallbackSystemImpl$onError$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            InterfaceC1487540ohh interfaceC1487540ohh2 = this.LIZJ;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("upload alog failed:");
                            sb6.append(e.getMessage());
                            interfaceC1487540ohh2.LIZIZ(null, StringBuilderCache.release(sb6));
                        }
                    }
                }, this.LIZIZ.LIZIZ());
                this.LIZLLL = true;
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.pri.av.im.aud38", "oer", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            InterfaceC1487540ohh interfaceC1487540ohh2 = this.LIZJ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("upload monitor failed:");
            sb5.append(thM1869exceptionOrNullimpl.getMessage());
            interfaceC1487540ohh2.LIZIZ(null, StringBuilderCache.release(sb5));
        }
        if (this.LIZIZ.LJII() && (listLIZLLL = this.LIZIZ.LIZLLL()) != null && listLIZLLL.contains("trigger_detection")) {
            this.LIZJ.LIZJ(new C1458600nx1("trigger_detection", "error", 1, type + "-error-" + Log.getStackTraceString(exception), biz, sense, type, params));
        }
    }
}
