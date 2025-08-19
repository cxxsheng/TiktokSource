package X;

import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vIc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741070vIc {
    public final AbsEmoticonPage<?> LIZ;
    public final int LIZIZ;
    public final AbstractC1741400vJ9 LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1741070vIc) {
            return CheckNpe.checkEqual(((C1741070vIc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageSelectedInfo:%s,%s,%s", LIZ());
    }

    public C1741070vIc(AbsEmoticonPage<?> page, int i, AbstractC1741400vJ9 source) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = page;
        this.LIZIZ = i;
        this.LIZJ = source;
    }
}
