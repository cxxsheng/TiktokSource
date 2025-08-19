package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F0K, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F0K {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    public C0F0K() {
        this(null, null, null, null, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0F0K) {
            return CheckNpe.checkEqual(((C0F0K) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StaggerLiveCardInfo$TitleConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C0F0K(String iconUrl, String title, String textColor, String bgColor, int i) {
        boolean z;
        iconUrl = (i & 1) != 0 ? "" : iconUrl;
        title = (i & 2) != 0 ? "" : title;
        textColor = (i & 4) != 0 ? "" : textColor;
        bgColor = (i & 8) != 0 ? "" : bgColor;
        if ((i & 16) != 0) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        this.LIZ = iconUrl;
        this.LIZIZ = title;
        this.LIZJ = textColor;
        this.LIZLLL = bgColor;
        this.LJ = z;
    }
}
