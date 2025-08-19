package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vlT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758960vlT implements InterfaceC19626311jm {
    public static final /* synthetic */ int LIZIZ = 0;
    public final boolean LIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758960vlT) {
            return CheckNpe.checkEqual(((C1758960vlT) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowOfficialState:%s", LIZJ());
    }

    public C1758960vlT() {
        this(false);
    }

    public C1758960vlT(boolean z) {
        this.LIZ = z;
    }
}
