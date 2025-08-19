package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.pendant.IEcomPendant;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VlX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811400VlX {
    public final CharSequence LIZ;
    public final CharSequence LIZIZ;
    public final IEcomPendant.ExtendAreaTextUpdateAnimationType LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C811400VlX) {
            return CheckNpe.checkEqual(((C811400VlX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EcomPendantExtendAreaTextUpdateModel:%s,%s,%s", LIZ());
    }

    public C811400VlX(CharSequence title, CharSequence subTitle, IEcomPendant.ExtendAreaTextUpdateAnimationType updateTitleAnimationType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(updateTitleAnimationType, "updateTitleAnimationType");
        this.LIZ = title;
        this.LIZIZ = subTitle;
        this.LIZJ = updateTitleAnimationType;
    }
}
