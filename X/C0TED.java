package X;

import com.ss.android.ugc.aweme.publish.settingsmanager.BaseSettingsManager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TED, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TED {
    public final BaseSettingsManager LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0TED) {
            return CheckNpe.checkEqual(((C0TED) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SettingsListV2States:%s,%s,%s", LIZ());
    }

    public C0TED(BaseSettingsManager settingsManager) {
        Intrinsics.checkNotNullParameter(settingsManager, "settingsManager");
        this.LIZ = settingsManager;
        this.LIZIZ = false;
        this.LIZJ = false;
    }
}
