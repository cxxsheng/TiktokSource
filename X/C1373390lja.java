package X;

import X.InterfaceC383470Ety;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373390lja<T extends InterfaceC383470Ety> extends AbstractC1373410ljc {
    public final Class<T> LIZ;

    @Override // X.AbstractC1373430lje
    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionNotifyShowState(");
        sb.append(this.LIZ.getSimpleName());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1373390lja(Class<T> type) {
        super(0);
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
    }
}
