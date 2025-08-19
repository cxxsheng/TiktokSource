package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G3w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413690G3w {
    public final String LIZ;
    public final String LIZIZ;
    public final Object LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C413690G3w) {
            return CheckNpe.checkEqual(((C413690G3w) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BirthdayWishMovie:%s,%s,%s", LIZ());
    }

    public C413690G3w(String url, String effectId, Object effectList) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        this.LIZ = url;
        this.LIZIZ = effectId;
        this.LIZJ = effectList;
    }
}
