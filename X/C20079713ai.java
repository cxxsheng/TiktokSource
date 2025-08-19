package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13ai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20079713ai extends C20065113Wc {
    public final String LIZIZ;
    public final float LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZIZ, Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20079713ai) {
            return CheckNpe.checkEqual(((C20079713ai) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    @Override // X.C20065113Wc
    public final String toString() {
        return CheckNpe.toStringFormat("SpeedEvent:%s,%s", LIZIZ());
    }

    @Override // X.C20065113Wc
    public final String LIZ() {
        return this.LIZIZ;
    }

    public C20079713ai(float f, String str) {
        super(str);
        this.LIZIZ = str;
        this.LIZJ = f;
    }
}
