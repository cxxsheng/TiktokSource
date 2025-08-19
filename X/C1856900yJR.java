package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yJR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856900yJR implements InterfaceC1856910yJS {
    public final String LIZ;

    public C1856900yJR() {
        this("");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserAvatarActiveConfig:%s", this.LIZ);
    }

    public C1856900yJR(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        this.LIZ = sceneName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1856900yJR)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1856900yJR) obj).LIZ}, new Object[]{this.LIZ});
    }
}
