package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13TZ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13TZ extends C20065113Wc {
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
        return CheckNpe.toStringFormat("StopEvent:%s", this.LIZIZ);
    }

    public C13TZ(String str) {
        super(str);
        this.LIZIZ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13TZ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C13TZ) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
