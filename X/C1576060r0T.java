package X;

import com.bytedance.android.livesdk.interactivity.api.comment.data.InputDraftType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r0T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576060r0T {
    public CharSequence LIZ;
    public C1575430qzS LIZIZ;
    public final InputDraftType LIZJ;
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1576060r0T)) {
            return false;
        }
        C1576060r0T c1576060r0T = (C1576060r0T) obj;
        return Intrinsics.areEqual(this.LIZ, c1576060r0T.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1576060r0T.LIZIZ) && this.LIZJ == c1576060r0T.LIZJ && this.LIZLLL == c1576060r0T.LIZLLL;
    }

    public final int hashCode() {
        CharSequence charSequence = this.LIZ;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        C1575430qzS c1575430qzS = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (c1575430qzS != null ? c1575430qzS.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputDraftItem(content=");
        sb.append((Object) this.LIZ);
        sb.append(", atParams=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", sceneId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1576060r0T(CharSequence charSequence, InputDraftType type, long j) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = charSequence;
        this.LIZIZ = null;
        this.LIZJ = type;
        this.LIZLLL = j;
    }
}
