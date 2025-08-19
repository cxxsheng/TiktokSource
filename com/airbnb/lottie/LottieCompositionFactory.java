package com.airbnb.lottie;

import X.AbstractRunnableC1904130zXc;
import X.C1900130zRA;
import X.C1903790zX4;
import X.C1904000zXP;
import X.C2367371Hf2;
import X.C2367771Hfg;
import X.C2368421Hgj;
import X.InterfaceC1148280fsV;
import X.InterfaceC1903800zX5;
import Y.ACallableS22S1100000_37;
import Y.ACallableS424S0100000_37;
import Y.ACallableS58S0101000_37;
import Y.ACallableS6S1100000_12;
import Y.ACallableS9S2000000_37;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.JsonReader;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class LottieCompositionFactory {
    public static final Map<String, LottieTask<LottieComposition>> taskCache = new ConcurrentHashMap();
    public static boolean sComponentCallbackRegistered = false;
    public static ComponentCallbacks2 sComponentCallback = new ComponentCallbacks2() { // from class: X.0zXN
        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
            LottieCompositionFactory.clearCache();
        }

        @Override // android.content.ComponentCallbacks2
        public final void onTrimMemory(int i) {
            if (i != 5 && i != 10 && i != 40) {
                return;
            }
            LottieCompositionFactory.clearCache();
        }
    };

    public static void clearCache() {
        if (C2368421Hgj.LIZJ.LIZ) {
            taskCache.clear();
            C1904000zXP.LIZIZ.LIZ.evictAll();
        }
    }

    public static String getCurCacheList() {
        StringBuilder sb = new StringBuilder();
        sb.append(C1904000zXP.LIZIZ.LIZ.snapshot().keySet().toString());
        Map<String, LottieTask<LottieComposition>> map = taskCache;
        if (map != null) {
            sb.append(" /---/ ");
            sb.append(map.keySet().toString());
        }
        return sb.toString();
    }

    public static void setMaxCacheSize(int i) {
        C1904000zXP.LIZIZ.LIZ.resize(i);
    }

    public static void checkAndRegisterLowMemoryListener(Context context) {
        if (sComponentCallbackRegistered) {
            return;
        }
        sComponentCallbackRegistered = true;
        if (C2368421Hgj.LIZJ.LJIIIIZZ && context != null) {
            context.getApplicationContext().registerComponentCallbacks(sComponentCallback);
        }
    }

    public static String rawResCacheKey(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rawRes_");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static boolean checkComposition(LottieComposition lottieComposition) {
        if (lottieComposition == null) {
            return false;
        }
        Iterator<Map.Entry<String, LottieImageAsset>> it = lottieComposition.getImages().entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().getBitmap() == null) {
                return false;
            }
        }
        return true;
    }

    public static LottieResult<LottieComposition> fromJsonInputStreamSync(InputStream inputStream, String str) {
        return fromJsonInputStreamSync(inputStream, str, true);
    }

    public static LottieTask<LottieComposition> fromAsset(Context context, String str) {
        return cache(str, new ACallableS22S1100000_37(context.getApplicationContext(), str, 2));
    }

    public static LottieTask<LottieComposition> fromJson(JSONObject jSONObject, String str) {
        return cache(str, new ACallableS22S1100000_37(jSONObject, str, 3));
    }

    public static LottieTask<LottieComposition> fromJsonInputStream(InputStream inputStream, String str) {
        return cache(str, new ACallableS6S1100000_12(inputStream, str, 0));
    }

    public static LottieTask<LottieComposition> fromJsonReader(JsonReader jsonReader, String str) {
        return cache(str, new ACallableS22S1100000_37(jsonReader, str, 4));
    }

    public static LottieTask<LottieComposition> fromJsonString(String str, String str2) {
        return cache(str2, new ACallableS9S2000000_37(str, str2, 0));
    }

    public static LottieResult<LottieComposition> fromJsonStringSync(String str, String str2) {
        return fromJsonReaderSync(new JsonReader(new StringReader(str)), str2);
    }

    public static LottieResult<LottieComposition> fromJsonSync(JSONObject jSONObject, String str) {
        return fromJsonStringSync(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), str);
    }

    public static LottieResult<LottieComposition> fromUrlSync(Context context, String str) {
        return new C1900130zRA(context, str).LIZIZ();
    }

    public static LottieTask<LottieComposition> fromZipStream(ZipInputStream zipInputStream, String str) {
        return cache(str, new ACallableS6S1100000_12(zipInputStream, str, 1));
    }

    public static LottieResult<LottieComposition> fromZipStreamSync(ZipInputStream zipInputStream, String str) {
        try {
            return fromZipStreamSyncInternal(zipInputStream, str);
        } finally {
            C2367371Hf2.LIZJ(zipInputStream);
        }
    }

    public static LottieResult<LottieComposition> fromJsonReaderSync(JsonReader jsonReader, String str) {
        try {
            LottieComposition lottieCompositionLIZ = C2367771Hfg.LIZ(jsonReader);
            C1904000zXP.LIZIZ.LIZIZ(lottieCompositionLIZ, str);
            return new LottieResult<>(lottieCompositionLIZ);
        } catch (Exception e) {
            return new LottieResult<>((Throwable) e);
        }
    }

    public static LottieTask<LottieComposition> fromRawRes(Context context, int i) {
        return cache(rawResCacheKey(i), new ACallableS58S0101000_37(context.getApplicationContext(), i, 0));
    }

    public static LottieTask<LottieComposition> fromUrl(Context context, String str) {
        return new LottieTask<>(new ACallableS424S0100000_37(new C1900130zRA(context, str), 5));
    }

    public static LottieImageAsset findImageAssetForFileName(LottieComposition lottieComposition, String str) {
        for (LottieImageAsset lottieImageAsset : lottieComposition.getImages().values()) {
            if (lottieImageAsset.getFileName().equals(str)) {
                return lottieImageAsset;
            }
        }
        return null;
    }

    public static LottieResult<LottieComposition> fromRawResSync(Context context, int i) {
        String strRawResCacheKey;
        try {
            if (C2368421Hgj.LIZJ.LJIIL) {
                strRawResCacheKey = Integer.toString(i);
            } else {
                strRawResCacheKey = rawResCacheKey(i);
            }
            return fromJsonInputStreamSync(context.getResources().openRawResource(i), strRawResCacheKey);
        } catch (Resources.NotFoundException e) {
            return new LottieResult<>((Throwable) e);
        }
    }

    public static LottieTask<LottieComposition> cache(final String str, Callable<LottieResult<LottieComposition>> callable) {
        if (str != null) {
            LottieComposition lottieCompositionLIZ = C1904000zXP.LIZIZ.LIZ(str);
            if (lottieCompositionLIZ != null) {
                return new LottieTask<>(new ACallableS424S0100000_37(lottieCompositionLIZ, 1));
            }
            if (str != null) {
                Map<String, LottieTask<LottieComposition>> map = taskCache;
                if (map.containsKey(str)) {
                    return map.get(str);
                }
            }
        }
        LottieTask<LottieComposition> lottieTask = new LottieTask<>(callable);
        if (str != null) {
            lottieTask.addListener(new LottieListener<LottieComposition>() { // from class: X.0zXI
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(LottieComposition lottieComposition) {
                    LottieCompositionFactory.taskCache.remove(str);
                }
            });
            lottieTask.addFailureListener(new LottieListener<Throwable>() { // from class: X.0zXJ
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Throwable th) {
                    LottieCompositionFactory.taskCache.remove(str);
                }
            });
            taskCache.put(str, lottieTask);
        }
        return lottieTask;
    }

    public static LottieResult<LottieComposition> fromAssetSync(Context context, String str) {
        String strRelease;
        try {
            if (C2368421Hgj.LIZJ.LJIIL) {
                strRelease = str;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("asset_");
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            }
            if (str.endsWith(".zip")) {
                return fromZipStreamSync(new ZipInputStream(context.getAssets().open(str)), strRelease);
            }
            return fromJsonInputStreamSync(context.getAssets().open(str), strRelease);
        } catch (IOException e) {
            return new LottieResult<>((Throwable) e);
        }
    }

    public static LottieResult<LottieComposition> fromZipStreamSyncInternal(ZipInputStream zipInputStream, String str) throws IOException {
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            LottieComposition value = null;
            while (nextEntry != null) {
                if (nextEntry.getName().contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    value = fromJsonInputStreamSync(zipInputStream, str, false).getValue();
                } else if (nextEntry.getName().contains(".png")) {
                    String[] strArrSplit = nextEntry.getName().split("/");
                    map.put(strArrSplit[strArrSplit.length - 1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (value == null) {
                return new LottieResult<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                LottieImageAsset lottieImageAssetFindImageAssetForFileName = findImageAssetForFileName(value, (String) entry.getKey());
                if (lottieImageAssetFindImageAssetForFileName != null) {
                    if (C2368421Hgj.LIZJ.LIZ) {
                        lottieImageAssetFindImageAssetForFileName.setBitmap(C2367371Hf2.LJFF((Bitmap) entry.getValue(), lottieImageAssetFindImageAssetForFileName.getWidth(), lottieImageAssetFindImageAssetForFileName.getHeight(), lottieImageAssetFindImageAssetForFileName));
                    } else {
                        lottieImageAssetFindImageAssetForFileName.setBitmap((Bitmap) entry.getValue());
                    }
                    lottieImageAssetFindImageAssetForFileName.setFromZip(true);
                }
            }
            for (Map.Entry<String, LottieImageAsset> entry2 : value.getImages().entrySet()) {
                if (entry2.getValue().getBitmap() == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("There is no image for ");
                    sb.append(entry2.getValue().getFileName());
                    return new LottieResult<>((Throwable) new IllegalStateException(StringBuilderCache.release(sb)));
                }
            }
            C1904000zXP.LIZIZ.LIZIZ(value, str);
            return new LottieResult<>(value);
        } catch (IOException e) {
            return new LottieResult<>((Throwable) e);
        }
    }

    public static LottieResult<LottieComposition> fromJsonInputStreamSync(InputStream inputStream, String str, boolean z) {
        try {
            return fromJsonReaderSync(new JsonReader(new InputStreamReader(inputStream)), str);
        } finally {
            if (z) {
                C2367371Hf2.LIZJ(inputStream);
            }
        }
    }

    public static void prepareBitmapForComposition(LottieComposition lottieComposition, InterfaceC1148280fsV interfaceC1148280fsV, InterfaceC1903800zX5 interfaceC1903800zX5) {
        if (lottieComposition.getImages() != null && lottieComposition.getImages().size() != 0) {
            if (lottieComposition.getImages() != null) {
                AtomicInteger atomicInteger = new AtomicInteger(lottieComposition.getImages().size());
                for (Map.Entry<String, LottieImageAsset> entry : lottieComposition.getImages().entrySet()) {
                    if (interfaceC1148280fsV != null) {
                        LottieImageAsset value = entry.getValue();
                        if ("%s".equals(value.getFileName())) {
                            lottieComposition.setNeedPolyfill(true);
                            if (atomicInteger.decrementAndGet() == 0) {
                                lottieComposition.setBitmapReady(true);
                                interfaceC1903800zX5.LIZIZ(lottieComposition);
                            }
                        } else {
                            interfaceC1148280fsV.fetchBitmapAsync(value, new C1903790zX4(value, atomicInteger, lottieComposition, interfaceC1903800zX5));
                        }
                    }
                }
                return;
            }
            return;
        }
        lottieComposition.setBitmapReady(true);
        interfaceC1903800zX5.LIZIZ(lottieComposition);
    }

    public static void fromJsonFileAsync(final String str, final String str2, final InterfaceC1148280fsV interfaceC1148280fsV, final InterfaceC1903800zX5 interfaceC1903800zX5) {
        LottieComposition lottieCompositionLIZ = C1904000zXP.LIZIZ.LIZ(str2);
        if (checkComposition(lottieCompositionLIZ)) {
            interfaceC1903800zX5.LIZIZ(lottieCompositionLIZ);
        } else {
            LottieTask.EXECUTOR.execute(new AbstractRunnableC1904130zXc(interfaceC1148280fsV, interfaceC1903800zX5) { // from class: X.0zXb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str3 = str;
                    String str4 = str2;
                    InterfaceC1148280fsV interfaceC1148280fsV2 = this.c;
                    if (interfaceC1148280fsV2 == null) {
                        interfaceC1148280fsV2 = this.a.get();
                    }
                    InterfaceC1903800zX5 interfaceC1903800zX52 = this.d;
                    if (interfaceC1903800zX52 == null) {
                        interfaceC1903800zX52 = this.b.get();
                    }
                    LottieCompositionFactory.fromJsonFileAsyncInternal(str3, str4, interfaceC1148280fsV2, interfaceC1903800zX52);
                }
            });
        }
    }

    public static void fromJsonStringAsync(final String str, final String str2, final InterfaceC1148280fsV interfaceC1148280fsV, final InterfaceC1903800zX5 interfaceC1903800zX5) {
        LottieComposition lottieCompositionLIZ = C1904000zXP.LIZIZ.LIZ(str2);
        if (checkComposition(lottieCompositionLIZ)) {
            interfaceC1903800zX5.LIZIZ(lottieCompositionLIZ);
        } else {
            LottieTask.EXECUTOR.execute(new AbstractRunnableC1904130zXc(interfaceC1148280fsV, interfaceC1903800zX5) { // from class: X.0zXe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str3 = str;
                    String str4 = str2;
                    InterfaceC1148280fsV interfaceC1148280fsV2 = this.c;
                    if (interfaceC1148280fsV2 == null) {
                        interfaceC1148280fsV2 = this.a.get();
                    }
                    InterfaceC1903800zX5 interfaceC1903800zX52 = this.d;
                    if (interfaceC1903800zX52 == null) {
                        interfaceC1903800zX52 = this.b.get();
                    }
                    LottieCompositionFactory.fromJsonStringAsyncInternal(str3, str4, interfaceC1148280fsV2, interfaceC1903800zX52);
                }
            });
        }
    }

    public static void fromJsonStringAsyncInternal(String str, final String str2, InterfaceC1148280fsV interfaceC1148280fsV, final InterfaceC1903800zX5 interfaceC1903800zX5) {
        if (interfaceC1148280fsV != null && interfaceC1903800zX5 != null) {
            try {
                prepareBitmapForComposition(C2367771Hfg.LIZ(new JsonReader(new StringReader(str))), interfaceC1148280fsV, new InterfaceC1903800zX5() { // from class: X.0zXM
                    @Override // X.InterfaceC1903800zX5
                    public final void LIZ(String str3) {
                        interfaceC1903800zX5.LIZ(str3);
                    }

                    @Override // X.InterfaceC1903800zX5
                    public final void LIZIZ(LottieComposition lottieComposition) {
                        C1904000zXP.LIZIZ.LIZIZ(lottieComposition, str2);
                        interfaceC1903800zX5.LIZIZ(lottieComposition);
                    }
                });
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    public static void fromJsonFileAsyncInternal(String str, final String str2, InterfaceC1148280fsV interfaceC1148280fsV, final InterfaceC1903800zX5 interfaceC1903800zX5) {
        if (interfaceC1148280fsV != null && interfaceC1903800zX5 != null) {
            try {
                LottieResult<LottieComposition> lottieResultFromJsonInputStreamSync = fromJsonInputStreamSync(new FileInputStream(new File(str)), str2, true);
                LottieComposition value = lottieResultFromJsonInputStreamSync.getValue();
                if (value == null) {
                    String strRelease = "fromJsonFileAsyncInternal Unable to parse composition and composition is null.";
                    if (lottieResultFromJsonInputStreamSync.getException() != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fromJsonFileAsyncInternal Unable to parse composition and composition is null.");
                        sb.append(" exception is: ");
                        sb.append(lottieResultFromJsonInputStreamSync.getException());
                        strRelease = StringBuilderCache.release(sb);
                    }
                    interfaceC1903800zX5.LIZ(strRelease);
                    return;
                }
                prepareBitmapForComposition(value, interfaceC1148280fsV, new InterfaceC1903800zX5() { // from class: X.0zXK
                    @Override // X.InterfaceC1903800zX5
                    public final void LIZ(String str3) {
                        interfaceC1903800zX5.LIZ(str3);
                    }

                    @Override // X.InterfaceC1903800zX5
                    public final void LIZIZ(LottieComposition lottieComposition) {
                        C1904000zXP.LIZIZ.LIZIZ(lottieComposition, str2);
                        interfaceC1903800zX5.LIZIZ(lottieComposition);
                    }
                });
            } catch (Exception e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fromJsonFileAsyncInternal Unable to parse composition. Error msg is ");
                sb2.append(e);
                interfaceC1903800zX5.LIZ(StringBuilderCache.release(sb2));
            }
        }
    }

    public static void fromJsonAssetAsync(final Context context, final String str, final String str2, final InterfaceC1148280fsV interfaceC1148280fsV, final InterfaceC1903800zX5 interfaceC1903800zX5) {
        LottieComposition lottieCompositionLIZ = C1904000zXP.LIZIZ.LIZ(str2);
        if (checkComposition(lottieCompositionLIZ)) {
            interfaceC1903800zX5.LIZIZ(lottieCompositionLIZ);
        } else {
            LottieTask.EXECUTOR.execute(new AbstractRunnableC1904130zXc(context, interfaceC1148280fsV, interfaceC1903800zX5) { // from class: X.0zXd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    WeakReference<Context> weakReference = this.e;
                    String str3 = str;
                    String str4 = str2;
                    InterfaceC1148280fsV interfaceC1148280fsV2 = this.c;
                    if (interfaceC1148280fsV2 == null) {
                        interfaceC1148280fsV2 = this.a.get();
                    }
                    InterfaceC1903800zX5 interfaceC1903800zX52 = this.d;
                    if (interfaceC1903800zX52 == null) {
                        interfaceC1903800zX52 = this.b.get();
                    }
                    LottieCompositionFactory.fromJsonAssetAsyncInternal(weakReference, str3, str4, interfaceC1148280fsV2, interfaceC1903800zX52);
                }
            });
        }
    }

    public static void fromJsonAssetAsyncInternal(WeakReference<Context> weakReference, String str, final String str2, InterfaceC1148280fsV interfaceC1148280fsV, final InterfaceC1903800zX5 interfaceC1903800zX5) {
        Context context = weakReference.get();
        if (context != null && interfaceC1148280fsV != null && interfaceC1903800zX5 != null) {
            try {
                LottieResult<LottieComposition> lottieResultFromAssetSync = fromAssetSync(context, str);
                LottieComposition value = lottieResultFromAssetSync.getValue();
                if (value == null) {
                    String strRelease = "fromJsonAssetSyncInternal Unable to parse composition and composition is null.";
                    if (lottieResultFromAssetSync.getException() != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fromJsonAssetSyncInternal Unable to parse composition and composition is null.");
                        sb.append("exception is: ");
                        sb.append(lottieResultFromAssetSync.getException());
                        strRelease = StringBuilderCache.release(sb);
                    }
                    interfaceC1903800zX5.LIZ(strRelease);
                    return;
                }
                prepareBitmapForComposition(value, interfaceC1148280fsV, new InterfaceC1903800zX5() { // from class: X.0zXL
                    @Override // X.InterfaceC1903800zX5
                    public final void LIZ(String str3) {
                        interfaceC1903800zX5.LIZ(str3);
                    }

                    @Override // X.InterfaceC1903800zX5
                    public final void LIZIZ(LottieComposition lottieComposition) {
                        C1904000zXP.LIZIZ.LIZIZ(lottieComposition, str2);
                        interfaceC1903800zX5.LIZIZ(lottieComposition);
                    }
                });
            } catch (Exception e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("load composition failed from asset. ");
                sb2.append(e.getMessage());
                interfaceC1903800zX5.LIZ(StringBuilderCache.release(sb2));
            }
        }
    }
}
