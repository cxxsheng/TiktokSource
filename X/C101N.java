package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.101N, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C101N {
    public final String LIZ;
    public final Context LIZIZ;
    public final C101M LIZJ;
    public final C101L LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C101N)) {
            return false;
        }
        C101N c101n = (C101N) obj;
        return Intrinsics.areEqual(this.LIZ, c101n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c101n.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c101n.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c101n.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C101M c101m = this.LIZJ;
        int iHashCode2 = (iHashCode + (c101m == null ? 0 : c101m.hashCode())) * 31;
        C101L c101l = this.LIZLLL;
        return iHashCode2 + (c101l != null ? c101l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UniMusicSceneConfig(bizScene=");
        sb.append(this.LIZ);
        sb.append(", context=");
        sb.append(this.LIZIZ);
        sb.append(", externalCapabilities=");
        sb.append(this.LIZJ);
        sb.append(", externalSettings=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C101N(String bizScene, Context context, C101M c101m, C101L c101l) {
        Intrinsics.checkNotNullParameter(bizScene, "bizScene");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = bizScene;
        this.LIZIZ = context;
        this.LIZJ = c101m;
        this.LIZLLL = c101l;
    }
}
