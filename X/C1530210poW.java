package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.preloadv2.cache.TemplatePreloadItem;
import com.bytedance.ies.bullet.preloadv2.utils.PreloadLogger;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* renamed from: X.0poW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530210poW {
    public final synchronized C1530230poY LIZ(String schema, String targetBid) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(targetBid, "targetBid");
        C1530230poY c1530230poY = new C1530230poY();
        try {
            objCreateFailure = Uri.parse(schema);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.pre12.pre93", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Uri uri = (Uri) objCreateFailure;
        if (uri == null) {
            PreloadLogger.INSTANCE.getClass();
            PreloadLogger.LIZIZ("Preload resource schema in wrong format");
            return c1530230poY;
        }
        ConcurrentHashMap<Uri, C1530230poY> concurrentHashMap = C1530230poY.LJI;
        C1530230poY c1530230poY2 = concurrentHashMap.get(uri);
        if (c1530230poY2 != null) {
            if (System.currentTimeMillis() > c1530230poY2.LIZ) {
                PreloadLogger.INSTANCE.i("配置文件过期，重新加载");
                concurrentHashMap.remove(uri);
            } else {
                return c1530230poY2;
            }
        }
        TaskConfig taskConfigLIZJ = C1528610plw.LIZJ(null, uri, targetBid);
        taskConfigLIZJ.setLoadTimeOut(PageSessionHandleDelay.DEFAULT);
        taskConfigLIZJ.setCdnUrl(C634702Sw.LIZIZ(taskConfigLIZJ.getCdnUrl(), "preload.json"));
        PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload config: ");
        sb.append(taskConfigLIZJ.getCdnUrl());
        preloadLogger.i(StringBuilderCache.release(sb));
        taskConfigLIZJ.setBundle(C634702Sw.LIZ(taskConfigLIZJ.getBundle(), "preload.json"));
        ResourceInfo resourceInfoLoadSync = ResourceLoader.INSTANCE.with(targetBid, "default_bid").loadSync("", taskConfigLIZJ);
        if (resourceInfoLoadSync == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Preload配置加载失败: ");
            sb2.append(uri);
            PreloadLogger.LIZIZ(StringBuilderCache.release(sb2));
            ((ArrayList) c1530230poY.LIZIZ).add(new TemplatePreloadItem(schema));
            return c1530230poY;
        }
        InputStream inputStreamProvideInputStream = resourceInfoLoadSync.provideInputStream();
        String str = "";
        if (inputStreamProvideInputStream != null) {
            try {
                str = new String(ByteStreamsKt.readBytes(inputStreamProvideInputStream), Charsets.UTF_8);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.bul.se.ba.ut.ExtKt", "gfistr", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (str.length() == 0) {
            PreloadLogger preloadLogger2 = PreloadLogger.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Preload配置加载失败，配置为空: ");
            sb3.append(resourceInfoLoadSync.getGeckoFailMessage());
            sb3.append('-');
            sb3.append(resourceInfoLoadSync.getCdnFailedMessage());
            String strRelease = StringBuilderCache.release(sb3);
            preloadLogger2.getClass();
            PreloadLogger.LIZIZ(strRelease);
            ((ArrayList) c1530230poY.LIZIZ).add(new TemplatePreloadItem(schema));
            return c1530230poY;
        }
        C1530230poY c1530230poY3 = new C1530230poY(new JSONObject(str));
        if (!c1530230poY3.LIZJ) {
            ((ArrayList) c1530230poY3.LIZIZ).add(0, new TemplatePreloadItem(schema));
        }
        if (!((ArrayList) c1530230poY3.LIZIZ).isEmpty()) {
            C1530230poY.LJI.put(uri, c1530230poY3);
            PreloadLogger.INSTANCE.i("配置获取成功");
        }
        return c1530230poY3;
    }
}
