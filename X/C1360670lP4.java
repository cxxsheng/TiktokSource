package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lP4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1360670lP4 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1360670lP4) {
            return CheckNpe.checkEqual(((C1360670lP4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerDesignerInfoStatus:%s,%s,%s,%s", LIZ());
    }

    public C1360670lP4(boolean z, String avatarUrl, String nickName, boolean z2) {
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        this.LIZ = z;
        this.LIZIZ = avatarUrl;
        this.LIZJ = nickName;
        this.LIZLLL = z2;
    }

    public /* synthetic */ C1360670lP4(boolean z, String str, String str2, int i) {
        this(z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, false);
    }
}
