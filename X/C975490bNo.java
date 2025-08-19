package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bNo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975490bNo {
    public final String LIZ;
    public final int LIZIZ;
    public final C975320bNX LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C975490bNo)) {
            return false;
        }
        C975490bNo c975490bNo = (C975490bNo) obj;
        return Intrinsics.areEqual(this.LIZ, c975490bNo.LIZ) && this.LIZIZ == c975490bNo.LIZIZ && Intrinsics.areEqual(this.LIZJ, c975490bNo.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        C975320bNX c975320bNX = this.LIZJ;
        return iHashCode + (c975320bNX == null ? 0 : c975320bNX.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuessLikeSaasPreRenderFeedEvent(scene=");
        sb.append(this.LIZ);
        sb.append(", prerenderType=");
        sb.append(this.LIZIZ);
        sb.append(", guessLikePageModel=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C975490bNo() {
        this("", -1, null);
    }

    public C975490bNo(String scene, int i, C975320bNX c975320bNX) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = i;
        this.LIZJ = c975320bNX;
    }
}
