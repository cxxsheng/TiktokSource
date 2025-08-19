package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0viN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1757040viN implements InterfaceC1757080viR {
    public final Object LIZ;

    @Override // X.InterfaceC1757080viR
    public final String errorMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attempted to overwrite the existing value '");
        sb.append(this.LIZ);
        sb.append('\'');
        return StringBuilderCache.release(sb);
    }

    public C1757040viN(Object conflicting) {
        Intrinsics.checkNotNullParameter(conflicting, "conflicting");
        this.LIZ = conflicting;
    }
}
