package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039400d2t implements InterfaceC961310b0w {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1039400d2t) {
            return CheckNpe.checkEqual(((C1039400d2t) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TitleState:%s,%s,%s,%s", LIZ());
    }

    public C1039400d2t(String title, int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
