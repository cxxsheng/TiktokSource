package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C5L, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C5L {
    public final int LIZ;
    public final int LIZIZ;
    public final List<Integer> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0C5L)) {
            return false;
        }
        C0C5L c0c5l = (C0C5L) obj;
        return this.LIZ == c0c5l.LIZ && this.LIZIZ == c0c5l.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0c5l.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        List<Integer> list = this.LIZJ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchSceneEventForBackUpWidget(scene=");
        sb.append(this.LIZ);
        sb.append(", uiLayout=");
        sb.append(this.LIZIZ);
        sb.append(", playMode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0C5L(int i, int i2, List<Integer> list) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = list;
    }
}
