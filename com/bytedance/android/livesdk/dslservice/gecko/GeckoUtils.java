package com.bytedance.android.livesdk.dslservice.gecko;

import X.C0JXS;
import X.C1510000pHv;
import X.C1626480sJn;
import android.os.SystemClock;
import com.bytedance.android.livesdk.dslservice.util.DSLMonitor;
import com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ResourceFrom;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS26S2000000_19;
import kotlin.jvm.internal.ALambdaS40S2100000_19;
import kotlin.jvm.internal.ALambdaS47S2100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public final class GeckoUtils {
    public static final ConcurrentHashMap<String, C1626480sJn> LIZ = new ConcurrentHashMap<>();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, X.0sJn, java.lang.Object] */
    public static void LIZ(final String tag, final String id, final String url, Function3 onSuccess, Function1 onError) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ConcurrentHashMap<String, C1626480sJn> concurrentHashMap = LIZ;
        objectRef.element = concurrentHashMap.get(url);
        C0JXS c0jxs = new C0JXS(onSuccess, onError);
        T t2 = objectRef.element;
        if (t2 == 0) {
            ?? c1626480sJn = new C1626480sJn(url);
            objectRef.element = c1626480sJn;
            concurrentHashMap.put(url, c1626480sJn);
            C1626480sJn c1626480sJn2 = (C1626480sJn) objectRef.element;
            c1626480sJn2.getClass();
            c1626480sJn2.LIZ.add(c0jxs);
            final long jUptimeMillis = SystemClock.uptimeMillis();
            OfflineResourceClient.INSTANCE.loadAsyncFromGeckoBuildInAndCDN(url, new OfflineResourceClient.LiveResourceCallback() { // from class: com.bytedance.android.livesdk.dslservice.gecko.GeckoUtils$loadAsyncFromGecko$1
                @Override // com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient.LiveResourceCallback
                public final void onError(Throwable th) {
                    C1510000pHv c1510000pHv = C1510000pHv.LIZLLL;
                    Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("result", ProfileManager.VERSION), TuplesKt.to("dslType", tag));
                    c1510000pHv.getClass();
                    DSLMonitor.LJI(1, "ttlive_dsl_load_from_gecko_result", 0L, mapMapOf);
                    c1510000pHv.LJ(2, new ALambdaS40S2100000_19(tag, id, th, 0));
                    GeckoUtils.LIZ.remove(url);
                    Iterator<C0JXS> it = objectRef.element.LIZ.iterator();
                    while (it.hasNext()) {
                        C0JXS next = it.next();
                        C1510000pHv.LIZLLL.LIZLLL(AFLambdaS377S0000000_19.get$arr$(68));
                        next.LIZIZ.invoke(th);
                    }
                }

                @Override // com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient.LiveResourceCallback
                public final void onSuccess(ResourceInfo resourceInfo) {
                    String filePath;
                    String str;
                    if (resourceInfo != null && (filePath = resourceInfo.getFilePath()) != null) {
                        C1510000pHv.LIZLLL.LIZLLL(new ALambdaS47S2100000_32(tag, id, resourceInfo, 0));
                        if (resourceInfo.getFrom() == ResourceFrom.GECKO && resourceInfo.isCache()) {
                            str = "LocalRawData";
                        } else {
                            ResourceFrom from = resourceInfo.getFrom();
                            ResourceFrom resourceFrom = ResourceFrom.CDN;
                            if (from == resourceFrom && resourceInfo.isCache()) {
                                str = "LocalCdnCacheData";
                            } else if (resourceInfo.getFrom() == resourceFrom) {
                                str = "RemoteData";
                            } else {
                                str = "UnKnown";
                            }
                        }
                        DSLMonitor.LJI(0, "ttlive_dsl_load_from_gecko_result", SystemClock.uptimeMillis() - jUptimeMillis, MapsKt__MapsKt.mapOf(TuplesKt.to("result", "0"), TuplesKt.to("from", str), TuplesKt.to("dslType", tag)));
                        GeckoUtils.LIZ.remove(url);
                        C1626480sJn c1626480sJn3 = objectRef.element;
                        File file = new File(filePath);
                        boolean zIsCache = resourceInfo.isCache();
                        c1626480sJn3.getClass();
                        Iterator<C0JXS> it = c1626480sJn3.LIZ.iterator();
                        while (it.hasNext()) {
                            C0JXS next = it.next();
                            C1510000pHv.LIZLLL.LIZLLL(AFLambdaS377S0000000_19.get$arr$(69));
                            next.LIZ.invoke(file, Boolean.valueOf(zIsCache), str);
                        }
                        return;
                    }
                    C1510000pHv.LIZLLL.LIZLLL(new ALambdaS26S2000000_19(tag, id, 0));
                }
            });
            return;
        }
        ((C1626480sJn) t2).LIZ.add(c0jxs);
    }
}
