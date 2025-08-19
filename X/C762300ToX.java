package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ToX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762300ToX {
    public final String LIZ;
    public final C2182821AOf LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C762300ToX)) {
            return false;
        }
        C762300ToX c762300ToX = (C762300ToX) obj;
        return Intrinsics.areEqual(this.LIZ, c762300ToX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c762300ToX.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C2182821AOf c2182821AOf = this.LIZIZ;
        return iHashCode + (c2182821AOf != null ? c2182821AOf.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniImageAdjustStates(currentEditPath=");
        sb.append(this.LIZ);
        sb.append(", displayParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C762300ToX() {
        this(null, null);
    }

    public C762300ToX(String str, C2182821AOf c2182821AOf) {
        this.LIZ = str;
        this.LIZIZ = c2182821AOf;
    }
}
