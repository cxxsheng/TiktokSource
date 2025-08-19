package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826850WOy {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C826850WOy) {
            return CheckNpe.checkEqual(((C826850WOy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedToutiaoDialogPopupData:%s,%s,%s,%s", LIZ());
    }

    public C826850WOy(String title, String subtitle, String btnText, String barImageUrl) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(btnText, "btnText");
        Intrinsics.checkNotNullParameter(barImageUrl, "barImageUrl");
        this.LIZ = title;
        this.LIZIZ = subtitle;
        this.LIZJ = btnText;
        this.LIZLLL = barImageUrl;
    }
}
