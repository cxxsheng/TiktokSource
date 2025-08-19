package com.bytedance.android.livesdk.event;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MentionInfo {
    public final List<MentionSendInfo> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MentionInfo) && Intrinsics.areEqual(this.LIZ, ((MentionInfo) obj).LIZ);
    }

    public final int hashCode() {
        List<MentionSendInfo> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionInfo(infoList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<MentionSendInfo> getInfoList() {
        return this.LIZ;
    }

    public MentionInfo(List<MentionSendInfo> list) {
        this.LIZ = list;
    }
}
