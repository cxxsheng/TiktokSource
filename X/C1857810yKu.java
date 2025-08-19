package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yKu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857810yKu extends C1708580uSD {
    public final boolean b;
    public final int c;
    public final int d;
    public final String e;
    public final boolean f;

    public C1857810yKu() {
        this(0);
    }

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), this.e, Boolean.valueOf(this.f)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1857810yKu) {
            return CheckNpe.checkEqual(((C1857810yKu) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowTopBarState:%s,%s,%s,%s,%s", LIZLLL());
    }

    @Override // X.C1708580uSD
    public final boolean LIZ() {
        return this.b;
    }

    public /* synthetic */ C1857810yKu(int i) {
        this(0, 0, "", false, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1857810yKu(int i, int i2, String desc, boolean z, boolean z2) {
        super(z);
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.b = z;
        this.c = i;
        this.d = i2;
        this.e = desc;
        this.f = z2;
    }

    public static C1857810yKu LIZIZ(C1857810yKu c1857810yKu, boolean z, int i, int i2, String str, boolean z2, int i3) {
        boolean z3 = z2;
        String desc = str;
        int i4 = i2;
        int i5 = i;
        boolean z4 = z;
        if ((i3 & 1) != 0) {
            z4 = c1857810yKu.b;
        }
        if ((i3 & 2) != 0) {
            i5 = c1857810yKu.c;
        }
        if ((i3 & 4) != 0) {
            i4 = c1857810yKu.d;
        }
        if ((i3 & 8) != 0) {
            desc = c1857810yKu.e;
        }
        if ((i3 & 16) != 0) {
            z3 = c1857810yKu.f;
        }
        c1857810yKu.getClass();
        Intrinsics.checkNotNullParameter(desc, "desc");
        return new C1857810yKu(i5, i4, desc, z4, z3);
    }
}
