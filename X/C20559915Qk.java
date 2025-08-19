package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20559915Qk implements InterfaceC20556715Pe {
    public final C15R8 LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentListState(componentModel=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public C20559915Qk(C15R8 componentModel) {
        Intrinsics.checkNotNullParameter(componentModel, "componentModel");
        this.LIZ = componentModel;
    }
}
