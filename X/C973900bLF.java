package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.TriggerAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bLF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973900bLF {
    public final InterfaceC973870bLC LIZ;
    public final TriggerAction LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C973900bLF)) {
            return false;
        }
        C973900bLF c973900bLF = (C973900bLF) obj;
        return Intrinsics.areEqual(this.LIZ, c973900bLF.LIZ) && this.LIZIZ == c973900bLF.LIZIZ;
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

    public C973900bLF(InterfaceC973870bLC interfaceC973870bLC, TriggerAction triggerAction) {
        Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
        this.LIZ = interfaceC973870bLC;
        this.LIZIZ = triggerAction;
    }
}
