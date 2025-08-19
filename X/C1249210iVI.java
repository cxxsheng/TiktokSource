package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iVI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249210iVI implements InterfaceC1247650iSm {
    public String a;
    public String b;
    public String c;
    public long d;

    public C1249210iVI() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, this.c, Long.valueOf(this.d)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1249210iVI) {
            return CheckNpe.checkEqual(((C1249210iVI) obj).LIZ(), LIZ());
        }
        return false;
    }

    @Override // X.InterfaceC1247650iSm
    public final String getTag() {
        return "JsbEvent";
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("JsbEvent:%s,%s,%s,%s", LIZ());
    }

    public C1249210iVI(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = jCurrentTimeMillis;
    }
}
