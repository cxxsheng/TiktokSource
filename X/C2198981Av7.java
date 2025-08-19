package X;

import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.Sentence;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Av7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198981Av7 {
    public final Sentence LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2198981Av7) {
            return CheckNpe.checkEqual(((C2198981Av7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LyricTextViewData:%s,%s,%s,%s,%s", LIZ());
    }

    public C2198981Av7(Sentence sentence, int i, int i2, long j, boolean z) {
        Intrinsics.checkNotNullParameter(sentence, "sentence");
        this.LIZ = sentence;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j;
        this.LJ = z;
    }
}
