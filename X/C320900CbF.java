package X;

import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CbF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320900CbF extends VOIdentifier {
    public final boolean b;
    public final C0CSP c;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.b), this.c};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C320900CbF) {
            return CheckNpe.checkEqual(((C320900CbF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorV3GuessULikeTitleVO:%s,%s", LIZ());
    }

    public C320900CbF() {
        this(C0CSQ.LIZ, true);
    }

    public C320900CbF(C0CSP categoryStyle, boolean z) {
        Intrinsics.checkNotNullParameter(categoryStyle, "categoryStyle");
        this.b = z;
        this.c = categoryStyle;
        C327300ClZ.i.getClass();
        scrollConfig("id_recommend", C327300ClZ.k);
    }
}
