package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchPrefetchImageExperiment;
import com.ss.android.ugc.aweme.search.mob.SearchPreloadResourceEvent;
import com.ss.android.ugc.aweme.search.model.ISearchPrefetchResource;
import com.ss.android.ugc.aweme.search.model.SearchPrefetchResource;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0YmC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888250YmC {
    public static final ConcurrentHashMap<String, WeakReference<DataSource<?>>> LIZ = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<String> LIZIZ = new CopyOnWriteArrayList<>();

    @JvmStatic
    public static final String LIZLLL(Object obj) {
        return C0YYD.LIZ(obj);
    }

    @JvmStatic
    public static final void LIZ(String str, List list, boolean z) {
        Integer numValueOf;
        if (!z) {
            C1181120gjT.LIZ("ImagePreloadHelper", "[handlePreloadResourceFromZero] exp disable.");
            return;
        }
        int iLIZ = SearchPrefetchImageExperiment.LIZ();
        if (iLIZ > 0 && list != null) {
            int size = list.size();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[handlePreloadResourceFromZero] listSize:");
            sb.append(size);
            C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb));
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(size, iLIZ);
            for (int i = 0; i < iCoerceAtMost; i++) {
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, i);
                if (orNull instanceof ISearchPrefetchResource) {
                    LIZIZ((ISearchPrefetchResource) orNull, LIZLLL(orNull), str, "first_screen");
                }
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[handlePreloadResourceFromZero] return. model:");
        if (list != null) {
            numValueOf = Integer.valueOf(list.hashCode());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(" exp:");
        sb2.append(iLIZ);
        C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb2));
    }

    public static void LIZIZ(ISearchPrefetchResource iSearchPrefetchResource, final String str, final String str2, final String str3) {
        SearchPrefetchResource prefetchResource;
        List<SearchPrefetchResource.PrefetchImageItem> prefetchImage;
        final String str4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[handlePreloadResourceInner] r:");
        Integer numValueOf = null;
        if (iSearchPrefetchResource != null) {
            numValueOf = Integer.valueOf(iSearchPrefetchResource.hashCode());
        }
        sb.append(numValueOf);
        sb.append(" model2prefetch:");
        sb.append(str);
        C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb));
        if (iSearchPrefetchResource != null && (prefetchResource = iSearchPrefetchResource.getPrefetchResource()) != null && (prefetchImage = prefetchResource.getPrefetchImage()) != null) {
            Iterator<T> it = prefetchImage.iterator();
            while (it.hasNext()) {
                List<String> urlList = ((SearchPrefetchResource.PrefetchImageItem) it.next()).getUrlList();
                if (urlList != null && (str4 = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) != null && str4.length() != 0) {
                    if (SearchIterationCodeSettings.LIZIZ("fix_image_prefetch_anr")) {
                        C1181120gjT.LIZLLL("ImagePreloadHelper", "[handlePreloadResourceInner] fixImagePrefetchANRDisable");
                        LIZJ(str4, str, str2, str3);
                    } else {
                        TTExecutors.getIOThreadPool().submit(new Runnable() { // from class: X.0YgK
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C888250YmC.LIZJ(str4, str, str2, str3);
                            }
                        });
                    }
                }
            }
        }
    }

    @JvmStatic
    public static final void LIZJ(final String str, final String modelStr, final String str2, final String str3) {
        boolean z;
        DataSource<Void> dataSourcePrefetchToDiskCache;
        Intrinsics.checkNotNullParameter(modelStr, "modelStr");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[prefetchToBitmapCache] illegalUrl:");
            sb.append(str);
            C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[prefetchToBitmapCache] ");
        sb2.append(modelStr);
        C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb2));
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        if (C210800kp.LIZ) {
            imageRequestBuilderNewBuilderWithSource.setRotationOptions(RotationOptions.autoRotate());
        }
        if (C146800aV.LIZ) {
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
            imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
            imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
            imageDecodeOptionsBuilder.setDecodeAllFrames(false);
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
        }
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[prefetchToBitmapCache], cacheKey: ");
        sb3.append((Object) null);
        sb3.append(", url: ");
        sb3.append(str);
        C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb3));
        if (!C147000aX.LIZ) {
            if (Fresco.getImagePipeline().isInBitmapMemoryCache(imageRequestBuild)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[prefetchToBitmapCache] is in memory url:");
                sb4.append(str);
                sb4.append(", return");
                C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb4));
                SearchPreloadResourceEvent searchPreloadResourceEvent = new SearchPreloadResourceEvent();
                searchPreloadResourceEvent.LJJI("status", "isInMemory");
                searchPreloadResourceEvent.LJJI("preload_type", str3);
                searchPreloadResourceEvent.LJJZZI(str2);
                searchPreloadResourceEvent.LJJI("src", str);
                searchPreloadResourceEvent.LJJI("preload_finish_time", String.valueOf(System.currentTimeMillis()));
                searchPreloadResourceEvent.post();
                return;
            }
            dataSourcePrefetchToDiskCache = Fresco.getImagePipeline().prefetchToBitmapCache(imageRequestBuild, "preload");
            Intrinsics.checkNotNull(dataSourcePrefetchToDiskCache);
        } else {
            if (Fresco.getImagePipeline().isInDiskCacheSync(imageRequestBuild)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[prefetchToBitmapCache] is in disk url:");
                sb5.append(str);
                sb5.append(", return");
                C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb5));
                SearchPreloadResourceEvent searchPreloadResourceEvent2 = new SearchPreloadResourceEvent();
                searchPreloadResourceEvent2.LJJI("status", "isInDisk");
                searchPreloadResourceEvent2.LJJI("preload_type", str3);
                searchPreloadResourceEvent2.LJJZZI(str2);
                searchPreloadResourceEvent2.LJJI("src", str);
                searchPreloadResourceEvent2.LJJI("preload_finish_time", String.valueOf(System.currentTimeMillis()));
                searchPreloadResourceEvent2.post();
                return;
            }
            dataSourcePrefetchToDiskCache = Fresco.getImagePipeline().prefetchToDiskCache(imageRequestBuild, "preload");
            Intrinsics.checkNotNull(dataSourcePrefetchToDiskCache);
        }
        LIZIZ.add(str);
        LIZ.put(str, new WeakReference<>(dataSourcePrefetchToDiskCache));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        dataSourcePrefetchToDiskCache.subscribe(new BaseDataSubscriber<Void>() { // from class: X.0YmE
            @Override // com.facebook.datasource.BaseDataSubscriber, com.facebook.datasource.DataSubscriber
            public final void onCancellation(DataSource<Void> dataSource) {
                Float fValueOf;
                super.onCancellation(dataSource);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("[onCancellation] d:");
                sb6.append(jElapsedRealtime2);
                sb6.append(" progress:");
                if (dataSource != null) {
                    fValueOf = Float.valueOf(dataSource.getProgress());
                } else {
                    fValueOf = null;
                }
                sb6.append(fValueOf);
                sb6.append(' ');
                sb6.append(modelStr);
                C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb6));
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<Void> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("[onFailureImpl] d:");
                sb6.append(jElapsedRealtime2);
                sb6.append(" dataSource:");
                sb6.append(dataSource.getFailureCause());
                sb6.append(' ');
                sb6.append(modelStr);
                sb6.append(", url: ");
                sb6.append(str);
                C1181120gjT.LIZJ("ImagePreloadHelper", StringBuilderCache.release(sb6), null);
                C888250YmC.LIZ.remove(str);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                SearchPreloadResourceEvent searchPreloadResourceEvent3 = new SearchPreloadResourceEvent();
                searchPreloadResourceEvent3.LJJI("status", "fail");
                searchPreloadResourceEvent3.LJJI("preload_type", str3);
                searchPreloadResourceEvent3.LJJZZI(str2);
                searchPreloadResourceEvent3.LJJI("src", str);
                searchPreloadResourceEvent3.LJJI("prefetch_to_cache_time", String.valueOf(jCurrentTimeMillis));
                searchPreloadResourceEvent3.LJJI("preload_finish_time", String.valueOf(jCurrentTimeMillis2));
                searchPreloadResourceEvent3.post();
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<Void> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("[onNewResultImpl] d:");
                sb6.append(jElapsedRealtime2);
                sb6.append(" dataSource:");
                sb6.append(dataSource.hashCode());
                sb6.append(' ');
                sb6.append(modelStr);
                sb6.append(", url: ");
                sb6.append(str);
                C1181120gjT.LIZ("ImagePreloadHelper", StringBuilderCache.release(sb6));
                C888250YmC.LIZ.remove(str);
                C888250YmC.LIZIZ.remove(str);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                SearchPreloadResourceEvent searchPreloadResourceEvent3 = new SearchPreloadResourceEvent();
                searchPreloadResourceEvent3.LJJI("status", "success");
                searchPreloadResourceEvent3.LJJI("preload_type", str3);
                searchPreloadResourceEvent3.LJJZZI(str2);
                searchPreloadResourceEvent3.LJJI("src", str);
                searchPreloadResourceEvent3.LJJI("prefetch_to_cache_time", String.valueOf(jCurrentTimeMillis));
                searchPreloadResourceEvent3.LJJI("preload_finish_time", String.valueOf(jCurrentTimeMillis2));
                searchPreloadResourceEvent3.post();
            }
        }, ThreadPoolHelper.getIOExecutor());
    }
}
