package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.188u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212785188u {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;

    public C212785188u() {
        this(0, 0, 0, null, null, NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ), this.LJFF, Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C212785188u) {
            return CheckNpe.checkEqual(((C212785188u) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnnounceListLabelInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C212785188u(int i, int i2, int i3, String text, String labelClickSchema, int i4) {
        i = (i4 & 1) != 0 ? 8 : i;
        text = (i4 & 2) != 0 ? "" : text;
        i2 = (i4 & 4) != 0 ? 0 : i2;
        labelClickSchema = (i4 & 8) != 0 ? "" : labelClickSchema;
        i3 = (i4 & 16) != 0 ? 0 : i3;
        String announceQuestionSchema = (i4 & 32) == 0 ? null : "";
        int i5 = (i4 & 64) == 0 ? 0 : 8;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(labelClickSchema, "labelClickSchema");
        Intrinsics.checkNotNullParameter(announceQuestionSchema, "announceQuestionSchema");
        this.LIZ = i;
        this.LIZIZ = text;
        this.LIZJ = i2;
        this.LIZLLL = labelClickSchema;
        this.LJ = i3;
        this.LJFF = announceQuestionSchema;
        this.LJI = i5;
        this.LJII = R.color.__res_0x7f061c8b;
        this.LJIIIIZZ = R.drawable.__res_0x7f08689d;
        this.LJIIIZ = R.drawable.__res_0x7f0868a9;
        this.LJIIJ = R.color.__res_0x7f061c8c;
        if (i2 == 1) {
            this.LJII = R.color.__res_0x7f061c83;
            this.LJIIIIZZ = R.drawable.__res_0x7f08689e;
            this.LJIIIZ = R.drawable.__res_0x7f0868aa;
            this.LJIIJ = R.color.__res_0x7f061c8d;
            return;
        }
        this.LJII = R.color.__res_0x7f061c8b;
        this.LJIIIIZZ = R.drawable.__res_0x7f08689d;
        this.LJIIIZ = R.drawable.__res_0x7f0868a9;
        this.LJIIJ = R.color.__res_0x7f061c8c;
    }
}
