package X;

import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.INitaView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BEo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2205791BEo {
    public final INitaView LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2205791BEo) {
            return CheckNpe.checkEqual(((C2205791BEo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("C2NitaViewConfig:%s,%s,%s", LIZ());
    }

    public C2205791BEo(AbsGlobalNitaView nitaView, String viewTag, int i) {
        Intrinsics.checkNotNullParameter(nitaView, "nitaView");
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        this.LIZ = nitaView;
        this.LIZIZ = viewTag;
        this.LIZJ = i;
    }
}
