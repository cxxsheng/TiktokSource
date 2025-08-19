package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13QO, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13QO implements C13QL {
    public final String LIZ;
    public String LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    @Override // X.C13QJ
    public final long LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.C13QJ
    public final long LIZJ() {
        return this.LIZJ;
    }

    @Override // X.C13QJ
    public final String key() {
        return this.LIZIZ;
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
    public final List<C13QJ> children() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C13QJ
    public final boolean isCached() {
        return C13QP.LIZJ(this);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FileCacheInfo");
        sb.append(C13QP.LIZLLL(this));
        return StringBuilderCache.release(sb);
    }

    public C13QO(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        this.LIZ = videoId;
        this.LIZIZ = "";
    }

    @Override // X.C13QJ
    public final C13QJ LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(this.LIZIZ, key)) {
            return this;
        }
        return C13QS.LIZ;
    }

    @Override // X.C13QL
    public final void LIZ(String key, long j, long j2, final ICacheManager.CacheFrom from) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZIZ = key;
        this.LIZJ = j;
        this.LIZLLL = j2;
        if (from == ICacheManager.CacheFrom.PreloadCallback) {
            SimRadar.eventScan("scalpel_preload_over", new C137N() { // from class: X.13QR
                @Override // X.C137N
                public final JSONObject write() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("preload_form", from.getFrom());
                        jSONObject.put("video_id", this.LIZ);
                        jSONObject.put("cache_info", this.toString());
                        return jSONObject;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.ca.FileCacheInfo$update$1", "wr", "java/lang/Exception", ProfileManager.VERSION);
                        return jSONObject;
                    }
                }
            });
        }
    }
}
