package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CpJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246341CpJ implements Comparable<C2246341CpJ> {
    public Message a;
    public final int b;

    public final Object[] LIZIZ() {
        return new Object[]{this.a, Integer.valueOf(this.b)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2246341CpJ) {
            return CheckNpe.checkEqual(((C2246341CpJ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MessageNotiWrapper:%s,%s", LIZIZ());
    }

    @Override // java.lang.Comparable
    public final int compareTo(C2246341CpJ c2246341CpJ) {
        C2246341CpJ other = c2246341CpJ;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.a.compareTo(other.a);
    }

    public C2246341CpJ(Message message, int i) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.a = message;
        this.b = i;
    }
}
