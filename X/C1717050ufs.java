package X;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ufs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717050ufs {
    public final String LIZ;
    public final boolean LIZIZ;
    public final SessionInfo LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1717050ufs) {
            return CheckNpe.checkEqual(((C1717050ufs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActionBarVisibilityNotifyEvent:%s,%s,%s", LIZ());
    }

    public C1717050ufs(SessionInfo sessionInfo, String scene, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = scene;
        this.LIZIZ = z;
        this.LIZJ = sessionInfo;
    }
}
