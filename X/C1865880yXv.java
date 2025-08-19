package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yXv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865880yXv extends C1865890yXw {
    public final int c;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsNitaView(preload=");
        sb.append(this.c);
        sb.append(" viewTag=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1865880yXv(int i, String viewTag, int[] layoutResIds) {
        super(viewTag, layoutResIds);
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        Intrinsics.checkNotNullParameter(layoutResIds, "layoutResIds");
        this.c = i;
    }
}
