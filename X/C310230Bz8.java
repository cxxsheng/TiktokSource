package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.editor.base.theme.ExitFullScreenIConPosition;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bz8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310230Bz8 {
    public final int LIZ;
    public final ExitFullScreenIConPosition LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;

    public C310230Bz8() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C310230Bz8) {
            return CheckNpe.checkEqual(((C310230Bz8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExitFullScreenIconConfig:%s,%s,%s,%s", LIZ());
    }

    public C310230Bz8(int i) {
        ExitFullScreenIConPosition position = ExitFullScreenIConPosition.None;
        Intrinsics.checkNotNullParameter(position, "position");
        this.LIZ = 0;
        this.LIZIZ = position;
        this.LIZJ = false;
        this.LIZLLL = 300;
    }
}
