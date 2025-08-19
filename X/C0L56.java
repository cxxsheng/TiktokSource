package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.airbnb.lottie.network.FileExtension;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieCacheManager$getCompositionFromUrlWithCache$2;
import com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieScope;
import java.io.File;
import java.io.FileInputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipInputStream;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0L56, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L56 {
    public static final Keva LIZ = Keva.getRepo("home_tab_lottie_repo");
    public static final ConcurrentHashMap<String, ConcurrentHashMap<String, LottieComposition>> LIZIZ = new ConcurrentHashMap<>();

    public static Context LIZIZ() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    public static LottieComposition LIZLLL(String str) {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(LIZIZ()), LIZ(str, FileExtension.Json));
        if (file.exists()) {
            return LottieCompositionFactory.fromJsonInputStreamSync(new FileInputStream(file), str).getValue();
        }
        File file2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(LIZIZ()), LIZ(str, FileExtension.Zip));
        if (file2.exists()) {
            return LottieCompositionFactory.fromZipStreamSync(new ZipInputStream(new FileInputStream(file2)), str).getValue();
        }
        return null;
    }

    public static String LJ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("___");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(String str, FileExtension fileExtension) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lottie_cache_");
        sb.append(new Regex("\\W+").replace(str, ""));
        sb.append(fileExtension.extension);
        return StringBuilderCache.release(sb);
    }

    public static void LJFF(final String str, List urls) {
        ConcurrentHashMap<String, LottieComposition> concurrentHashMap;
        Set<String> setKeySet;
        ConcurrentHashMap<String, LottieComposition> concurrentHashMap2;
        Intrinsics.checkNotNullParameter(urls, "urls");
        if (str == null) {
            return;
        }
        ConcurrentHashMap<String, LottieComposition> concurrentHashMap3 = LIZIZ.get(str);
        if (concurrentHashMap3 != null && (setKeySet = concurrentHashMap3.keySet()) != null) {
            for (Object obj : setKeySet) {
                if (!urls.contains(obj) && (concurrentHashMap2 = LIZIZ.get(str)) != null) {
                    concurrentHashMap2.remove(obj);
                }
            }
        }
        ConcurrentHashMap<String, ConcurrentHashMap<String, LottieComposition>> concurrentHashMap4 = LIZIZ;
        if (concurrentHashMap4.get(str) == null) {
            concurrentHashMap4.put(str, new ConcurrentHashMap<>());
        }
        Iterator it = urls.iterator();
        while (it.hasNext()) {
            final String str2 = (String) it.next();
            if (str2 != null && ((concurrentHashMap = LIZIZ.get(str)) == null || concurrentHashMap.get(str2) == null)) {
                Lazy lazy = TabLottieScope.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadToMemory start: ");
                sb.append(str2);
                TabLottieScope.LIZ(StringBuilderCache.release(sb));
                LottieTask<LottieComposition> lottieTaskFromUrl = LottieCompositionFactory.fromUrl(LIZIZ(), str2);
                lottieTaskFromUrl.addListener(new LottieListener() { // from class: X.0L57
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj2) {
                        ConcurrentHashMap<String, LottieComposition> concurrentHashMap5 = C0L56.LIZIZ.get(str);
                        if (concurrentHashMap5 != null) {
                            concurrentHashMap5.put(str2, obj2);
                        }
                        Lazy lazy2 = TabLottieScope.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("preloadToMemory success: ");
                        sb2.append(str);
                        sb2.append(", ");
                        sb2.append(str2);
                        TabLottieScope.LIZ(StringBuilderCache.release(sb2));
                    }
                });
                lottieTaskFromUrl.addFailureListener(new LottieListener() { // from class: X.0L58
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj2) {
                        Lazy lazy2 = TabLottieScope.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("preloadToMemory failed: ");
                        sb2.append(str);
                        sb2.append(", ");
                        sb2.append(str2);
                        TabLottieScope.LIZ(StringBuilderCache.release(sb2));
                    }
                });
            }
        }
    }

    public static void LIZJ(String str, String str2, Function1 onFailed, Function2 onSuccess) {
        LottieComposition lottieComposition;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        if (str == null || str2 == null) {
            return;
        }
        ConcurrentHashMap<String, ConcurrentHashMap<String, LottieComposition>> concurrentHashMap = LIZIZ;
        if (concurrentHashMap.get(str) == null) {
            concurrentHashMap.put(str, new ConcurrentHashMap<>());
        }
        ConcurrentHashMap<String, LottieComposition> concurrentHashMap2 = concurrentHashMap.get(str);
        if (concurrentHashMap2 != null && (lottieComposition = concurrentHashMap2.get(str2)) != null) {
            onSuccess.invoke(lottieComposition, 1);
        } else {
            BuildersKt__Builders_commonKt.launch$default((CoroutineScope) TabLottieScope.LIZ.getValue(), null, null, new TabLottieCacheManager$getCompositionFromUrlWithCache$2(str2, str, onSuccess, onFailed, null), 3, null);
        }
    }
}
