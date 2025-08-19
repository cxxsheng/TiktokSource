package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EwO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384970EwO {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C384970EwO) {
            return CheckNpe.checkEqual(((C384970EwO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NormalOperationCardInfo$TitleConfig:%s,%s,%s", LIZ());
    }

    public C384970EwO() {
        this("", "", "");
    }

    public C384970EwO(String iconUrl, String title, String bgColor) {
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        this.LIZ = iconUrl;
        this.LIZIZ = title;
        this.LIZJ = bgColor;
    }
}
