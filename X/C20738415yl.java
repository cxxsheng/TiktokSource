package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15yl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20738415yl {
    public static final /* synthetic */ int LIZLLL = 0;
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
        if (obj instanceof C20738415yl) {
            return CheckNpe.checkEqual(((C20738415yl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SwitchItem:%s,%s,%s", LIZ());
    }

    public C20738415yl(String titleUrl, String desc, String guidePageName) {
        Intrinsics.checkNotNullParameter(titleUrl, "titleUrl");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(guidePageName, "guidePageName");
        this.LIZ = titleUrl;
        this.LIZIZ = desc;
        this.LIZJ = guidePageName;
    }
}
