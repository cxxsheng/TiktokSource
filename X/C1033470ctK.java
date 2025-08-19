package X;

import com.bytedance.android.ec.model.plugin.ECEntryType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ctK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033470ctK {
    public final ECEntryType LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public boolean LJ;

    public C1033470ctK() {
        this(null, null, null, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1033470ctK) {
            return CheckNpe.checkEqual(((C1033470ctK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECPluginSnapshot:%s,%s,%s,%s,%s", LIZ());
    }

    public C1033470ctK(ECEntryType entryType, String enterFrom, String enterMethod, int i) {
        entryType = (i & 1) != 0 ? ECEntryType.FROM_SCHEMA : entryType;
        enterFrom = (i & 2) != 0 ? "" : enterFrom;
        enterMethod = (i & 4) != 0 ? "" : enterMethod;
        String scene = (i & 8) == 0 ? null : "";
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = entryType;
        this.LIZIZ = enterFrom;
        this.LIZJ = enterMethod;
        this.LIZLLL = scene;
        this.LJ = false;
    }
}
