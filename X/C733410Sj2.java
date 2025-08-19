package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sj2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733410Sj2 implements InterfaceC726530SVc {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final boolean j;
    public final int k;

    public final Object[] LIZIZ() {
        return new Object[]{this.a, Float.valueOf(this.b), Float.valueOf(this.c), Float.valueOf(this.d), Float.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.g), Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.j), Integer.valueOf(this.k)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C733410Sj2) {
            return CheckNpe.checkEqual(((C733410Sj2) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerEditPositionInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public static C733410Sj2 LIZ(C733410Sj2 c733410Sj2, float f) {
        String uuid = c733410Sj2.a;
        float f2 = c733410Sj2.b;
        float f3 = c733410Sj2.c;
        float f4 = c733410Sj2.d;
        int i = c733410Sj2.f;
        int i2 = c733410Sj2.g;
        int i3 = c733410Sj2.h;
        int i4 = c733410Sj2.i;
        boolean z = c733410Sj2.j;
        int i5 = c733410Sj2.k;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return new C733410Sj2(uuid, f2, f3, f4, f, i, i2, i3, i4, z, i5);
    }

    public C733410Sj2(String uuid, float f, float f2, float f3, float f4, int i, int i2, int i3, int i4, boolean z, int i5) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.a = uuid;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = i4;
        this.j = z;
        this.k = i5;
    }
}
