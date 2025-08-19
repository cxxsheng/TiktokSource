package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13Ta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20057113Ta extends C20065113Wc {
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
        return CheckNpe.toStringFormat("PlayingEvent:%s", this.LIZIZ);
    }

    public C20057113Ta(String str) {
        super(str);
        this.LIZIZ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20057113Ta)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C20057113Ta) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
