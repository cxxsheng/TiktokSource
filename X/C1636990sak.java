package X;

import android.widget.Switch;
import android.widget.TextView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1636990sak {
    public final TextView LIZ;
    public final TextView LIZIZ;
    public final Switch LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1636990sak) {
            return CheckNpe.checkEqual(((C1636990sak) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ParticipateSettingDialog$ViewHolder:%s,%s,%s", LIZ());
    }

    public C1636990sak(TextView textLine1, TextView textLine2, Switch r4) {
        Intrinsics.checkNotNullParameter(textLine1, "textLine1");
        Intrinsics.checkNotNullParameter(textLine2, "textLine2");
        Intrinsics.checkNotNullParameter(r4, "switch");
        this.LIZ = textLine1;
        this.LIZIZ = textLine2;
        this.LIZJ = r4;
    }
}
