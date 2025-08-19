package X;

import com.bytedance.android.bst.impl.event.EventConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1Dm0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269771Dm0 {
    public final AbstractC2269791Dm2 LIZ;
    public final EventConfig LIZIZ;

    public final int hashCode() {
        return Reflection.getOrCreateKotlinClass(this.LIZ.getClass()).hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventWrapper(event=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2269771Dm0) {
            return Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(this.LIZ.getClass()), Reflection.getOrCreateKotlinClass(((C2269771Dm0) obj).LIZ.getClass()));
        }
        return false;
    }

    public C2269771Dm0(AbstractC2269791Dm2 abstractC2269791Dm2, EventConfig eventConfig) {
        this.LIZ = abstractC2269791Dm2;
        this.LIZIZ = eventConfig;
    }
}
