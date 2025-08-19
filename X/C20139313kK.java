package X;

import com.ss.android.ugc.aweme.listen.v2.player.PlayingItemInfo;
import com.ss.android.ugc.aweme.listen.v2.util.PlayMethod;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13kK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20139313kK {
    public final C20140813kZ LIZ;
    public PlayMethod LIZIZ;
    public final boolean LIZJ;
    public PlayingItemInfo.UpdateReason LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20139313kK) {
            return CheckNpe.checkEqual(((C20139313kK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LAPlayRequest:%s,%s,%s", LIZ());
    }

    public C20139313kK(C20140813kZ item, PlayMethod playMethod, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(playMethod, "playMethod");
        this.LIZ = item;
        this.LIZIZ = playMethod;
        this.LIZJ = z;
        this.LIZLLL = PlayingItemInfo.UpdateReason.NORMAL_CHANGED;
    }
}
