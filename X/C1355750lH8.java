package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lH8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355750lH8 {
    public final boolean LIZ;
    public final View LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1355750lH8) {
            return CheckNpe.checkEqual(((C1355750lH8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BotPanelAnimParam:%s,%s,%s,%s", LIZ());
    }

    public C1355750lH8(int i, long j, View bottomLayout, boolean z) {
        Intrinsics.checkNotNullParameter(bottomLayout, "bottomLayout");
        this.LIZ = z;
        this.LIZIZ = bottomLayout;
        this.LIZJ = i;
        this.LIZLLL = j;
    }
}
