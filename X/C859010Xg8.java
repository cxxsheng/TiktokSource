package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xg8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C859010Xg8 implements InterfaceC391130FFc {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    @Override // X.InterfaceC391130FFc
    public final boolean LIZJ() {
        return false;
    }

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C859010Xg8) {
            return CheckNpe.checkEqual(((C859010Xg8) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MateApplyDecoration:%s,%s", LIZLLL());
    }

    @Override // X.InterfaceC391130FFc
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC391130FFc
    public final boolean LIZIZ(InterfaceC391130FFc other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof C859010Xg8;
    }

    @Override // X.InterfaceC391130FFc
    public final boolean LIZ(InterfaceC391130FFc other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof C859010Xg8) {
            C859010Xg8 c859010Xg8 = (C859010Xg8) other;
            if (Intrinsics.areEqual(c859010Xg8.LIZIZ, this.LIZIZ) && Intrinsics.areEqual(c859010Xg8.LIZ, this.LIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C859010Xg8(String key, String dateStr) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        this.LIZ = key;
        this.LIZIZ = dateStr;
        this.LIZJ = key;
    }
}
