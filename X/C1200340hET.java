package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network.AiRequestState;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hET, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200340hET {
    public final AiRequestState LIZ;
    public final AiCardClientDataHolder LIZIZ;
    public final Map<String, Object> LIZJ;

    public C1200340hET() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1200340hET)) {
            return false;
        }
        C1200340hET c1200340hET = (C1200340hET) obj;
        return this.LIZ == c1200340hET.LIZ && Intrinsics.areEqual(this.LIZIZ, c1200340hET.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1200340hET.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        AiCardClientDataHolder aiCardClientDataHolder = this.LIZIZ;
        int iHashCode2 = (iHashCode + (aiCardClientDataHolder == null ? 0 : aiCardClientDataHolder.hashCode())) * 31;
        Map<String, Object> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiRequestStatusInfo(loadState=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", requestParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1200340hET(AiRequestState loadState, AiCardClientDataHolder aiCardClientDataHolder, Map map, int i) {
        aiCardClientDataHolder = (i & 2) != 0 ? null : aiCardClientDataHolder;
        map = (i & 4) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        this.LIZ = loadState;
        this.LIZIZ = aiCardClientDataHolder;
        this.LIZJ = map;
    }
}
