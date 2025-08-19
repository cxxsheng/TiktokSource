package X;

import com.bytedance.gamecp.cloudgame_impl.api.AnnouncementPopup;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.125M, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C125M {
    public final AnnouncementPopup LIZ;
    public final C125L LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C125M) {
            return CheckNpe.checkEqual(((C125M) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnnouncementPopupCacheWrapper:%s,%s", LIZ());
    }

    public C125M(AnnouncementPopup popup, C125L configTimes) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(configTimes, "configTimes");
        this.LIZ = popup;
        this.LIZIZ = configTimes;
    }
}
