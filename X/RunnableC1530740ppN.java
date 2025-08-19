package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.InternalReporter;
import com.bytedance.forest.model.FetcherType;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.pollyfill.ForestNetAPI;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ppN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1530740ppN implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InternalReporter a;
    public final /* synthetic */ Response b;

    public RunnableC1530740ppN(InternalReporter internalReporter, Response response) {
        this.a = internalReporter;
        this.b = response;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String str;
        boolean z;
        String sourceType;
        boolean z2;
        Comparable comparableValueOf;
        String str2;
        String str3;
        String string;
        Uri uriBuild;
        Request request = this.b.LJIILLIIL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("res_loader_name", "forest");
        linkedHashMap.put("res_loader_version", "3.8.8");
        InternalReporter internalReporter = this.a;
        Response response = this.b;
        internalReporter.getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("res_src", request.getOriginUrl());
        linkedHashMap2.put("gecko_access_key", request.getGeckoModel().getAccessKey());
        linkedHashMap2.put("gecko_channel", request.getGeckoModel().getChannel());
        linkedHashMap2.put("gecko_bundle", request.getGeckoModel().getBundle());
        linkedHashMap2.put("res_version", Long.valueOf(response.getVersion()));
        if (response.isSucceed()) {
            str = "success";
        } else {
            str = "failed";
        }
        linkedHashMap2.put("res_state", str);
        linkedHashMap2.put("gecko_sync_update", Boolean.valueOf(request.getWaitGeckoUpdate()));
        linkedHashMap2.put("cdn_cache_enable", Boolean.valueOf(request.getEnableCDNCache()));
        linkedHashMap2.put("load_to_memory", Boolean.valueOf(request.getLoadToMemory()));
        String strName = request.getScene().name();
        Locale locale = Locale.ENGLISH;
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ENGLISH");
        if (strName != null) {
            String lowerCase = strName.toLowerCase(locale);
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            linkedHashMap2.put("res_scene", lowerCase);
            String strName2 = request.getGeckoSource().name();
            if (strName2 != null) {
                String lowerCase2 = strName2.toLowerCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
                linkedHashMap2.put("gecko_config_from", lowerCase2);
                linkedHashMap2.put("res_trace_id", request.getGroupId());
                linkedHashMap2.put("cold_start_unique_id", InternalReporter.LIZIZ.getValue());
                linkedHashMap2.put("is_async", Boolean.valueOf(request.isASync()));
                if (response.getFrom() == ResourceFrom.MEMORY) {
                    z = true;
                } else {
                    z = false;
                }
                linkedHashMap2.put("is_memory", Boolean.valueOf(z));
                if (z) {
                    sourceType = response.getSourceType(response.getOriginFrom());
                } else {
                    sourceType = response.getSourceType(response.from);
                }
                linkedHashMap2.put("res_from", sourceType);
                String strLIZLLL = response.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "unknown";
                }
                linkedHashMap2.put("res_type", strLIZLLL);
                List<FetcherType> fetcherSequence = request.getFetcherSequence();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(fetcherSequence, 10));
                Iterator<T> it = fetcherSequence.iterator();
                while (it.hasNext()) {
                    String strName3 = ((FetcherType) it.next()).name();
                    Locale locale2 = Locale.ENGLISH;
                    Intrinsics.checkExpressionValueIsNotNull(locale2, "Locale.ENGLISH");
                    if (strName3 != null) {
                        String lowerCase3 = strName3.toLowerCase(locale2);
                        Intrinsics.checkExpressionValueIsNotNull(lowerCase3, "(this as java.lang.String).toLowerCase(locale)");
                        arrayList.add(lowerCase3);
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                }
                linkedHashMap2.put("fetcher_list", arrayList);
                String filePath = response.getFilePath();
                if (filePath != null) {
                    try {
                        linkedHashMap2.put("res_size", Long.valueOf(Long.valueOf(new File(filePath).length()).longValue()));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.for2.InternalReporter", "generateResInfo", "java/lang/Exception", ProfileManager.VERSION);
                        C1530670ppG.LIZ(internalReporter.LIZ.LJI, 6, "ResourceReporter", "get file length error", false, e, null, 40);
                    }
                }
                linkedHashMap2.put("is_preload", Boolean.valueOf(response.LJIILLIIL.isPreload()));
                String str4 = "";
                if (request.getScene() == Scene.LYNX_IMAGE && request.getEnableRequestReuse() && !response.LJIIJJI && !request.isPreload()) {
                    try {
                        ImagePipeline imagePipeline = Fresco.getImagePipeline();
                        if (response.isSucceed()) {
                            uriBuild = new Uri.Builder().scheme("file").authority("").path(response.getFilePath()).build();
                        } else {
                            uriBuild = Uri.parse(request.getOriginUrl());
                        }
                        response.LJIIJJI = imagePipeline.isInBitmapMemoryCache(uriBuild);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.for2.InternalReporter", "generateResInfo", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                linkedHashMap2.put("is_preloaded", Boolean.valueOf(response.LJIIJJI));
                if ((response instanceof C1529640pnb) && ((C1529640pnb) response).LJIL) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                linkedHashMap2.put("is_post_processed", Boolean.valueOf(z2));
                linkedHashMap2.put("is_request_reused", Boolean.valueOf(response.LJIIL));
                linkedHashMap2.put("enable_request_reuse", Boolean.valueOf(response.LJIILLIIL.getEnableRequestReuse()));
                linkedHashMap2.put("has_been_paused", Boolean.valueOf(response.LIZIZ));
                linkedHashMap2.put("is_cdn_cache_negotiation", Boolean.valueOf(response.LJIIZILJ));
                linkedHashMap2.put("is_cdn_redirection", Boolean.valueOf(response.LJIJ));
                ForestNetAPI.HttpResponse httpResponse = response.LJ;
                if (httpResponse != null) {
                    comparableValueOf = Integer.valueOf(httpResponse.LIZ);
                } else {
                    comparableValueOf = "null";
                }
                linkedHashMap2.put("http_code", comparableValueOf);
                linkedHashMap2.put("is_stream_loaded", Boolean.valueOf(response.LJIILIIL));
                linkedHashMap2.put("use_gkfs", Boolean.valueOf(response.LJIILJJIL));
                C1529630pna cacheKey$forest_release = response.LJIILLIIL.getCacheKey$forest_release();
                if (cacheKey$forest_release != null && (string = cacheKey$forest_release.toString()) != null) {
                    str4 = string;
                }
                linkedHashMap2.put("cache_identity", str4);
                InternalReporter internalReporter2 = this.a;
                Response response2 = this.b;
                internalReporter2.getClass();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("net_library_error_code", Integer.valueOf(response2.getErrorInfo().LIZIZ));
                linkedHashMap3.put("http_status_code", Integer.valueOf(response2.getErrorInfo().LIZJ));
                linkedHashMap3.put("res_loader_error_code", Integer.valueOf(response2.getErrorInfo().getErrorCode()));
                linkedHashMap3.put("res_error_msg", response2.getErrorInfo().toString());
                linkedHashMap3.put("gecko_error_code", Integer.valueOf(response2.getErrorInfo().LIZ));
                linkedHashMap3.put("gecko_error_msg", response2.getErrorInfo().LJIIIIZZ);
                linkedHashMap3.put("gecko_library_read_error_code", Integer.valueOf(response2.getErrorInfo().LIZLLL));
                linkedHashMap3.put("gecko_library_read_error_msg", response2.getErrorInfo().LJ);
                linkedHashMap3.put("gecko_cdn_library_read_error_code", Integer.valueOf(response2.getErrorInfo().LJFF));
                linkedHashMap3.put("gecko_cdn_library_read_error_msg", response2.getErrorInfo().LJI);
                linkedHashMap3.put("builtin_error_msg", response2.getErrorInfo().LJIIIZ);
                linkedHashMap3.put("cdn_error_msg", response2.getErrorInfo().LJIIJ);
                linkedHashMap3.put("memory_error", response2.getErrorInfo().LJII);
                InternalReporter internalReporter3 = this.a;
                internalReporter3.getClass();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                linkedHashMap4.put("res_loader_info", linkedHashMap);
                linkedHashMap4.put("res_info", linkedHashMap2);
                linkedHashMap4.put("res_load_perf", internalReporter3.LIZ.LIZLLL);
                linkedHashMap4.put("res_load_error", linkedHashMap3);
                JSONObject jSONObject = new JSONObject(linkedHashMap2);
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                    jSONObject.put((String) entry2.getKey(), entry2.getValue());
                }
                boolean zContains = CollectionsKt__CollectionsKt.listOf((Object[]) new Scene[]{Scene.LYNX_TEMPLATE, Scene.WEB_MAIN_DOCUMENT}).contains(request.getScene());
                JSONObject jSONObject2 = new JSONObject(request.getCustomParams());
                if (!this.b.isSucceed()) {
                    if (zContains) {
                        str3 = "res_loader_error_template";
                    } else {
                        str3 = "res_loader_error";
                    }
                    this.a.LIZ(str3, jSONObject, this.b, jSONObject2, linkedHashMap4, 0);
                }
                if (zContains) {
                    str2 = "res_loader_perf_template";
                } else {
                    str2 = "res_loader_perf";
                }
                this.a.LIZ(str2, jSONObject, this.b, jSONObject2, linkedHashMap4, 1);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }
}
