package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XNY, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XNY {
    public final InterfaceC851870XNe LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final Set<String> LJ;

    public C0XNY() {
        throw null;
    }

    public C0XNY(InterfaceC851870XNe interfaceC851870XNe) {
        this(interfaceC851870XNe, false, null, 0L, null, 28);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XNY)) {
            return false;
        }
        C0XNY c0xny = (C0XNY) obj;
        return Intrinsics.areEqual(this.LIZ, c0xny.LIZ) && this.LIZIZ == c0xny.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0xny.LIZJ) && this.LIZLLL == c0xny.LIZLLL && Intrinsics.areEqual(this.LJ, c0xny.LJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        InterfaceC851870XNe interfaceC851870XNe = this.LIZ;
        int iHashCode = (interfaceC851870XNe != null ? interfaceC851870XNe.hashCode() : 0) * 31;
        boolean z = this.LIZIZ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        String str = this.LIZJ;
        int iHashCode2 = str != null ? str.hashCode() : 0;
        long j = this.LIZLLL;
        int i3 = (((i2 + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Set<String> set = this.LJ;
        return i3 + (set != null ? set.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(',');
        sb.append(this.LIZJ);
        sb.append(',');
        sb.append(this.LIZLLL);
        sb.append(',');
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C0XNY(InterfaceC851870XNe trigger, boolean z, String eventType, long j, Set collectors, int i) {
        eventType = (i & 4) != 0 ? "" : eventType;
        j = (i & 8) != 0 ? System.currentTimeMillis() : j;
        collectors = (i & 16) != 0 ? new LinkedHashSet() : collectors;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(collectors, "collectors");
        this.LIZ = trigger;
        this.LIZIZ = z;
        this.LIZJ = eventType;
        this.LIZLLL = j;
        this.LJ = collectors;
    }
}
