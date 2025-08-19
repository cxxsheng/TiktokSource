package X;

import android.content.res.Configuration;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dYI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1058870dYI extends AbstractC1058880dYJ {
    public final Configuration LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentFragmentEvent$OnConfigurationChanged:%s", this.LIZ);
    }

    public C1058870dYI(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.LIZ = newConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1058870dYI)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1058870dYI) obj).LIZ}, new Object[]{this.LIZ});
    }
}
