package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N5a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592350N5a {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C592350N5a)) {
            return false;
        }
        C592350N5a c592350N5a = (C592350N5a) obj;
        return Intrinsics.areEqual(this.LIZ, c592350N5a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c592350N5a.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxCardCommonBuildConfig(pageName=");
        sb.append(this.LIZ);
        sb.append(", sceneId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C592350N5a(String str, String sceneId) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        this.LIZ = str;
        this.LIZIZ = sceneId;
    }
}
