package X;

import com.bytedance.android.livesdk.link.model.ICustomConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16oE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20927916oE {
    public final ICustomConfig LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiPkLauncher$CustomPKData:%s", this.LIZ);
    }

    public C20927916oE(ICustomConfig customConfig) {
        Intrinsics.checkNotNullParameter(customConfig, "customConfig");
        this.LIZ = customConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20927916oE)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C20927916oE) obj).LIZ}, new Object[]{this.LIZ});
    }
}
