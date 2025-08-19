package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13QN, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13QN implements C13QL {
    public final String LIZ;
    public final ConcurrentHashMap<String, C13QO> LIZIZ;

    @Override // X.C13QJ
    public final String key() {
        return this.LIZ;
    }

    @Override // X.C13QJ
    public final float LIZLLL() {
        return C13QP.LIZ(this);
    }

    @Override // X.C13QJ
    public final boolean LJFF() {
        return C13QP.LIZIZ(this);
    }

    @Override // X.C13QJ
    public final boolean isCached() {
        return C13QP.LIZJ(this);
    }

    @Override // X.C13QJ
    public final List<C13QJ> children() {
        Collection<C13QO> collectionValues = this.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt___CollectionsKt.toList(collectionValues);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DashCacheInfo");
        sb.append(C13QP.LIZLLL(this));
        return StringBuilderCache.release(sb);
    }

    @Override // X.C13QJ
    public final long LIZIZ() {
        Collection<C13QO> collectionValues = this.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += ((C13QO) it.next()).LIZLLL;
        }
        return j;
    }

    @Override // X.C13QJ
    public final long LIZJ() {
        Collection<C13QO> collectionValues = this.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += ((C13QO) it.next()).LIZJ;
        }
        return j;
    }

    public C13QN(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        this.LIZ = videoId;
        this.LIZIZ = new ConcurrentHashMap<>();
    }

    @Override // X.C13QJ
    public final C13QJ LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(this.LIZ, key)) {
            return this;
        }
        for (C13QJ c13qj : children()) {
            if (Intrinsics.areEqual(c13qj.key(), key)) {
                return c13qj;
            }
        }
        return C13QS.LIZ;
    }

    @Override // X.C13QL
    public final void LIZ(String key, long j, long j2, final ICacheManager.CacheFrom from) {
        C13QO c13qoPutIfAbsent;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(from, "from");
        ConcurrentHashMap<String, C13QO> concurrentHashMap = this.LIZIZ;
        C13QO c13qo = concurrentHashMap.get(key);
        if (c13qo == null && (c13qoPutIfAbsent = concurrentHashMap.putIfAbsent(key, (c13qo = new C13QO(key)))) != null) {
            c13qo = c13qoPutIfAbsent;
        }
        c13qo.LIZ(key, j, j2, from);
        if (from == ICacheManager.CacheFrom.PreloadCallback) {
            SimRadar.eventScan("scalpel_preload_over", new C137N() { // from class: X.13QQ
                @Override // X.C137N
                public final JSONObject write() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("preload_form", from.getFrom());
                        jSONObject.put("video_id", this.LIZ);
                        jSONObject.put("cache_info", this.toString());
                        return jSONObject;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.ca.DashCacheInfo$update$2", "wr", "java/lang/Exception", ProfileManager.VERSION);
                        return jSONObject;
                    }
                }
            });
        }
    }
}
