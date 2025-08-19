package X;

import X.InterfaceC383470Ety;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ljN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373260ljN<T extends InterfaceC383470Ety> extends AbstractC1373300ljR {
    public final Class<T> LIZ;
    public final Map<String, Object> LIZIZ;

    public C1373260ljN() {
        throw null;
    }

    @Override // X.AbstractC1373430lje
    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionHideSingle(");
        sb.append(this.LIZ.getSimpleName());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1373260ljN(Class type) {
        super(0);
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = null;
    }
}
