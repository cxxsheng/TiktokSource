package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.DetailRenderType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ljz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555640Ljz {
    public final String LIZ;
    public final DetailRenderType LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C555640Ljz)) {
            return false;
        }
        C555640Ljz c555640Ljz = (C555640Ljz) obj;
        return Intrinsics.areEqual(this.LIZ, c555640Ljz.LIZ) && this.LIZIZ == c555640Ljz.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailFirstFrameInfo(aid=");
        sb.append(this.LIZ);
        sb.append(", renderType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C555640Ljz(String str, DetailRenderType renderType) {
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        this.LIZ = str;
        this.LIZIZ = renderType;
    }
}
