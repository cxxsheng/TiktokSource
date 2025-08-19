package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.VoiceOperationType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTQ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTQ {
    public final VoiceOperationType LIZ;
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTQ)) {
            return false;
        }
        C0UTQ c0utq = (C0UTQ) obj;
        return this.LIZ == c0utq.LIZ && Intrinsics.areEqual(this.LIZIZ, c0utq.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, Object> map = this.LIZIZ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceOperationHandleExtra(voiceOperationType=");
        sb.append(this.LIZ);
        sb.append(", logData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UTQ(VoiceOperationType voiceOperationType, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(voiceOperationType, "voiceOperationType");
        this.LIZ = voiceOperationType;
        this.LIZIZ = map;
    }
}
