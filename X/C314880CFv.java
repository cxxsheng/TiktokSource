package X;

import com.bytedance.android.live.liveinteract.digitavatar.AvatarGender;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CFv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C314880CFv {
    public final AvatarGender LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C314880CFv) {
            return CheckNpe.checkEqual(((C314880CFv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateAvatarParams:%s,%s", LIZ());
    }

    public C314880CFv(AvatarGender gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        this.LIZ = gender;
        this.LIZIZ = "";
    }
}
