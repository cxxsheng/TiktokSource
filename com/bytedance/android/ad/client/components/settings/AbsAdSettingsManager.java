package com.bytedance.android.ad.client.components.settings;

import X.AbstractC1518490pVc;
import X.C1561650qdE;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.client.components.settings.AbsAdSettingsManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IThreadPoolExecutorDepend;
import com.bytedance.news.common.settings.IndividualManager;
import com.bytedance.news.common.settings.LazyConfig;
import com.bytedance.news.common.settings.SettingsConfig;
import com.bytedance.news.common.settings.api.RequestService;
import com.bytedance.news.common.settings.api.Response;
import com.bytedance.news.common.settings.api.SettingsData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class AbsAdSettingsManager implements RequestService {
    public static final /* synthetic */ KProperty[] LJFF;
    public Context LIZJ;
    public final String LIZ = "https://is.snssdk.com/service/settings/v3/";
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 0));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 1));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbsAdSettingsManager.class), "mSettingsManager", "getMSettingsManager()Lcom/bytedance/news/common/settings/IndividualManager;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbsAdSettingsManager.class), "mUrlBuilder", "getMUrlBuilder()Landroid/net/Uri$Builder;");
        Reflection.property1(propertyReference1Impl2);
        LJFF = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public String LIZIZ() {
        return "";
    }

    public abstract void LIZJ();

    public final IndividualManager LIZLLL() {
        LIZ();
        if (this.LIZIZ.get()) {
            Lazy lazy = this.LIZLLL;
            KProperty[] kPropertyArr = LJFF;
            return (IndividualManager) lazy.getValue();
        }
        return null;
    }

    public final void LIZ() {
        if (!this.LIZIZ.get()) {
            Lazy lazy = this.LIZLLL;
            KProperty[] kPropertyArr = LJFF;
            ((IndividualManager) lazy.getValue()).init(new LazyConfig() { // from class: X.0qMM
                @Override // com.bytedance.news.common.settings.LazyConfig
                public final SettingsConfig create() {
                    ExecutorService iOThreadExecutor;
                    SettingsConfig.Builder builder = new SettingsConfig.Builder();
                    builder.context(this.LIZ.LIZJ);
                    IThreadPoolExecutorDepend iThreadPoolExecutorDepend = C1544500qBZ.LJFF;
                    if (iThreadPoolExecutorDepend != null) {
                        iOThreadExecutor = iThreadPoolExecutorDepend.getIOThreadExecutor();
                    } else {
                        iOThreadExecutor = null;
                    }
                    builder.executor(iOThreadExecutor);
                    builder.requestService(this.LIZ);
                    return builder.build();
                }
            });
            this.LIZIZ.set(true);
            Looper looper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            Intrinsics.checkExpressionValueIsNotNull(looper, "looper");
            MessageQueue queue = looper.getQueue();
            if (queue != null) {
                queue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0qMO
                    @Override // android.os.MessageQueue.IdleHandler
                    public final boolean queueIdle() {
                        AbsAdSettingsManager.LJ(this.LIZ);
                        return false;
                    }
                });
            } else {
                LJ(this);
            }
        }
    }

    @Override // com.bytedance.news.common.settings.api.RequestService
    public final Response request() {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        Response response = new Response();
        Lazy lazy = this.LJ;
        KProperty[] kPropertyArr = LJFF;
        String string = ((Uri.Builder) lazy.getValue()).build().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "mUrlBuilder.build().toString()");
        C1561650qdE c1561650qdE = new C1561650qdE(string);
        c1561650qdE.LIZJ = false;
        c1561650qdE.LJFF = "application/json";
        AbstractC1518490pVc abstractC1518490pVcLIZ = c1561650qdE.LIZ();
        if (abstractC1518490pVcLIZ != null) {
            try {
                jSONObject = new JSONObject(abstractC1518490pVcLIZ.LJ());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ad.cli.com7.set1.AbsAdSettingsManager", "re", "java/lang/Throwable", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            if (Intrinsics.areEqual(jSONObject.optString("message"), "success") && jSONObject.has("data") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null && jSONObjectOptJSONObject.has("settings")) {
                response.success = true;
                response.settingsData = new SettingsData(jSONObjectOptJSONObject.optJSONObject("settings"), null);
                response.ctxInfos = jSONObjectOptJSONObject.optString("ctx_infos");
                response.vidInfo = jSONObjectOptJSONObject.optJSONObject("vid_info");
                TextUtils.isEmpty(response.ctxInfos);
            }
        }
        return response;
    }

    public static void LJ(AbsAdSettingsManager absAdSettingsManager) {
        absAdSettingsManager.LIZ();
        if (absAdSettingsManager.LIZIZ.get()) {
            Lazy lazy = absAdSettingsManager.LIZLLL;
            KProperty[] kPropertyArr = LJFF;
            ((IndividualManager) lazy.getValue()).updateSettings(true);
        }
    }
}
