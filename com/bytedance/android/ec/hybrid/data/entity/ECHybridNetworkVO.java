package com.bytedance.android.ec.hybrid.data.entity;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridNetworkVO {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public boolean LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Metrics LJIIIIZZ;

    public static final class Metrics implements Serializable {
        public HashMap<String, Long> chunkedDataReceivedTimestamps = new HashMap<>();
        public boolean isCookieAttached;
        public Long waitingDuration;

        public final HashMap<String, Long> getChunkedDataReceivedTimestamps() {
            return this.chunkedDataReceivedTimestamps;
        }

        public final Long getWaitingDuration() {
            return this.waitingDuration;
        }

        public final boolean isCookieAttached() {
            return this.isCookieAttached;
        }

        public final void setCookieAttached(boolean z) {
            this.isCookieAttached = z;
        }

        public final void setWaitingDuration(Long l) {
            this.waitingDuration = l;
        }

        public final void setChunkedDataReceivedTimestamps(HashMap<String, Long> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.chunkedDataReceivedTimestamps = map;
        }
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final Map<String, String> LIZ() {
        return (Map) this.LJI.getValue();
    }

    public final Map<String, Object> LIZIZ() {
        return (Map) this.LJII.getValue();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECHybridNetworkVO(url='");
        sb.append(this.LIZ);
        sb.append("', method='");
        sb.append(this.LIZIZ);
        sb.append("', apiType=");
        sb.append(this.LIZJ);
        sb.append(", isMain=");
        sb.append(this.LIZLLL);
        sb.append(", headers=");
        sb.append(LIZ());
        sb.append(", params=");
        sb.append(LIZIZ());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ECHybridNetworkVO)) {
            return false;
        }
        ECHybridNetworkVO eCHybridNetworkVO = (ECHybridNetworkVO) obj;
        if (!Intrinsics.areEqual(this.LIZ, eCHybridNetworkVO.LIZ) || !Intrinsics.areEqual(this.LIZ, eCHybridNetworkVO.LIZIZ) || this.LIZJ != eCHybridNetworkVO.LIZJ || this.LIZLLL != eCHybridNetworkVO.LIZLLL || !Intrinsics.areEqual(LIZ(), eCHybridNetworkVO.LIZ()) || !Intrinsics.areEqual(LIZIZ(), eCHybridNetworkVO.LIZIZ())) {
            return false;
        }
        return true;
    }

    public ECHybridNetworkVO(int i, String url, String method, String apiKey, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        this.LIZ = url;
        this.LIZIZ = method;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = apiKey;
        this.LJI = LazyKt__LazyJVMKt.lazy((ECHybridNetworkVO$headers$2) new Function0<Map<String, String>>() { // from class: com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO$headers$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, String> invoke() {
                return new LinkedHashMap();
            }
        });
        this.LJII = LazyKt__LazyJVMKt.lazy((ECHybridNetworkVO$params$2) new Function0<Map<String, Object>>() { // from class: com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO$params$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, Object> invoke() {
                return new LinkedHashMap();
            }
        });
        this.LJIIIIZZ = new Metrics();
    }
}
