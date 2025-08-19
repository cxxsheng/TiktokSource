package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0SVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726510SVa implements InterfaceC726530SVc {
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Float.valueOf(this.c), Float.valueOf(this.d), Float.valueOf(this.e), Float.valueOf(this.f)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C726510SVa) {
            return CheckNpe.checkEqual(((C726510SVa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfoStickerTimeEditData:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C726510SVa() {
        this(0, 0, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    public C726510SVa(int i, int i2, float f, float f2, float f3, float f4) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }
}
