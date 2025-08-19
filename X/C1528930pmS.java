package X;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.RLReportController;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.ies.bullet.preloadv2.cache.ImagePreloadItem;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadItem;
import com.bytedance.ies.bullet.preloadv2.utils.PreloadLogger;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.IPreloadV2Service;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pmS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528930pmS extends BaseBulletService implements IPreloadV2Service {
    public static volatile boolean a;

    public C1528930pmS(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (!a) {
            a = true;
            application.registerComponentCallbacks(new ComponentCallbacks() { // from class: X.0pmT
                @Override // android.content.ComponentCallbacks
                public final void onConfigurationChanged(Configuration newConfig) {
                    Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                }

                @Override // android.content.ComponentCallbacks
                public final void onLowMemory() {
                    PreloadV2.LIZ.getClass();
                    PreloadV2.LIZIZ("onLowMemory", true);
                }
            });
            RLReportController.INSTANCE.initRLConfig(null);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreloadV2Service
    public final Typeface getCacheFont(String bid, String url) throws JSONException {
        C1530260pob c1530260pob;
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(url, "url");
        PreloadItem cache = C1530400pop.LIZLLL.getCache(url);
        if (cache == null) {
            cache = C1530410poq.LIZLLL.getCache(url);
        }
        Typeface typeface = null;
        if ((cache instanceof C1530260pob) && (c1530260pob = (C1530260pob) cache) != null) {
            typeface = c1530260pob.LJIL;
        }
        if (typeface != null) {
            PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("命中内存缓存 font，");
            sb.append(url);
            preloadLogger.i(StringBuilderCache.release(sb));
            LJJLIIIJLLLLLLLZ(bid, url, "font", "", true);
            return typeface;
        }
        PreloadLogger preloadLogger2 = PreloadLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("错过内存缓存 font，");
        sb2.append(url);
        preloadLogger2.i(StringBuilderCache.release(sb2));
        LJJLIIIJLLLLLLLZ(bid, url, "font", "", false);
        return typeface;
    }

    @Override // com.bytedance.ies.bullet.service.base.IPreloadV2Service
    public final Object getCacheImage(String bid, String url) throws JSONException {
        ImagePreloadItem imagePreloadItem;
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(url, "url");
        CloseableReference<Bitmap> closeableReference = null;
        if (StringsKt__StringsJVMKt.startsWith$default(url, "file", false, 2, null)) {
            try {
                if (!new File(Uri.parse(url).getPath()).exists()) {
                    PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getCacheImage，文件不存在, 清理缓存，");
                    sb.append(url);
                    preloadLogger.i(StringBuilderCache.release(sb));
                    C1530400pop.LIZLLL.LJFF(url);
                    C1530410poq.LIZLLL.LJFF(url);
                    return null;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.pre12.pre97", "gcaim", "java/lang/Exception", ProfileManager.VERSION);
                PreloadLogger preloadLogger2 = PreloadLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getCacheImage，File Check Failed ");
                sb2.append(e.getMessage());
                String strRelease = StringBuilderCache.release(sb2);
                preloadLogger2.getClass();
                PreloadLogger.LIZIZ(strRelease);
                return null;
            }
        }
        PreloadItem cache = C1530400pop.LIZLLL.getCache(url);
        if (cache == null) {
            cache = C1530410poq.LIZLLL.getCache(url);
        }
        if ((cache instanceof ImagePreloadItem) && (imagePreloadItem = (ImagePreloadItem) cache) != null) {
            closeableReference = imagePreloadItem.LJIL;
        }
        if (closeableReference != null) {
            if (closeableReference.get() != null) {
                PreloadLogger preloadLogger3 = PreloadLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("命中内存缓存 image，");
                sb3.append(url);
                preloadLogger3.i(StringBuilderCache.release(sb3));
                LJJLIIIJLLLLLLLZ(bid, url, "image", "", true);
                return closeableReference;
            }
            PreloadLogger preloadLogger4 = PreloadLogger.INSTANCE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("错过内存缓存 image, GC clear，");
            sb4.append(url);
            preloadLogger4.i(StringBuilderCache.release(sb4));
            LJJLIIIJLLLLLLLZ(bid, url, "image", "gc", false);
            return closeableReference;
        }
        PreloadLogger preloadLogger5 = PreloadLogger.INSTANCE;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("错过内存缓存 image，");
        sb5.append(url);
        preloadLogger5.i(StringBuilderCache.release(sb5));
        LJJLIIIJLLLLLLLZ(bid, url, "image", "", false);
        return closeableReference;
    }

    public static void LJJLIIIJLLLLLLLZ(String str, String str2, String str3, String str4, boolean z) throws JSONException {
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(str, IMonitorReportService.class);
        if (iMonitorReportService != null) {
            ReportInfo reportInfo = new ReportInfo("bdx_resourceloader_fetch", null, null, null, null, Boolean.FALSE, null, null);
            reportInfo.setUrl(str2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("res_url", str2);
            int i = 1;
            jSONObject.put("memory_static", 1);
            if (!z) {
                i = 0;
            }
            jSONObject.put("res_memory", i);
            jSONObject.put("sub_resource_type", str3);
            jSONObject.put("fail_reason", str4);
            reportInfo.setCategory(jSONObject);
            iMonitorReportService.report(reportInfo);
        }
    }
}
