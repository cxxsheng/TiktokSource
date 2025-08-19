package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageChangeSource;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r55, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578920r55 {
    public final PublicScreenAreaPageType LIZ;
    public final long LIZIZ;
    public final PublicScreenAreaPageChangeSource LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1578920r55) {
            return CheckNpe.checkEqual(((C1578920r55) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublicScreenAreaPageState:%s,%s,%s", LIZ());
    }

    public C1578920r55(PublicScreenAreaPageType pageType, long j, PublicScreenAreaPageChangeSource changeSource) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(changeSource, "changeSource");
        this.LIZ = pageType;
        this.LIZIZ = j;
        this.LIZJ = changeSource;
    }
}
