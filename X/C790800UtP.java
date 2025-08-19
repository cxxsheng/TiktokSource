package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UtP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790800UtP {
    public final Iterator<InterfaceC1644740snF> LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C790800UtP)) {
            return false;
        }
        C790800UtP c790800UtP = (C790800UtP) obj;
        return Intrinsics.areEqual(this.LIZ, c790800UtP.LIZ) && this.LIZIZ == c790800UtP.LIZIZ;
    }

    public final int hashCode() {
        Iterator<InterfaceC1644740snF> it = this.LIZ;
        return ((it == null ? 0 : it.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CurrentPlugin(iterator=");
        sb.append(this.LIZ);
        sb.append(", currentPluginPipeline=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C790800UtP(Iterator<? extends InterfaceC1644740snF> it, int i) {
        this.LIZ = it;
        this.LIZIZ = i;
    }
}
