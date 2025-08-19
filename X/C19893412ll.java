package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12ll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19893412ll extends AbstractC21288118Cm {
    public final long LIZLLL;

    @Override // X.AbstractC21288118Cm
    public final Object LIZIZ() {
        return Long.valueOf(this.LIZLLL);
    }

    @Override // X.AbstractC21288118Cm
    public final Object LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("time_stamp: ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19893412ll(String key) {
        super(key, new Object());
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZLLL = System.currentTimeMillis();
    }
}
