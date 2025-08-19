package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderUtils;
import com.bytedance.ies.bullet.kit.resourceloader.TimeInterval;
import com.bytedance.ies.bullet.service.base.ResourceFrom;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0po0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529890po0 extends IXResourceLoader {
    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void cancelLoad() {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoryLoader@");
        sb.append(this);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final ResourceInfo loadSync(ResourceInfo input, TaskConfig config) throws JSONException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        setInterval(new TimeInterval());
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("resourceSession", config.getResourceLoaderSession());
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        hybridLogger.i("XResourceLoader", "MemoryLoader start sync load", MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to("config", config.toString())), loggerContext);
        ResourceInfo resourceInfoLIZ = LIZ(input, config);
        if (resourceInfoLIZ != null) {
            resourceInfoLIZ.setFromMemory(true);
            resourceInfoLIZ.setPerformanceInfo(input.getPerformanceInfo());
            resourceInfoLIZ.setPipelineStatus(input.getPipelineStatus());
            JSONObject metrics = resourceInfoLIZ.getPerformanceInfo().getMetrics();
            if (metrics != null) {
                metrics.put("me_total", getInterval().getTotalTime());
            }
        }
        hybridLogger.i("XResourceLoader", "MemoryLoader loadSync", MapsKt__MapsKt.mapOf(TuplesKt.to("result", resourceInfoLIZ), TuplesKt.to("url", input.getSrcUri().toString())), loggerContext);
        return resourceInfoLIZ;
    }

    public static ResourceInfo LIZ(ResourceInfo resourceInfo, TaskConfig taskConfig) {
        C1529710pni c1529710pni;
        byte[] bArr;
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("resourceSession", taskConfig.getResourceLoaderSession());
        Integer dynamic = taskConfig.getDynamic();
        if (dynamic != null && dynamic.intValue() == 2) {
            resourceInfo.setMemoryMessage("memory dynamic is 2");
            HybridLogger.INSTANCE.i("XResourceLoader", "MemoryLoader return null", MapsKt__MapsKt.mapOf(TuplesKt.to("url", resourceInfo.getSrcUri().toString()), TuplesKt.to(MiPushCommandMessage.KEY_REASON, "because dynamic is 2")), loggerContext);
            return null;
        }
        if (taskConfig.getChannel().length() != 0 && taskConfig.getBundle().length() != 0) {
            C1529780pnp.LJ.getClass();
            C1529780pnp c1529780pnpLIZ = C1529800pnr.LIZ();
            ResourceLoaderUtils.INSTANCE.getClass();
            String cacheKey = ResourceLoaderUtils.LIZ(resourceInfo, taskConfig);
            c1529780pnpLIZ.getClass();
            Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
            ResourceInfo resourceInfo2 = c1529780pnpLIZ.LIZJ.get(cacheKey);
            if (resourceInfo2 == null) {
                return null;
            }
            ResourceInfo resourceInfo3 = new ResourceInfo(resourceInfo2.getSrcUri(), null, null, null, false, 0L, true, null, null, "", 0L, null);
            resourceInfo3.setFilePath(resourceInfo2.getFilePath());
            resourceInfo3.setType(resourceInfo2.getType());
            resourceInfo3.setFrom(resourceInfo2.getFrom());
            resourceInfo3.setCache(resourceInfo2.isCache());
            resourceInfo3.setVersion(resourceInfo2.getVersion());
            resourceInfo3.setStatisic(resourceInfo2.getStatisic());
            resourceInfo3.setFileStream(resourceInfo2.getFileStream());
            resourceInfo3.setModel(resourceInfo2.getModel());
            resourceInfo3.setCacheKey(resourceInfo2.getCacheKey());
            resourceInfo3.setFromMemory(resourceInfo2.isFromMemory());
            resourceInfo3.setResTag(resourceInfo2.getResTag());
            resourceInfo3.setChannel(resourceInfo2.getChannel());
            resourceInfo3.setBundle(resourceInfo2.getBundle());
            resourceInfo3.setAccessKey(resourceInfo2.getAccessKey());
            resourceInfo3.setEnableMemory(resourceInfo2.getEnableMemory());
            resourceInfo3.setMemoryCachePriority(resourceInfo2.getMemoryCachePriority());
            resourceInfo3.setSuccessLoader(resourceInfo2.getSuccessLoader());
            resourceInfo3.setStartLoadTime(resourceInfo2.getStartLoadTime());
            resourceInfo3.setSdkVersion(resourceInfo2.getSdkVersion());
            resourceInfo3.setPerformanceInfo(resourceInfo2.getPerformanceInfo());
            resourceInfo3.setCommonReportInfo(resourceInfo2.getCommonReportInfo());
            resourceInfo3.setWebResourceResponse(resourceInfo2.getWebResourceResponse());
            resourceInfo3.setCdnSafeUrl(resourceInfo2.getCdnSafeUrl());
            resourceInfo3.setCacheKey(cacheKey);
            C1529720pnj c1529720pnj = c1529780pnpLIZ.LIZ;
            if ((c1529720pnj != null && (bArr = c1529720pnj.get(cacheKey)) != null) || ((c1529710pni = c1529780pnpLIZ.LIZIZ) != null && (bArr = c1529710pni.get(cacheKey)) != null)) {
                resourceInfo3.setFileStream(new ByteArrayInputStream(bArr));
                resourceInfo3.setByteArray(bArr);
            }
            return resourceInfo3;
        }
        resourceInfo.setMemoryMessage("memory channel/bundle is empty");
        HybridLogger.INSTANCE.i("XResourceLoader", "MemoryLoader return null", MapsKt__MapsKt.mapOf(TuplesKt.to("url", resourceInfo.getSrcUri().toString()), TuplesKt.to(MiPushCommandMessage.KEY_REASON, "because channel or bundle is empty")), loggerContext);
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void loadAsync(ResourceInfo input, TaskConfig config, Function1<? super ResourceInfo, Unit> resolve, Function1<? super Throwable, Unit> reject) throws JSONException, IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("resourceSession", config.getResourceLoaderSession());
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        hybridLogger.i("XResourceLoader", "MemoryLoader start async load", MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to("config", config.toString())), loggerContext);
        setInterval(new TimeInterval());
        ResourceInfo resourceInfoLIZ = LIZ(input, config);
        if (resourceInfoLIZ == null) {
            JSONObject metrics = input.getPerformanceInfo().getMetrics();
            if (metrics != null) {
                metrics.put("me_total", getInterval().getTotalTime());
            }
            JSONArray pipelineStatus = input.getPipelineStatus();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", "Memory");
            jSONObject.put("status", "fail");
            jSONObject.put("message", "not found");
            pipelineStatus.put(jSONObject);
            hybridLogger.i("XResourceLoader", "memory loader return null", MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to(MiPushCommandMessage.KEY_REASON, "because result is null")), loggerContext);
            reject.invoke(new Throwable("memory loader return null"));
            return;
        }
        resourceInfoLIZ.setFromMemory(true);
        resourceInfoLIZ.setPerformanceInfo(input.getPerformanceInfo());
        JSONObject metrics2 = resourceInfoLIZ.getPerformanceInfo().getMetrics();
        if (metrics2 != null) {
            metrics2.put("me_total", getInterval().getTotalTime());
        }
        InputStream inputStreamProvideInputStream = resourceInfoLIZ.provideInputStream();
        if (inputStreamProvideInputStream != null && inputStreamProvideInputStream.available() > 0) {
            try {
                if (resourceInfoLIZ.getFrom() != ResourceFrom.BUILTIN && inputStreamProvideInputStream != null) {
                    inputStreamProvideInputStream.close();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.loa.mem27", "loas", "java/lang/Exception", ProfileManager.VERSION);
                HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error", e.getMessage()));
                hybridLogger2.getClass();
                HybridLogger.LJIIIIZZ("XResourceLoader", "inputStream error", mapMapOf, loggerContext);
            }
            JSONArray pipelineStatus2 = input.getPipelineStatus();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", "Memory");
            jSONObject2.put("status", "success");
            pipelineStatus2.put(jSONObject2);
            input.setPipelineStatus(pipelineStatus2);
            resourceInfoLIZ.setPipelineStatus(input.getPipelineStatus());
            HybridLogger.INSTANCE.i("XResourceLoader", "memory loader return result", MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to("result", resourceInfoLIZ)), loggerContext);
            resolve.invoke(resourceInfoLIZ);
            return;
        }
        input.setMemoryMessage("memory size 0");
        JSONArray pipelineStatus3 = input.getPipelineStatus();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("name", "Memory");
        jSONObject3.put("status", "failed");
        jSONObject3.put("message", "size 0");
        pipelineStatus3.put(jSONObject3);
        input.setPipelineStatus(pipelineStatus3);
        hybridLogger.i("XResourceLoader", "memory loader return null", MapsKt__MapsKt.mapOf(TuplesKt.to("url", input.getSrcUri().toString()), TuplesKt.to(MiPushCommandMessage.KEY_REASON, "memory loader size is 0")), loggerContext);
        reject.invoke(new Throwable("memory loader size is 0"));
    }
}
