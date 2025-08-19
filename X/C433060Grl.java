package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Grl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C433060Grl {
    public final AiProfileModelResponse LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C433060Grl)) {
            return false;
        }
        C433060Grl c433060Grl = (C433060Grl) obj;
        return Intrinsics.areEqual(this.LIZ, c433060Grl.LIZ) && this.LIZIZ == c433060Grl.LIZIZ;
    }

    public final int hashCode() {
        AiProfileModelResponse aiProfileModelResponse = this.LIZ;
        return ((aiProfileModelResponse == null ? 0 : aiProfileModelResponse.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WrapperAiProfileModelResponse(profileModelResponse=");
        sb.append(this.LIZ);
        sb.append(", isCreatedModel=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C433060Grl() {
        this(null, false);
    }

    public C433060Grl(AiProfileModelResponse aiProfileModelResponse, boolean z) {
        this.LIZ = aiProfileModelResponse;
        this.LIZIZ = z;
    }
}
