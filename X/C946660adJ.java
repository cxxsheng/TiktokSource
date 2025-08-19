package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0adJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946660adJ {
    public final String LIZ;
    public final C953440aoF LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C946660adJ)) {
            return false;
        }
        C946660adJ c946660adJ = (C946660adJ) obj;
        return Intrinsics.areEqual(this.LIZ, c946660adJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c946660adJ.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedAvoidComponent(aid=");
        sb.append(this.LIZ);
        sb.append(", avoidComponent=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C946660adJ(String str, C953440aoF avoidComponent) {
        Intrinsics.checkNotNullParameter(avoidComponent, "avoidComponent");
        this.LIZ = str;
        this.LIZIZ = avoidComponent;
    }
}
