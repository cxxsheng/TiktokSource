package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.facebook.cache.common.CacheKey;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.request.ImageRequest;
import com.optimize.statistics.FrescoMonitor;
import com.optimize.statistics.ImageTraceListener;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2ImgPrfMonitorExp;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0z5g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886810z5g implements InterfaceC1886820z5h, ImageTraceListener {
    public static final HashSet<InterfaceC1230340i0r> LIZ;

    @Override // com.optimize.statistics.ImageTraceListener
    public final void imageNetCallBack(long j, long j2, String str, HttpRequestInfo httpRequestInfo, Throwable th, JSONObject jSONObject) {
    }

    static {
        C1886810z5g c1886810z5g = new C1886810z5g();
        LIZ = new HashSet<>();
        ((ArrayList) FrescoMonitor.LIZJ).add(c1886810z5g);
        FrescoMonitor.LIZ(c1886810z5g);
    }

    public static CacheKey LIZIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        ImageRequest imageRequestFromUri = ImageRequest.fromUri(url);
        Intrinsics.checkNotNullExpressionValue(imageRequestFromUri, "fromUri(...)");
        CacheKey encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(imageRequestFromUri, null);
        Intrinsics.checkNotNullExpressionValue(encodedCacheKey, "getEncodedCacheKey(...)");
        return encodedCacheKey;
    }

    public static Map LJ(String str) {
        CacheKey cacheKeyLIZIZ = LIZIZ(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<InterfaceC1230340i0r> it = LIZ.iterator();
        while (it.hasNext()) {
            linkedHashMap.putAll(it.next().LJIIIZ(cacheKeyLIZIZ));
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1886820z5h
    public final void LIZ(JSONObject jSONObject) throws JSONException {
        String str;
        String str2;
        try {
            Object objOpt = jSONObject.opt("scene_tag");
            if (objOpt instanceof String) {
                str = (String) objOpt;
            } else {
                str = null;
            }
            if (!C2ImgPrfMonitorExp.LIZ(str)) {
                return;
            }
            Object objOpt2 = jSONObject.opt("uri");
            if ((objOpt2 instanceof String) && (str2 = (String) objOpt2) != null) {
                Map mapLJ = LJ(str2);
                if (!mapLJ.isEmpty()) {
                    for (Map.Entry entry : ((LinkedHashMap) mapLJ).entrySet()) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("c2_img_sensible_monitor", jSONObject, "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.monitor.C2ImgMonitor", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.monitor.C2ImgMonitor", "onSensibleCallback", "(Lorg/json/JSONObject;)V", "0");
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.mon.C2ImgMonitor", "onSensibleCallback", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static JSONObject LIZJ(JSONObject jSONObject, boolean z) throws JSONException {
        Object objOpt;
        String str;
        String string;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        Number number;
        int iIntValue;
        Number number2;
        long jLongValue;
        List listSplit$default;
        Object objCreateFailure;
        boolean z2;
        long j;
        Object objOpt2;
        JSONObject jSONObject4 = new JSONObject();
        Object obj = null;
        if (jSONObject != null) {
            try {
                objOpt = jSONObject.opt("uri");
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.mon.C2ImgMonitor", "generateSDKInfo", "java/lang/Exception", ProfileManager.VERSION);
                return jSONObject4;
            }
        } else {
            objOpt = null;
        }
        try {
        } catch (Exception e2) {
            e = e2;
        }
        if (!(objOpt instanceof String)) {
            return jSONObject4;
        }
        Object objOpt3 = jSONObject.opt("scene_tag");
        if (objOpt3 instanceof String) {
            str = (String) objOpt3;
        } else {
            str = null;
        }
        Object objOpt4 = jSONObject.opt("applied_image_size");
        if (objOpt4 != null) {
            string = objOpt4.toString();
        } else {
            string = null;
        }
        Object objOpt5 = jSONObject.opt("net_timing_detail");
        if (objOpt5 instanceof JSONObject) {
            jSONObject2 = (JSONObject) objOpt5;
        } else {
            jSONObject2 = null;
        }
        Object objOpt6 = jSONObject.opt("image_monitor_data");
        if (objOpt6 instanceof JSONObject) {
            jSONObject3 = (JSONObject) objOpt6;
        } else {
            jSONObject3 = null;
        }
        boolean zOptBoolean = jSONObject.optBoolean("is_request_network");
        if (str == null) {
            str = "";
        }
        jSONObject4.put("scene_tag", str);
        jSONObject4.put("host", Uri.parse((String) objOpt).getHost());
        Object objOpt7 = jSONObject.opt("hit_cdn_cache");
        if (objOpt7 != null) {
            jSONObject4.put("hit_cdn_cache", objOpt7);
        }
        jSONObject4.put("image_type", jSONObject.opt("image_type"));
        jSONObject4.put("is_success", z);
        if (jSONObject2 != null && (objOpt2 = jSONObject2.opt("timing_isSocketReused")) != null) {
            if (!(objOpt2 instanceof Boolean)) {
                objOpt2 = null;
            }
            if (objOpt2 != null) {
                jSONObject4.put("socket_reused", objOpt2);
            }
        }
        jSONObject4.put("is_request_network", zOptBoolean);
        if (!z) {
            jSONObject4.put("err_code", jSONObject.opt("err_code"));
            jSONObject4.put("err_desc", jSONObject.opt("err_desc"));
        }
        if (z) {
            Object objOpt8 = jSONObject.opt("duration");
            if (objOpt8 instanceof Number) {
                number = (Number) objOpt8;
            } else {
                number = null;
            }
            if (number == null) {
                iIntValue = -1;
            } else {
                iIntValue = number.intValue();
            }
            jSONObject4.put("sdk_duration", iIntValue);
            Object objOpt9 = jSONObject.opt("queue_duration");
            if (objOpt9 == null) {
                objOpt9 = -1;
            }
            jSONObject4.put("queue_duration", objOpt9);
            Object objOpt10 = jSONObject.opt("download_duration");
            if (objOpt10 == null) {
                objOpt10 = -1;
            }
            jSONObject4.put("download_duration", objOpt10);
            Object objOpt11 = jSONObject.opt("decode_duration");
            if (objOpt11 == null) {
                objOpt11 = -1;
            }
            jSONObject4.put("decode_duration", objOpt11);
            jSONObject4.put("network_quality", jSONObject.opt("network_quality"));
            if (jSONObject2 != null) {
                Object objOpt12 = jSONObject2.opt("timing_dns");
                if (objOpt12 != null) {
                    if (!(objOpt12 instanceof Number)) {
                        objOpt12 = null;
                    }
                    if (objOpt12 != null) {
                        jSONObject4.put("net_dns_duration", objOpt12);
                    }
                }
                Object objOpt13 = jSONObject2.opt("timing_connect");
                if (objOpt13 != null) {
                    if (!(objOpt13 instanceof Number)) {
                        objOpt13 = null;
                    }
                    if (objOpt13 != null) {
                        jSONObject4.put("net_connect_duration", objOpt13);
                    }
                }
                Object objOpt14 = jSONObject2.opt("timing_ssl");
                if (objOpt14 != null) {
                    if (!(objOpt14 instanceof Number)) {
                        objOpt14 = null;
                    }
                    if (objOpt14 != null) {
                        jSONObject4.put("net_ssl_duration", objOpt14);
                    }
                }
                Object objOpt15 = jSONObject2.opt("timing_send");
                if (objOpt15 != null) {
                    if (!(objOpt15 instanceof Number)) {
                        objOpt15 = null;
                    }
                    if (objOpt15 != null) {
                        jSONObject4.put("net_send_duration", objOpt15);
                    }
                }
                Object objOpt16 = jSONObject2.opt("timing_wait");
                if (objOpt16 != null) {
                    if (!(objOpt16 instanceof Number)) {
                        objOpt16 = null;
                    }
                    if (objOpt16 != null) {
                        jSONObject4.put("net_wait_duration", objOpt16);
                    }
                }
                Object objOpt17 = jSONObject2.opt("timing_receive");
                if (objOpt17 != null) {
                    if (!(objOpt17 instanceof Number)) {
                        objOpt17 = null;
                    }
                    if (objOpt17 != null) {
                        jSONObject4.put("net_receive_duration", objOpt17);
                    }
                }
            }
            if (jSONObject3 != null) {
                LIZLLL("BitmapMemoryCacheGetProducer", jSONObject3, jSONObject4);
                LIZLLL("BackgroundThreadHandoffProducer", jSONObject3, jSONObject4);
                LIZLLL("BitmapMemoryCacheProducer", jSONObject3, jSONObject4);
                LIZLLL("EncodedMemoryCacheProducer", jSONObject3, jSONObject4);
                LIZLLL("DiskCacheProducer", jSONObject3, jSONObject4);
                LIZLLL("NetworkFetchProducer", jSONObject3, jSONObject4);
                LIZLLL("DiskCacheWriteProducer", jSONObject3, jSONObject4);
                LIZLLL("DecodeProducer", jSONObject3, jSONObject4);
            }
            Object objOpt18 = jSONObject.opt("file_size");
            if (objOpt18 instanceof Number) {
                number2 = (Number) objOpt18;
            } else {
                number2 = null;
            }
            if (number2 == null) {
                jLongValue = -1;
            } else {
                jLongValue = number2.longValue();
            }
            jSONObject4.put("file_size", jLongValue);
            if (string != null) {
                try {
                    try {
                        listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"x"}, true, 0, 4, (Object) null);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2p.im.new8.mon.C2ImgMonitor", "generateSDKInfo", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                } catch (Exception e3) {
                    e = e3;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.mon.C2ImgMonitor", "generateSDKInfo", "java/lang/Exception", ProfileManager.VERSION);
                    return jSONObject4;
                }
            } else {
                listSplit$default = null;
            }
            if (listSplit$default != null && listSplit$default.size() == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                j = 0;
            } else {
                j = Long.parseLong((String) listSplit$default.get(0));
            }
            objCreateFailure = Long.valueOf(j);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            jSONObject4.put("image_width", (Long) obj);
            return jSONObject4;
        }
        return jSONObject4;
    }

    public static final void LIZLLL(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Object objOpt = jSONObject.opt(str);
        if (objOpt != null && (objOpt instanceof JSONObject)) {
            JSONObject jSONObject3 = (JSONObject) objOpt;
            Object objOpt2 = jSONObject3.opt("producer_start");
            Object objOpt3 = jSONObject3.opt("producer_end");
            if ((objOpt2 instanceof Number) && (objOpt3 instanceof Number)) {
                jSONObject2.put(str, ((Number) objOpt3).longValue() - ((Number) objOpt2).longValue());
            }
        }
    }

    @Override // com.optimize.statistics.ImageTraceListener
    public final void onImageLoaded(boolean z, String str, JSONObject jSONObject) throws JSONException {
        String str2;
        String str3;
        if (jSONObject != null) {
            try {
                Object objOpt = jSONObject.opt("scene_tag");
                if (objOpt instanceof String) {
                    str2 = (String) objOpt;
                } else {
                    str2 = null;
                }
                if (!C2ImgPrfMonitorExp.LIZ(str2)) {
                    return;
                }
                Object objOpt2 = jSONObject.opt("uri");
                if ((objOpt2 instanceof String) && (str3 = (String) objOpt2) != null) {
                    Map mapLJ = LJ(str3);
                    if (!mapLJ.isEmpty()) {
                        JSONObject jSONObjectLIZJ = LIZJ(jSONObject, z);
                        for (Map.Entry entry : ((LinkedHashMap) mapLJ).entrySet()) {
                            jSONObjectLIZJ.put((String) entry.getKey(), entry.getValue());
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("c2_img_net_monitor", jSONObjectLIZJ, "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.monitor.C2ImgMonitor", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.monitor.C2ImgMonitor", "onImageLoaded", "(ZLjava/lang/String;Lorg/json/JSONObject;)V", "0");
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.mon.C2ImgMonitor", "oimloa2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
