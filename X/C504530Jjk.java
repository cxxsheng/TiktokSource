package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jjk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504530Jjk<T> {
    public final C502100Jfp<T> LIZ;
    public final T LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C504530Jjk)) {
            return false;
        }
        C504530Jjk c504530Jjk = (C504530Jjk) obj;
        return Intrinsics.areEqual(this.LIZ, c504530Jjk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c504530Jjk.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        T t2 = this.LIZIZ;
        return iHashCode + (t2 == null ? 0 : t2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentSceneParam(scene=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C504530Jjk(C502100Jfp<T> scene, T t2) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = t2;
    }
}
