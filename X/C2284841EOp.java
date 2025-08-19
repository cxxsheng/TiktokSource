package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EOp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2284841EOp implements InterfaceC803020VVh {
    public final String LIZ;

    @Override // X.InterfaceC803020VVh
    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new_extra_key_");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC803020VVh
    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new_tab_key_");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C2284841EOp(String entrace) {
        Intrinsics.checkNotNullParameter(entrace, "entrace");
        this.LIZ = entrace;
    }
}
