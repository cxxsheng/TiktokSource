package com.bytedance.android.gamecp.base.core.service.depend;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class InstalledFinishData {
    public final boolean LIZ;
    public final Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InstalledFinishData)) {
            return false;
        }
        InstalledFinishData installedFinishData = (InstalledFinishData) obj;
        return this.LIZ == installedFinishData.LIZ && Intrinsics.areEqual(this.LIZIZ, installedFinishData.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Map<String, String> map = this.LIZIZ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InstalledFinishData(isOtherChannelInstalled=");
        sb.append(this.LIZ);
        sb.append(", eventMap=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean isOtherChannelInstalled() {
        return this.LIZ;
    }

    public InstalledFinishData() {
        this(false, null);
    }

    public InstalledFinishData(boolean z, Map<String, String> map) {
        this.LIZ = z;
        this.LIZIZ = map;
    }
}
