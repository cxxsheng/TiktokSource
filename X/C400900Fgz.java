package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fgz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400900Fgz {
    public final List<UGCFusionPostProcessResource> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C400900Fgz) && Intrinsics.areEqual(this.LIZ, ((C400900Fgz) obj).LIZ);
    }

    public final int hashCode() {
        List<UGCFusionPostProcessResource> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCPostProcessResourceDownloadInput(postProcessEffectIds=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C400900Fgz(List<UGCFusionPostProcessResource> list) {
        this.LIZ = list;
    }
}
