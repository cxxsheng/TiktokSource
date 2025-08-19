package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aH9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932920aH9 implements InterfaceC932940aHB {
    public final C931910aFW LIZ;
    public final boolean LIZIZ;

    public C932920aH9() {
        this((C931910aFW) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C932920aH9)) {
            return false;
        }
        C932920aH9 c932920aH9 = (C932920aH9) obj;
        return Intrinsics.areEqual(this.LIZ, c932920aH9.LIZ) && this.LIZIZ == c932920aH9.LIZIZ;
    }

    public final int hashCode() {
        C931910aFW c931910aFW = this.LIZ;
        return ((c931910aFW == null ? 0 : c931910aFW.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalAppointmentData(appointmentData=");
        sb.append(this.LIZ);
        sb.append(", consumed=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C932920aH9(C931910aFW c931910aFW, int i) {
        this((i & 1) != 0 ? null : c931910aFW, false);
    }

    public C932920aH9(C931910aFW c931910aFW, boolean z) {
        this.LIZ = c931910aFW;
        this.LIZIZ = z;
    }
}
