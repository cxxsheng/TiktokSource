package X;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0GMA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GMA {
    public final CoroutineScope LIZ;
    public final AiPortraitModelStruct LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GMA)) {
            return false;
        }
        C0GMA c0gma = (C0GMA) obj;
        return Intrinsics.areEqual(this.LIZ, c0gma.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gma.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gma.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        AiPortraitModelStruct aiPortraitModelStruct = this.LIZIZ;
        return ((iHashCode + (aiPortraitModelStruct == null ? 0 : aiPortraitModelStruct.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCUgcFusionToEditPageJumperBizData(lifecycleScope=");
        sb.append(this.LIZ);
        sb.append(", model=");
        sb.append(this.LIZIZ);
        sb.append(", modelId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0GMA(LifecycleCoroutineScope lifecycleCoroutineScope) {
        this(lifecycleCoroutineScope, null, "");
    }

    public C0GMA(LifecycleCoroutineScope lifecycleScope, AiPortraitModelStruct aiPortraitModelStruct, String modelId) {
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        this.LIZ = lifecycleScope;
        this.LIZIZ = aiPortraitModelStruct;
        this.LIZJ = modelId;
    }
}
