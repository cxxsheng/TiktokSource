package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13bA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20082513bA extends C20065113Wc {
    public final String LIZIZ;

    @Override // X.C20065113Wc
    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    @Override // X.C20065113Wc
    public final String toString() {
        return CheckNpe.toStringFormat("ReleaseEvent:%s", this.LIZIZ);
    }

    public C20082513bA(String str) {
        super(str);
        this.LIZIZ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20082513bA)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C20082513bA) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
