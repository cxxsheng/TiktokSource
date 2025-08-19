package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334990kje {
    public final C1335010kjg LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1334990kje) {
            return CheckNpe.checkEqual(((C1334990kje) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrendsDetailMusicModel:%s,%s", LIZ());
    }

    public C1334990kje(C1335010kjg musicCardDetail, boolean z) {
        Intrinsics.checkNotNullParameter(musicCardDetail, "musicCardDetail");
        this.LIZ = musicCardDetail;
        this.LIZIZ = z;
    }
}
