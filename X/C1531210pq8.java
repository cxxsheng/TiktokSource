package X;

import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.HttpResponseCache;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0pq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531210pq8 {
    public static final ConcurrentHashMap<String, C1531270pqE<HttpResponseCache>> LIZ = new ConcurrentHashMap<>();

    public static boolean LIZ(final String str, final C1530670ppG c1530670ppG, Function1 function1, Function1 function12, Function1 function13) {
        String stringJustDisk;
        Boolean bool;
        if (function1 != null) {
            function1.invoke("cdn_ttnet_build_cached_path_start");
        }
        ConcurrentHashMap<String, C1531270pqE<HttpResponseCache>> concurrentHashMap = LIZ;
        final C1531270pqE<HttpResponseCache> c1531270pqE = concurrentHashMap.get(str);
        C1531320pqJ c1531320pqJ = null;
        if (c1531270pqE != null) {
            synchronized (c1531270pqE) {
            }
        } else {
            c1531270pqE = new C1531270pqE<>();
            synchronized (c1531270pqE) {
                C1531270pqE<HttpResponseCache> c1531270pqEPutIfAbsent = concurrentHashMap.putIfAbsent(str, c1531270pqE);
                if (c1531270pqEPutIfAbsent != null) {
                    synchronized (c1531270pqEPutIfAbsent) {
                    }
                    c1531270pqE = c1531270pqEPutIfAbsent;
                } else {
                    Keva keva = C1530640ppD.LIZ;
                    if (keva != null && (stringJustDisk = keva.getStringJustDisk(str, null)) != null) {
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stringJustDisk, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                        for (int size = listSplit$default.size() - 1; size >= 0; size--) {
                            try {
                                c1531270pqE.LIZ(new HttpResponseCache(str, (String) listSplit$default.get(size)));
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.for2.ut.ResponseCacheManager", "createOrGetCacheList", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }
                }
            }
        }
        if (function1 != null) {
            function1.invoke("cdn_ttnet_build_cached_path_finish");
        }
        C1531320pqJ c1531320pqJ2 = c1531270pqE.LIZ.LIZ.get();
        if (c1531320pqJ2 instanceof C1531320pqJ) {
            c1531320pqJ = c1531320pqJ2;
        }
        HttpResponseCache httpResponseCacheLIZJ = (HttpResponseCache) c1531320pqJ;
        if (function1 != null) {
            function1.invoke("cdn_ttnet_load_cache_start");
        }
        boolean z = false;
        boolean z2 = false;
        while (httpResponseCacheLIZJ != null) {
            String strLIZIZ = httpResponseCacheLIZJ.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get file cache key, ");
            sb.append(strLIZIZ);
            C1530670ppG.LIZ(c1530670ppG, 4, "ResponseCacheManager", StringBuilderCache.release(sb), false, null, null, 56);
            if (StringsKt__StringsKt.isBlank(strLIZIZ)) {
                C1530670ppG.LIZ(c1530670ppG, 6, "ResponseCacheManager", "hash cache key is blank", false, null, null, 56);
                httpResponseCacheLIZJ = httpResponseCacheLIZJ.LIZJ();
            } else if (httpResponseCacheLIZJ.LIZ() && !z) {
                Pair pair = (Pair) function12.invoke(httpResponseCacheLIZJ);
                if (((Boolean) pair.getFirst()).booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2 && !((Boolean) pair.getSecond()).booleanValue()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                httpResponseCacheLIZJ = httpResponseCacheLIZJ.LIZJ();
            } else {
                httpResponseCacheLIZJ = httpResponseCacheLIZJ.LIZJ();
            }
        }
        if (z ? z2 : !(!z2 && (function13 == null || (bool = (Boolean) function13.invoke(c1531270pqE)) == null || !bool.booleanValue()))) {
            ((Handler) ThreadUtils.LIZIZ.getValue()).post(new Runnable() { // from class: X.0pqB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z3;
                    C1531270pqE c1531270pqE2 = c1531270pqE;
                    C1530670ppG c1530670ppG2 = c1530670ppG;
                    C1531320pqJ c1531320pqJ3 = c1531270pqE2.LIZ.LIZ.get();
                    if (!(c1531320pqJ3 instanceof C1531320pqJ)) {
                        c1531320pqJ3 = null;
                    }
                    HttpResponseCache httpResponseCacheLIZJ2 = (HttpResponseCache) c1531320pqJ3;
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        z3 = true;
                        if (httpResponseCacheLIZJ2 == null) {
                            break;
                        }
                        if (httpResponseCacheLIZJ2.LIZ() && (true ^ StringsKt__StringsKt.isBlank(httpResponseCacheLIZJ2.LIZIZ()))) {
                            arrayList.add(httpResponseCacheLIZJ2);
                        }
                        httpResponseCacheLIZJ2 = httpResponseCacheLIZJ2.LIZJ();
                    }
                    StringBuilder sb2 = new StringBuilder();
                    CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator<T>() { // from class: X.0prT
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t3) {
                            return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((HttpResponseCache) t2).LJ), Integer.valueOf(((HttpResponseCache) t3).LJ));
                        }
                    });
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        HttpResponseCache httpResponseCache = (HttpResponseCache) it.next();
                        if (!z3) {
                            sb2.append(',');
                        }
                        sb2.append(httpResponseCache.LIZIZ());
                        z3 = false;
                    }
                    String it2 = sb2.toString();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("write back ");
                    sb3.append(it2);
                    C1530670ppG.LIZ(c1530670ppG2, 4, "ResponseCacheManager", StringBuilderCache.release(sb3), false, null, null, 56);
                    Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                    if (StringsKt__StringsKt.isBlank(it2)) {
                        Keva keva2 = C1530640ppD.LIZ;
                        String str2 = str;
                        Keva keva3 = C1530640ppD.LIZ;
                        if (keva3 != null) {
                            keva3.erase(str2);
                            return;
                        }
                        return;
                    }
                    Keva keva4 = C1530640ppD.LIZ;
                    String str3 = str;
                    Keva keva5 = C1530640ppD.LIZ;
                    if (keva5 == null) {
                        return;
                    }
                    keva5.storeStringJustDisk(str3, it2);
                }
            });
        }
        return z;
    }
}
