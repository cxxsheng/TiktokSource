package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rTQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1594010rTQ implements InterfaceC775090ULw {
    public final String a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final String f;
    public final boolean g;

    public final Object[] LIZ() {
        return new Object[]{this.a, Long.valueOf(this.b), Long.valueOf(this.c), Long.valueOf(this.d), Long.valueOf(this.e), this.f, Boolean.valueOf(this.g)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1594010rTQ) {
            return CheckNpe.checkEqual(((C1594010rTQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelfSendInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1594010rTQ(String sendType, long j, long j2, boolean z, long j3, long j4, String messageType) {
        Intrinsics.checkNotNullParameter(sendType, "sendType");
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        this.a = sendType;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = messageType;
        this.g = z;
    }

    public /* synthetic */ C1594010rTQ(String str, long j, long j2, long j3, long j4, String str2, int i) {
        this(str, j, j2, false, (i & 8) != 0 ? 0L : j3, (i & 16) != 0 ? 0L : j4, (i & 32) != 0 ? "--default--" : str2);
    }
}
