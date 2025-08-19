package X;

import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SlotsType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374010lka {
    public final SlotsType LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1374010lka) {
            return CheckNpe.checkEqual(((C1374010lka) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SubtitleDataKey:%s,%s", LIZ());
    }

    public C1374010lka(SlotsType slotsType, String language) {
        Intrinsics.checkNotNullParameter(slotsType, "slotsType");
        Intrinsics.checkNotNullParameter(language, "language");
        this.LIZ = slotsType;
        this.LIZIZ = language;
    }
}
