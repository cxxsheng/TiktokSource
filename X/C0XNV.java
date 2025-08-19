package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XNV, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XNV {
    public final InterfaceC851870XNe LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XNV)) {
            return false;
        }
        C0XNV c0xnv = (C0XNV) obj;
        return Intrinsics.areEqual(this.LIZ, c0xnv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xnv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0xnv.LIZJ) && this.LIZLLL == c0xnv.LIZLLL;
    }

    public final int hashCode() {
        InterfaceC851870XNe interfaceC851870XNe = this.LIZ;
        int iHashCode = (interfaceC851870XNe != null ? interfaceC851870XNe.hashCode() : 0) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.LIZLLL;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final InterfaceC851870XNe LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(',');
        sb.append(this.LIZIZ);
        sb.append(',');
        sb.append(this.LIZLLL);
        sb.append(',');
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C0XNV(InterfaceC851870XNe trigger, String eventType, String str, long j, int i) {
        eventType = (i & 2) != 0 ? "" : eventType;
        str = (i & 4) != 0 ? null : str;
        j = (i & 8) != 0 ? System.currentTimeMillis() : j;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = trigger;
        this.LIZIZ = eventType;
        this.LIZJ = str;
        this.LIZLLL = j;
    }
}
