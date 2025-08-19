package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateBundle;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pbG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521990pbG {
    public static final ConcurrentHashMap<String, TemplateBundle> LIZ = new ConcurrentHashMap<>();

    public static void LIZIZ(int i, String str) {
        Context applicationContext;
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null && (applicationContext = iHostContextDepend.getApplicationContext()) != null) {
            C1519420pX7 c1519420pX7 = new C1519420pX7("loki_template_reuse_status", applicationContext);
            c1519420pX7.LIZ(Integer.valueOf(i), "cache_size");
            c1519420pX7.LIZ(String.valueOf(str), "cur_url");
            c1519420pX7.LIZJ();
        }
    }

    public static Pair LIZ(String str, byte[] bArr) {
        String str2;
        Uri uri;
        if (str == null) {
            return null;
        }
        try {
            uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "uri");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_lynx.tem.TemplateBundleManager", "generateCacheKey", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (uri.isHierarchical()) {
            String strLIZIZ = C5786027h.LIZIZ(uri);
            String queryParameter = uri.getQueryParameter("channel");
            String queryParameter2 = uri.getQueryParameter("bundle");
            if (queryParameter == null || queryParameter.length() == 0 || queryParameter2 == null || queryParameter2.length() == 0) {
                Pair pairLIZ = C5786027h.LIZ(strLIZIZ);
                if (pairLIZ != null) {
                    queryParameter = (String) pairLIZ.getFirst();
                    queryParameter2 = (String) pairLIZ.getSecond();
                } else {
                    queryParameter = null;
                    queryParameter2 = null;
                }
            }
            LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
            if (loaderUtils.isNotNullOrEmpty(queryParameter) && loaderUtils.isNotNullOrEmpty(queryParameter2)) {
                str2 = queryParameter + '-' + queryParameter2;
                if (str2 == null) {
                }
            } else {
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
            str2 = str;
        } else {
            str2 = str;
        }
        ConcurrentHashMap<String, TemplateBundle> concurrentHashMap = LIZ;
        if (concurrentHashMap.containsKey(str2)) {
            Lazy lazy = LokiLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("template bundle already exist, url = ");
            sb.append(str);
            LokiLogger.LIZ("TemplateBundleManager", StringBuilderCache.release(sb));
            LIZIZ(concurrentHashMap.size(), str);
            return TuplesKt.to(concurrentHashMap.get(str2), Boolean.TRUE);
        }
        if (bArr == null) {
            return null;
        }
        TemplateBundle bundle = TemplateBundle.fromTemplate(bArr);
        Intrinsics.checkNotNullExpressionValue(bundle, "bundle");
        if (bundle.isValid()) {
            Lazy lazy2 = LokiLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("put template bundle, url = ");
            sb2.append(str);
            LokiLogger.LIZ("TemplateBundleManager", StringBuilderCache.release(sb2));
            concurrentHashMap.put(str2, bundle);
            LIZIZ(concurrentHashMap.size(), str);
            return TuplesKt.to(bundle, Boolean.FALSE);
        }
        Lazy lazy3 = LokiLogger.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("put template bundle fail, url = ");
        sb3.append(str);
        LokiLogger.LIZ("TemplateBundleManager", StringBuilderCache.release(sb3));
        return null;
    }
}
