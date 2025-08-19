package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FuU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409270FuU {

    @SerializedName("session_id")
    public final String LIZ;

    @SerializedName("answers")
    public final List<C2064107w4> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409270FuU)) {
            return false;
        }
        C409270FuU c409270FuU = (C409270FuU) obj;
        return Intrinsics.areEqual(this.LIZ, c409270FuU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409270FuU.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<C2064107w4> list = this.LIZIZ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LLMChatResponse(sessionId=");
        sb.append(this.LIZ);
        sb.append(", answers=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C2064107w4> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C409270FuU() {
        this("", CollectionsKt__CollectionsKt.emptyList());
    }

    public C409270FuU(String sessionId, List<C2064107w4> list) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = sessionId;
        this.LIZIZ = list;
    }
}
