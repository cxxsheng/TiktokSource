package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wcw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831550Wcw {
    public final FontMode LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C831550Wcw) {
            return CheckNpe.checkEqual(((C831550Wcw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FontSettingItem:%s,%s", LIZ());
    }

    public C831550Wcw(FontMode fontMode, String fontDesc) {
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        Intrinsics.checkNotNullParameter(fontDesc, "fontDesc");
        this.LIZ = fontMode;
        this.LIZIZ = fontDesc;
    }
}
