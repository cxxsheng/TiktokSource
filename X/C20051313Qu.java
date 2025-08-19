package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.Objects;

/* renamed from: X.13Qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20051313Qu {
    public static final C20051313Qu LIZJ;
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20051313Qu) {
            return CheckNpe.checkEqual(((C20051313Qu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BindCpuCoreConfig:%s,%s", LIZ());
    }

    public C20051313Qu() {
        this(false, false);
    }

    static {
        int bindCpuCoreConfig = PlayerSettingCenter.getBindCpuCoreConfig();
        LIZJ = new C20051313Qu(C20051213Qt.LIZ(bindCpuCoreConfig, 0), C20051213Qt.LIZ(bindCpuCoreConfig, 1));
    }

    public C20051313Qu(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
