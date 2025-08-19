package X;

import com.bytedance.jedi.arch.ext.list.Payload;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1HNu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361071HNu extends Payload {
    public final boolean LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;

    public C2361071HNu() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    @Override // com.bytedance.jedi.arch.ext.list.Payload
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2361071HNu) {
            return CheckNpe.checkEqual(((C2361071HNu) obj).LIZ(), LIZ());
        }
        return false;
    }

    @Override // com.bytedance.jedi.arch.ext.list.Payload
    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MixAndNewMixPayload:%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C2361071HNu(int i) {
        this(0L, 0L, true, true);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2361071HNu(long j, long j2, boolean z, boolean z2) {
        boolean z3;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        super(z3, 0);
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = z2;
        this.LIZLLL = j2;
    }
}
