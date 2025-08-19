package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ask, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956230ask {
    public static final /* synthetic */ int LJ = 0;
    public final C2323751Fqs LIZ;
    public final C956330asu LIZIZ;
    public final String LIZJ;
    public C956310ass LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C956230ask) {
            return CheckNpe.checkEqual(((C956230ask) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateData:%s,%s,%s", LIZ());
    }

    public C956230ask(C2323751Fqs key, C956330asu source, String type) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = key;
        this.LIZIZ = source;
        this.LIZJ = type;
    }
}
