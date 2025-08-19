package com.bytedance.android.livehostapi.business.depend.rerank;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class WebcastReRankRoomConfig {
    public final boolean LIZ;
    public final ILiveReRankCommonDelegate LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebcastReRankRoomConfig)) {
            return false;
        }
        WebcastReRankRoomConfig webcastReRankRoomConfig = (WebcastReRankRoomConfig) obj;
        return this.LIZ == webcastReRankRoomConfig.LIZ && Intrinsics.areEqual(this.LIZIZ, webcastReRankRoomConfig.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        ILiveReRankCommonDelegate iLiveReRankCommonDelegate = this.LIZIZ;
        return i + (iLiveReRankCommonDelegate == null ? 0 : iLiveReRankCommonDelegate.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebcastReRankRoomConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", delegate=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public WebcastReRankRoomConfig(boolean z, ILiveReRankCommonDelegate iLiveReRankCommonDelegate) {
        this.LIZ = z;
        this.LIZIZ = iLiveReRankCommonDelegate;
    }
}
