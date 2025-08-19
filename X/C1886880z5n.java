package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.image.IECImageOptService;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.logging.FLog;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.request.ImageRequest;
import com.optimize.statistics.FrescoMonitor;
import com.optimize.statistics.IMonitorHookV2;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECImageMultiSizeReuseAB;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECImageRenderMonitorAB;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0z5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1886880z5n extends C1883800z0p {
    public static boolean LIZ = false;
    public static boolean LIZIZ = false;
    public static int LIZJ = 50;
    public static final HashMap<ImageRequest, Long> LIZLLL = new HashMap<>();
    public static final SparseArray<Long> LJ = new SparseArray<>();
    public static boolean LJFF = false;

    public static void LIZJ() {
        try {
            if (LJFF) {
                LJ.clear();
            } else {
                LIZLLL.clear();
            }
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearHashMap mImageLoadDurationMap clear failed! t = ");
            sb.append(th);
            FLog.d("UserSenceListener", StringBuilderCache.release(sb));
        }
    }

    @Override // X.C1883800z0p, com.facebook.drawee.controller.BaseControllerListener
    public final void onRelease(String str, ImageRequest imageRequest) {
        try {
            if (!LJFF) {
                LIZLLL.remove(imageRequest);
            } else if (imageRequest != null) {
                LJ.remove(imageRequest.hashCode());
            }
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRelease mImageLoadDurationMap put element failed! t = ");
            sb.append(th);
            FLog.d("UserSenceListener", StringBuilderCache.release(sb));
        }
    }

    public static void LIZIZ(String str, JSONObject jSONObject) throws JSONException {
        Map map;
        List<IMonitorHookV2> list = FrescoMonitor.LJ;
        synchronized (list) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Pair<Boolean, Map<String, Object>> pairOnMonitorCompleted = ((IMonitorHookV2) it.next()).onMonitorCompleted(null, null, null, jSONObject, true, false);
                if (pairOnMonitorCompleted != null && (map = (Map) pairOnMonitorCompleted.second) != null) {
                    try {
                        for (String str2 : map.keySet()) {
                            jSONObject.put(str2, map.get(str2));
                        }
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        if (TextUtils.isEmpty(jSONObject.optString("biz_tag"))) {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("biz_tag");
            if (TextUtils.isEmpty(queryParameter)) {
                queryParameter = uri.getQueryParameter("from");
            }
            if (queryParameter != null) {
                try {
                    jSONObject.put("biz_tag", queryParameter);
                } catch (JSONException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    @Override // X.C1883800z0p, com.facebook.drawee.controller.BaseControllerListener
    public final void onControllerStart(ImageRequest imageRequest, long j) {
        try {
            if (LJFF) {
                if (LIZIZ) {
                    SparseArray<Long> sparseArray = LJ;
                    if (sparseArray.size() > LIZJ) {
                        sparseArray.clear();
                    }
                }
                if (imageRequest != null) {
                    LJ.put(imageRequest.hashCode(), Long.valueOf(j));
                    return;
                }
                return;
            }
            if (LIZIZ) {
                HashMap<ImageRequest, Long> map = LIZLLL;
                if (map.size() > LIZJ) {
                    map.clear();
                }
            }
            LIZLLL.put(imageRequest, Long.valueOf(j));
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onControllerStart mImageLoadDurationMap put element failed! t = ");
            sb.append(th);
            FLog.d("UserSenceListener", StringBuilderCache.release(sb));
        }
    }

    @Override // X.C1883800z0p, com.facebook.drawee.controller.BaseControllerListener
    public final void onFailure(String str, ImageRequest imageRequest, Throwable th) {
        try {
            if (!LJFF) {
                LIZLLL.remove(imageRequest);
            } else if (imageRequest != null) {
                LJ.remove(imageRequest.hashCode());
            }
        } catch (Throwable th2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFailure mImageLoadDurationMap put element failed! t = ");
            sb.append(th2);
            FLog.d("UserSenceListener", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c1 A[Catch: all -> 0x01d1, TryCatch #0 {all -> 0x01d1, blocks: (B:91:0x01bd, B:93:0x01c1, B:95:0x01cb), top: B:101:0x01bd }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01cb A[Catch: all -> 0x01d1, TryCatch #0 {all -> 0x01d1, blocks: (B:91:0x01bd, B:93:0x01c1, B:95:0x01cb), top: B:101:0x01bd }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.Object r20, com.facebook.imagepipeline.request.ImageRequest r21, final java.util.Map r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1886880z5n.LIZLLL(java.lang.Object, com.facebook.imagepipeline.request.ImageRequest, java.util.Map):void");
    }

    @Override // X.C1883800z0p, com.facebook.drawee.controller.BaseControllerListener
    public void onFinalImageSet(String str, Object obj, Animatable animatable, ImageRequest imageRequest, Map map) throws JSONException {
        Uri sourceUri;
        String string;
        IECImageOptService iECImageOptService;
        try {
            if ((((Boolean) ECImageRenderMonitorAB.LIZ.getValue()).booleanValue() || ((Boolean) ECImageMultiSizeReuseAB.LIZ.getValue()).booleanValue()) && imageRequest != null && (sourceUri = imageRequest.getSourceUri()) != null && (string = sourceUri.toString()) != null && StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "from_ec_image_loaded=1", false, 2, (Object) null) && (iECImageOptService = (IECImageOptService) ServiceManager.get().getService(IECImageOptService.class)) != null) {
                iECImageOptService.onFinalImageSet(str, obj, animatable, imageRequest, map);
            }
        } finally {
            LIZLLL(obj, imageRequest, map);
        }
    }

    public static void LJ(int i, int i2, Map map, int i3, ImageFormat imageFormat, String str, boolean z, int i4, int i5, C1141340fhJ c1141340fhJ) throws JSONException {
        String name;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("view_width", i);
            jSONObject.put("view_height", i2);
            jSONObject.put("image_width", map.get("drawableWidth"));
            jSONObject.put("image_height", map.get("drawableHeight"));
            jSONObject.put("duration", i3);
            jSONObject.put("from", i5);
            if (imageFormat == null) {
                name = "undefined";
            } else {
                name = imageFormat.getName();
            }
            jSONObject.put("image_type", name);
            jSONObject.put("image_sdk_version", "1.21.3");
            jSONObject.put("log_type", "image_sensible_monitor");
            jSONObject.put("image_count", i4);
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("uri", str);
            jSONObject.put("scene_tag", map.get("scene_tag"));
            try {
                LIZIZ(str, jSONObject);
            } catch (RuntimeException e) {
                FLog.e("UserSenceListener", "RuntimeException error is: ", e);
            }
            Context context = c1141340fhJ.getView().getContext();
            if (context instanceof Activity) {
                jSONObject.put("page_tag", context.getClass().getSimpleName());
            }
            int i6 = 1;
            jSONObject.put("exception_tag", 1);
            if (i5 != 2 && i5 != 1 && i5 != 3) {
                i6 = 0;
            }
            jSONObject.put("hit_cache", i6);
            if (i5 == -1) {
                i5 = 0;
            }
            jSONObject.put("hit_type", i5);
        } catch (JSONException unused) {
            FLog.w("UserSenceListener", "JSONException in FrescoControllerListener");
        }
        if (C1889150z9S.isOptSensibleMonitor() || z) {
            Iterator it = ((ArrayList) FrescoMonitor.LIZJ).iterator();
            while (it.hasNext()) {
                InterfaceC1886820z5h interfaceC1886820z5h = (InterfaceC1886820z5h) it.next();
                if (interfaceC1886820z5h != null) {
                    interfaceC1886820z5h.LIZ(jSONObject);
                }
            }
            MonitorUtils.monitorCommonLog("image_sensible_monitor", jSONObject);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("User sence tracking upload successful, content: ");
            sb.append(jSONObject);
            FLog.d("UserSenceListener", StringBuilderCache.release(sb));
        }
    }
}
