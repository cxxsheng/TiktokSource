package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.preload.TriggerAction;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bLq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974270bLq {
    public final InterfaceC973870bLC LIZ;
    public final TriggerAction LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C974270bLq)) {
            return false;
        }
        C974270bLq c974270bLq = (C974270bLq) obj;
        return Intrinsics.areEqual(this.LIZ, c974270bLq.LIZ) && this.LIZIZ == c974270bLq.LIZIZ;
    }

    public final int hashCode() {
        InterfaceC973870bLC interfaceC973870bLC = this.LIZ;
        return ((interfaceC973870bLC == null ? 0 : interfaceC973870bLC.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Output(containerView=");
        sb.append(this.LIZ);
        sb.append(", triggerAction=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C974270bLq(InterfaceC973870bLC interfaceC973870bLC, TriggerAction triggerAction) {
        Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
        this.LIZ = interfaceC973870bLC;
        this.LIZIZ = triggerAction;
    }
}
