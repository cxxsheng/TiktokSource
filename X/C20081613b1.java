package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13b1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20081613b1 extends C20065113Wc {
    public final String LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20081613b1) {
            return CheckNpe.checkEqual(((C20081613b1) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    @Override // X.C20065113Wc
    public final String toString() {
        return CheckNpe.toStringFormat("SeekEvent:%s,%s", LIZIZ());
    }

    @Override // X.C20065113Wc
    public final String LIZ() {
        return this.LIZIZ;
    }

    public C20081613b1(String str, boolean z) {
        super(str);
        this.LIZIZ = str;
        this.LIZJ = z;
    }
}
