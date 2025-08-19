package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13bB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20082613bB extends C20065113Wc {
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
        return CheckNpe.toStringFormat("PauseEvent:%s", this.LIZIZ);
    }

    public C20082613bB(String str) {
        super(str);
        this.LIZIZ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20082613bB)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C20082613bB) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
