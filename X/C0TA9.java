package X;

import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TA9, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TA9 {
    public final PublishSettingName LIZ;
    public final C0TB8 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0TA9) {
            return CheckNpe.checkEqual(((C0TA9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublishSettingConfig:%s,%s", LIZ());
    }

    public C0TA9(PublishSettingName name, C0TB8 positionConfig) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(positionConfig, "positionConfig");
        this.LIZ = name;
        this.LIZIZ = positionConfig;
    }
}
